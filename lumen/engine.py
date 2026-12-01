"""Playback engine: libmpv (FFmpeg decoders + GPU renderer) driven through its
render API into a Qt OpenGL surface, so Lumen owns every pixel on screen.

Decoding covers everything FFmpeg understands (hundreds of codecs/containers);
hardware decoding is used when available with automatic software fallback.
"""
from __future__ import annotations

import locale
import os
import math
import queue
import shutil
import threading
import time
from concurrent.futures import Future

import mpv
from PySide6.QtCore import QObject, Qt, Signal, Slot
from PySide6.QtGui import QOpenGLContext, QSurfaceFormat
from PySide6.QtOpenGLWidgets import QOpenGLWidget

from .governor import TIERS, Governor

BASE_OPTIONS: dict[str, object] = dict(
    vo="libmpv",
    hwdec="auto-safe",                 # GPU decode when it's safe, software otherwise
    video_sync="display-resample",     # lock video to the display clock -> no judder
    interpolation=False,               # enabled on demand when fps ≠ refresh
    tscale="oversample",
    keep_open="yes",
    idle="yes",
    input_default_bindings=False,
    input_vo_keyboard=False,
    osc=False,
    osd_level=0,
    target_colorspace_hint=True,       # HDR passthrough on HDR displays
    tone_mapping="auto",
    gamut_mapping_mode="auto",
    sub_auto="fuzzy",
    audio_file_auto="fuzzy",
    cache="auto",
    demuxer_max_bytes="512MiB",
    demuxer_readahead_secs=20,
    hr_seek="yes",
    hr_seek_framedrop=False,
    ytdl=bool(shutil.which("yt-dlp") or shutil.which("youtube-dl")),
    ytdl_format="bestvideo*+bestaudio/best",   # network streams: highest quality
    screenshot_format="png",
    screenshot_high_bit_depth=True,
    msg_level="all=warn",
)


def default_surface_format() -> QSurfaceFormat:
    fmt = QSurfaceFormat()
    fmt.setSwapInterval(1)                         # vsync: tear-free
    fmt.setSwapBehavior(QSurfaceFormat.SwapBehavior.DoubleBuffer)
    fmt.setRenderableType(QSurfaceFormat.RenderableType.OpenGL)
    fmt.setDepthBufferSize(0)
    fmt.setStencilBufferSize(0)
    fmt.setAlphaBufferSize(0)
    return fmt


class SliceStream:
    """A seekable window [offset, offset+length) of a file, for mpv."""

    def __init__(self, path: str, offset: int, length: int):
        self.f = open(path, "rb")
        self.off, self.size, self.pos = offset, length, 0
        self.f.seek(offset)

    def read(self, n: int) -> bytes:
        n = min(n, self.size - self.pos)
        if n <= 0:
            return b""
        b = self.f.read(n)
        self.pos += len(b)
        return b

    def seek(self, pos: int) -> int:
        self.pos = max(0, min(pos, self.size))
        self.f.seek(self.off + self.pos)
        return self.pos

    def close(self):
        self.f.close()

    def cancel(self):
        pass


def slice_url(engine: "Engine", path: str, offset: int, length: int) -> str:
    key = f"{abs(hash((path, offset, length))):x}"
    engine.slices[key] = (path, offset, length)
    return f"lumenslice://{key}"


class Engine(QObject):
    """Thread model (important for a stall-free 60 fps):

    * GUI/render thread – only renders frames and reads ``self.state``.  It
      never makes a synchronous libmpv call, because any of them can wait on
      the core while the core waits on the VO, which waits on the render
      thread → deadlock.
    * worker thread – executes every command/property write in order and
      samples telemetry at 1 Hz (feeding the quality governor).
    * mpv event thread – property observers update ``self.state`` and emit
      Qt signals (delivered queued to the GUI).
    """
    position = Signal(float)
    duration = Signal(float)
    paused = Signal(bool)
    volume = Signal(float)
    muted = Signal(bool)
    speed = Signal(float)
    loaded = Signal(str)
    ended = Signal()
    tracks = Signal(list)
    log = Signal(str, str)                         # level, text
    tier_changed = Signal(int, str)                # tier, reason
    stats = Signal(dict)
    _frame_ready = Signal()

    def __init__(self, parent=None):
        super().__init__(parent)
        locale.setlocale(locale.LC_NUMERIC, "C")   # libmpv requirement
        self.governor = Governor()
        self.state: dict[str, object] = {"pause": False, "volume": 100.0, "mute": False,
                                         "speed": 1.0, "time-pos": 0.0, "duration": 0.0,
                                         "track-list": []}
        opts = dict(BASE_OPTIONS)
        if os.environ.get("LUMEN_AO"):          # e.g. "null" on machines without sound
            opts["ao"] = os.environ["LUMEN_AO"]
        self.m = mpv.MPV(log_handler=self._on_log, loglevel="warn", **opts)
        # safe to query synchronously here: no render context exists yet
        ver = str(self.m._get_property("mpv-version") or "")
        try:
            self._loadfile_has_index = tuple(int(x) for x in ver.split()[1].split(".")[:2]) >= (0, 38)
        except (IndexError, ValueError):
            self._loadfile_has_index = False

        sig = {"time-pos": self.position, "duration": self.duration, "pause": self.paused,
               "volume": self.volume, "mute": self.muted, "speed": self.speed}
        for name, signal in sig.items():
            self.m.observe_property(name, lambda n, v, s=signal: self._observed(n, v, s))
        self.m.observe_property("track-list", lambda n, v: self._observed(n, list(v or []), self.tracks))
        self.m.observe_property("eof-reached", lambda n, v: v and self.ended.emit())

        # the surface drains stale GL errors while mpv (re)creates textures
        @self.m.event_callback("start-file", "video-reconfig")
        def _reconfig(_ev):
            self.reconfigs += 1

        @self.m.event_callback("file-loaded")
        def _loaded(_ev):
            self.run_async(lambda: self.governor.reset_counters(self._drops()))
            self.loaded.emit("")

        # DVD segments arrive through a custom protocol fed by libdvdnav
        self.dvd = None

        @self.m.register_stream_protocol("lumendvd")
        def _open_dvd(uri):
            from .dvd import DVDStream
            sess = self.dvd
            try:
                gen = int(uri.split("://", 1)[1])
            except ValueError as e:
                raise ValueError("bad dvd uri") from e
            if sess is None or sess.closed or gen != sess.gen:
                raise ValueError("stale dvd segment")
            return DVDStream(sess, gen)

        # byte ranges inside other files (embedded videos), played in place
        self.slices: dict[str, tuple[str, int, int]] = {}

        @self.m.register_stream_protocol("lumenslice")
        def _open_slice(uri):
            key = uri.split("://", 1)[1]
            if key not in self.slices:
                raise ValueError("unknown slice")
            return SliceStream(*self.slices[key])

        self._jobs: queue.Queue = queue.Queue()
        self.reconfigs = 0
        self._alive = True
        self._worker = threading.Thread(target=self._work, name="lumen-engine", daemon=True)
        self._worker.start()
        self.apply_tier(self.governor.tier, "start")

    def _observed(self, name, value, signal):
        if value is None:
            return
        self.state[name] = value
        signal.emit(value)

    # ---- worker ---------------------------------------------------------------
    def _work(self):
        next_tick = time.monotonic() + 1.0
        while self._alive:
            try:
                job = self._jobs.get(timeout=max(0.0, next_tick - time.monotonic()))
            except queue.Empty:
                job = None
            if not self._alive:
                break
            try:
                if job is not None:
                    job()
                if time.monotonic() >= next_tick:
                    next_tick = time.monotonic() + 1.0
                    self._tick()
            except mpv.ShutdownError:
                break
            except Exception as e:  # a bad command must never take playback down
                self.log.emit("warn", f"[lumen] {e!r}")

    def run_async(self, fn):
        self._jobs.put(fn)

    def query(self, *props: str) -> Future:
        """Read properties off-thread; resolves to a dict."""
        fut: Future = Future()
        self.run_async(lambda: fut.set_result({p: self._get(p) for p in props}))
        return fut

    def _get(self, prop: str, default=None):
        try:
            v = self.m._get_property(prop)
            return default if v is None else v
        except Exception:
            return default

    def _set(self, prop: str, value):
        self.run_async(lambda: setattr(self.m, prop.replace("-", "_"), value))

    def _cmd(self, *args):
        self.run_async(lambda: self.m.command(*args))

    def _on_log(self, level, component, message):
        # DVD segments start on VOBU boundaries, which can split an AC-3/LPCM
        # frame across packs; the decoder drops that first partial frame
        # (exactly what hardware players do).  It's expected, not an error.
        if self.dvd is not None and component == "ad" and "Error decoding audio" in message:
            level = "v"
        self.log.emit(level, f"[{component}] {message.strip()}")

    # ---- transport (all non-blocking) ----------------------------------------
    def open(self, path: str, vid: int | None = None, aid: int | None = None,
             sid: int | None = None, start: float | None = None, extra: list[tuple[str, str]] | None = None) -> None:
        opts = {}
        if vid is not None:
            opts["vid"] = str(vid)
        if aid is not None:
            opts["aid"] = str(aid)
        opts["sid"] = str(sid) if sid is not None else "no"
        if start:
            opts["start"] = f"{start:.3f}"
        items = [f"{k}={v}" for k, v in opts.items()]
        # arbitrary values (URLs, headers) use mpv's %bytes% quoting so commas etc. survive
        items += [f"{k}=%{len(v.encode())}%{v}" for k, v in (extra or [])]
        self.open_url(path, ",".join(items))

    def open_url(self, url: str, options: str = ""):
        """loadfile with raw per-file options (works on old and new mpv)."""
        self.reconfigs += 1      # arm the surface's GL-error drain now, on the GUI thread (no race)
        if self._loadfile_has_index:          # mpv ≥ 0.38: url flags index options
            self._cmd("loadfile", url, "replace", -1, options)
        else:
            self._cmd("loadfile", url, "replace", options)
        self._set("pause", False)

    def toggle_pause(self):
        self._cmd("cycle", "pause")

    def set_pause(self, p: bool):
        self._set("pause", p)

    def seek(self, secs: float, mode: str = "absolute+exact"):
        self._cmd("seek", secs, mode)

    def frame_step(self, back=False):
        self._cmd("frame-back-step" if back else "frame-step")

    def set_speed(self, s: float):
        self._set("speed", max(0.1, min(s, 8.0)))

    def set_volume(self, v: float):
        self.state["volume"] = max(0.0, min(v, 130.0))
        self._set("volume", self.state["volume"])

    def toggle_mute(self):
        self._cmd("cycle", "mute")

    def set_track(self, kind: str, mpv_id):
        self._set({"video": "vid", "audio": "aid", "sub": "sid"}[kind], mpv_id)

    def set_display_fps(self, hz: float):
        """The render API can't see the monitor, so tell mpv its refresh rate:
        display-resample, interpolation and the governor's budget depend on it."""
        if hz and hz > 1 and abs(float(self.state.get("display-hz") or 0) - hz) > 0.01:
            self.state["display-hz"] = hz
            self._set("display-fps-override", hz)

    def screenshot(self, path: str):
        self._cmd("screenshot-to-file", path, "video")

    def stop(self):
        self._cmd("stop")

    # ---- quality -------------------------------------------------------------
    def apply_tier(self, tier: int, reason: str = ""):
        if threading.current_thread() is not self._worker:
            self.run_async(lambda: self.apply_tier(tier, reason))
            return
        name, opts = TIERS[tier]
        for k, v in opts.items():
            try:
                self.m[k.replace("_", "-")] = v
            except Exception as e:  # option unsupported by this libmpv build
                self.log.emit("debug", f"tier option {k}: {e}")
        self.tier_changed.emit(tier, reason or name)

    def set_auto_quality(self, tier: int | None):
        def job():
            self.governor.set_manual(tier)
            self.apply_tier(self.governor.tier, "manual" if tier is not None else "auto")
        self.run_async(job)

    def _drops(self) -> int:
        return int(self._get("frame-drop-count", 0) or 0) + int(self._get("decoder-frame-drop-count", 0) or 0)

    def _update_interpolation(self, fps: float | None, display_fps: float | None, current: bool):
        """Interpolate only when video and display rates don't divide evenly
        (e.g. 24p on 60 Hz).  Integer cadences stay untouched = zero blur."""
        if not fps or not display_fps:
            return
        ratio = display_fps / fps
        want = abs(ratio - round(ratio)) > 0.02 and self.governor.tier <= 1
        if bool(current) != want:
            self.m.interpolation = want

    def _tick(self):
        st = {k: self._get(k) for k in (
            "estimated-vf-fps", "container-fps", "display-fps", "frame-drop-count",
            "decoder-frame-drop-count", "vo-delayed-frame-count", "mistimed-frame-count",
            "hwdec-current", "video-codec", "video-params", "video-out-params",
            "avsync", "demuxer-cache-duration", "video-bitrate", "audio-bitrate",
            "current-vo", "speed", "interpolation", "vsync-jitter", "video-sync",
            "core-idle", "pause", "estimated-display-fps")}
        passes = self._get("vo-passes") or {}
        render_ns = sum((p.get("avg", 0) or 0) for p in (passes.get("fresh") or []))
        render_ms = render_ns / 1e6 if render_ns else None
        dfps = st.get("display-fps") or st.get("estimated-display-fps")
        budget = 1000.0 / dfps if dfps else None
        playing = not st.get("pause", True) and not st.get("core-idle", True)
        new = self.governor.step((st.get("frame-drop-count") or 0) + (st.get("decoder-frame-drop-count") or 0),
                                 render_ms, budget, playing)
        if new is not None:
            self.apply_tier(new, self.governor.s.reason)
        self._update_interpolation(st.get("container-fps") or st.get("estimated-vf-fps"), dfps,
                                   st.get("interpolation"))
        st.update({"render-ms": render_ms, "budget-ms": budget, "tier": self.governor.tier,
                   "tier-name": self.governor.name, "tier-reason": self.governor.s.reason,
                   "auto-quality": self.governor.s.auto})
        self.stats.emit(st)

    def shutdown(self):
        self._alive = False
        self._jobs.put(None)
        self._worker.join(2.0)
        try:
            self.m.terminate()
        except Exception:
            pass


class VideoSurface(QOpenGLWidget):
    """GPU surface mpv renders into.  Frames are pushed by mpv's update
    callback and presented on the next vsync; ``report_swap`` feeds mpv the
    real presentation timing so display-resample stays locked."""

    frame_presented = Signal()

    def __init__(self, engine: Engine, parent=None):
        super().__init__(parent)
        self.setFormat(default_surface_format())
        self.engine = engine
        self.ctx: mpv.MpvRenderContext | None = None
        self._gpa = None
        self._seen_reconfig = -1
        self._drain = 0
        self.setAttribute(Qt.WidgetAttribute.WA_OpaquePaintEvent)
        self.setUpdateBehavior(QOpenGLWidget.UpdateBehavior.NoPartialUpdate)
        engine._frame_ready.connect(self._maybe_update, Qt.ConnectionType.QueuedConnection)
        self.frameSwapped.connect(self._swapped)

    def initializeGL(self):
        def get_proc_address(_ctx, name):
            glctx = QOpenGLContext.currentContext()
            if glctx is None:
                return 0
            addr = glctx.getProcAddress(name.decode() if isinstance(name, bytes) else name)
            return int(addr) if addr else 0

        self._gpa = mpv.MpvGlGetProcAddressFn(get_proc_address)
        self.ctx = mpv.MpvRenderContext(
            self.engine.m, "opengl",
            opengl_init_params={"get_proc_address": self._gpa},
            advanced_control=True,
        )
        self.ctx.update_cb = self.engine._frame_ready.emit   # thread-safe queued signal

    @Slot()
    def _maybe_update(self):
        if self.ctx is not None and self.ctx.update():
            self.update()

    def paintGL(self):
        if self.ctx is None:
            return
        # Qt's compositor can leave GL errors queued (seen on Mesa); mpv checks
        # glGetError right after creating textures and would report them as its
        # own.  glGetError may stall threaded drivers, so only drain for a few
        # frames after a reconfigure, never on the steady-state hot path.
        if self.engine.reconfigs != self._seen_reconfig:
            self._seen_reconfig, self._drain = self.engine.reconfigs, 90
        if self._drain:
            self._drain -= 1
            f = self.context().functions()
            for _ in range(16):
                if not f.glGetError():
                    break
        r = self.devicePixelRatioF()
        w, h = max(1, math.ceil(self.width() * r)), max(1, math.ceil(self.height() * r))
        self.ctx.render(flip_y=True, opengl_fbo={"w": w, "h": h, "fbo": self.defaultFramebufferObject()})

    @Slot()
    def _swapped(self):
        if self.ctx is not None:
            self.ctx.report_swap()
        self.frame_presented.emit()

    def release(self):
        if self.ctx is not None:
            self.makeCurrent()
            self.ctx.free()
            self.ctx = None
            self.doneCurrent()

