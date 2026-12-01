"""Main window: edge-to-edge video, frosted controls that melt away while
watching, and the Media DNA inspector one key away."""
from __future__ import annotations

import hashlib
import json
import os
import time
from concurrent.futures import Future, ThreadPoolExecutor

from PySide6.QtCore import (QEasingCurve, QEvent, QObject, QPropertyAnimation, QRectF, QSettings,
                            QStandardPaths, Qt, QTimer, Signal)
from PySide6.QtGui import QAction, QCursor, QGuiApplication, QKeySequence, QPainter, QPen
from PySide6.QtWidgets import (QFileDialog, QGraphicsOpacityEffect, QHBoxLayout, QLabel,
                               QMainWindow, QMenu, QVBoxLayout, QWidget)

from ..engine import Engine, VideoSurface
from ..governor import TIER_NAMES
from ..probe import MediaInfo, ProbeError, probe
from ..quality import Selection, select
from . import theme
from .inspector import Inspector, badge_html
from .thumbs import ThumbCache
from .widgets import IconButton, SeekBar, Slider, ThumbPreview, Toast, fmt_time

MEDIA_EXT = {
    ".mkv", ".mp4", ".m4v", ".mov", ".avi", ".webm", ".wmv", ".asf", ".flv", ".f4v", ".ts", ".m2ts",
    ".mts", ".mpg", ".mpeg", ".m2v", ".vob", ".ogv", ".ogg", ".3gp", ".3g2", ".mxf", ".gif", ".rm",
    ".rmvb", ".divx", ".dv", ".y4m", ".ivf", ".hevc", ".h264", ".h265", ".264", ".265", ".av1",
    ".obu", ".nut", ".wtv", ".dvr-ms", ".mjpeg", ".mjpg", ".apng", ".webp", ".avif", ".mk3d",
    ".mka", ".mp3", ".flac", ".wav", ".m4a", ".opus", ".aac", ".ac3", ".eac3", ".dts", ".thd",
}


class Glass(QWidget):
    """Rounded frosted panel."""

    def __init__(self, radius=16, parent=None):
        super().__init__(parent)
        self.radius = radius

    def paintEvent(self, _):
        p = QPainter(self)
        p.setRenderHint(QPainter.RenderHint.Antialiasing)
        r = QRectF(self.rect()).adjusted(0.5, 0.5, -0.5, -0.5)
        p.setBrush(theme.GLASS)
        p.setPen(QPen(theme.GLASS_EDGE, 1))
        p.drawRoundedRect(r, self.radius, self.radius)


class EmptyState(QWidget):
    open_clicked = Signal()

    def __init__(self, parent=None):
        super().__init__(parent)
        self.recent: list[str] = []
        self.setMouseTracking(True)

    def paintEvent(self, _):
        p = QPainter(self)
        p.setRenderHint(QPainter.RenderHint.Antialiasing)
        r = QRectF(self.rect())
        p.fillRect(r, theme.BG)
        c = r.center()
        from PySide6.QtGui import QRadialGradient
        g = QRadialGradient(c, min(r.width(), r.height()) * 0.55)
        glow = theme.QColor(theme.ACCENT); glow.setAlpha(46)
        g.setColorAt(0, glow)
        g.setColorAt(1, theme.QColor(0, 0, 0, 0))
        p.fillRect(r, g)
        p.setPen(theme.TEXT)
        p.setFont(theme.ui_font(34, theme.QFont.Weight.Black))
        p.drawText(QRectF(0, c.y() - 70, r.width(), 60), Qt.AlignmentFlag.AlignCenter, "lumen")
        p.setPen(theme.MUTED)
        p.setFont(theme.ui_font(11))
        p.drawText(QRectF(0, c.y() - 6, r.width(), 24), Qt.AlignmentFlag.AlignCenter,
                   "Drop any video here  ·  O to open  ·  Ctrl+L for a URL")
        if self.recent:
            p.setFont(theme.ui_font(9))
            y = c.y() + 44
            p.drawText(QRectF(0, y, r.width(), 20), Qt.AlignmentFlag.AlignCenter, "RECENT")
            p.setPen(theme.TEXT)
            for path in self.recent[:6]:
                y += 22
                p.drawText(QRectF(0, y, r.width(), 20), Qt.AlignmentFlag.AlignCenter,
                           os.path.basename(path.rstrip("/")) or path)

    def recent_at(self, y: float) -> str | None:
        top = self.height() / 2 + 44 + 22
        i = int((y - top) // 22)
        return self.recent[i] if 0 <= i < min(6, len(self.recent)) and y >= top else None

    def mouseReleaseEvent(self, e):
        hit = self.recent_at(e.position().y())
        if hit:
            self.parent().window().open_path(hit)
        else:
            self.open_clicked.emit()

    def mouseMoveEvent(self, e):
        self.setCursor(Qt.CursorShape.PointingHandCursor if self.recent_at(e.position().y())
                       else Qt.CursorShape.ArrowCursor)


class MainWindow(QMainWindow):
    probed = Signal(object, object, object, float)   # info, selection, error, start

    def __init__(self):
        super().__init__()
        self.setWindowTitle("Lumen")
        self.setAcceptDrops(True)
        self.resize(1280, 760)
        self.settings = QSettings("Lumen", "Lumen")
        self.pool = ThreadPoolExecutor(2)
        self.info: MediaInfo | None = None
        self.sel: Selection | None = None
        self.path: str | None = None
        self.playlist: list[str] = []
        self.duration = 0.0
        self.pos = 0.0
        self.is_paused = True
        self.tracks: list[dict] = []
        self._last_present = None
        self._pending_tracks: dict[str, int] = {}
        self._probe_future: Future | None = None
        self._loading = False

        self.engine = Engine(self)
        root = QWidget(objectName="Root")
        root.setMouseTracking(True)
        self.setCentralWidget(root)
        self.root = root
        self.surface = VideoSurface(self.engine, root)
        self.surface.setMouseTracking(True)
        self.empty = EmptyState(root)
        self.empty.open_clicked.connect(self.open_dialog)
        self.inspector = Inspector(root)
        self.inspector.hide()
        self.inspector.closed.connect(lambda: self.toggle_inspector(False))
        self.inspector.track_requested.connect(self.switch_track_ff)
        self.inspector.export_requested.connect(self.export_trace)
        self._build_topbar(root)
        self._build_controls(root)
        self.toast = Toast(root)
        self.toast.setFont(theme.ui_font(11, theme.QFont.Weight.Medium))
        self.preview = ThumbPreview(root)
        self.preview.setFont(theme.ui_font(9))
        self.thumbs = ThumbCache(self)

        # engine wiring
        e = self.engine
        e.position.connect(self._on_pos)
        e.duration.connect(self._on_duration)
        e.paused.connect(self._on_paused)
        e.volume.connect(lambda v: self.vol.set_value(v / 100))
        e.muted.connect(lambda m: self.vol_btn.set_icon("vol-mute" if m else "vol-hi"))
        e.tracks.connect(self._on_tracks)
        e.loaded.connect(self._on_loaded)
        e.ended.connect(self._on_ended)
        e.stats.connect(self._on_stats)
        e.tier_changed.connect(self._on_tier)
        e.log.connect(self._on_log)
        self.surface.frame_presented.connect(self._on_present)
        self.probed.connect(self._on_probed)
        QTimer.singleShot(0, self._track_screen)
        # observers may have fired before these connections existed: sync once
        self._on_paused(bool(e.state.get("pause")))
        self.vol.set_value(float(e.state.get("volume") or 100) / 100)

        # auto-hide UI
        self._idle = QTimer(self, singleShot=True, interval=2400)
        self._idle.timeout.connect(self._go_idle)
        self._ui_visible = True
        self._fx = []
        for w in (self.topbar, self.controls):
            fx = QGraphicsOpacityEffect(w)
            fx.setOpacity(1.0)
            w.setGraphicsEffect(fx)
            a = QPropertyAnimation(fx, b"opacity", self)
            a.setDuration(260)
            a.setEasingCurve(QEasingCurve.Type.OutCubic)
            # the effect forces an offscreen pass: keep it off unless fading
            a.finished.connect(lambda w=w, fx=fx: (w.setVisible(fx.opacity() > 0.01),
                                                   fx.setEnabled(fx.opacity() < 0.99)))
            fx.setEnabled(False)
            self._fx.append((w, fx, a))
        QGuiApplication.instance().installEventFilter(self)
        self._install_shortcuts()
        self.empty.recent = self._recent()
        self._set_has_media(False)
        self.setStyleSheet(theme.STYLE)

    # ------------------------------------------------------------------ UI --
    def _build_topbar(self, root):
        self.topbar = QWidget(root)
        lay = QHBoxLayout(self.topbar)
        lay.setContentsMargins(22, 14, 22, 14)
        self.title_lbl = QLabel()
        self.title_lbl.setFont(theme.ui_font(12, theme.QFont.Weight.DemiBold))
        self.badge_lbl = QLabel()
        self.badge_lbl.setTextFormat(Qt.TextFormat.RichText)
        self.badge_lbl.setFont(theme.ui_font(9.5))
        col = QVBoxLayout()
        col.setSpacing(2)
        col.addWidget(self.title_lbl)
        col.addWidget(self.badge_lbl)
        lay.addLayout(col, 1)
        self.topbar.setAttribute(Qt.WidgetAttribute.WA_TransparentForMouseEvents)

        def paint(_e, w=self.topbar):
            p = QPainter(w)
            from PySide6.QtGui import QLinearGradient
            g = QLinearGradient(0, 0, 0, w.height())
            g.setColorAt(0, theme.QColor(0, 0, 0, 170))
            g.setColorAt(1, theme.QColor(0, 0, 0, 0))
            p.fillRect(w.rect(), g)
        self.topbar.paintEvent = paint

    def _build_controls(self, root):
        c = Glass(18, root)
        self.controls = c
        v = QVBoxLayout(c)
        v.setContentsMargins(14, 8, 14, 10)
        v.setSpacing(2)
        self.seek = SeekBar()
        self.seek.seek_requested.connect(lambda t, exact: self.engine.seek(t, "absolute+exact" if exact else "absolute+keyframes"))
        self.seek.hover_changed.connect(self._on_seek_hover)
        v.addWidget(self.seek)
        row = QHBoxLayout()
        row.setSpacing(4)
        self.play_btn = IconButton("play", "Play / pause  (Space)", 44, primary=True)
        self.play_btn.clicked.connect(self.engine.toggle_pause)
        back = IconButton("back", "Back 10 s  (J)")
        back.clicked.connect(lambda: self.engine.seek(-10, "relative+exact"))
        fwd = IconButton("fwd", "Forward 10 s  (L)")
        fwd.clicked.connect(lambda: self.engine.seek(10, "relative+exact"))
        self.time_lbl = QLabel("0:00 / 0:00")
        self.time_lbl.setFont(theme.mono_font(9.5))
        self.time_lbl.setStyleSheet(f"color:{theme.TEXT.name()};padding-left:8px")
        self.vol_btn = IconButton("vol-hi", "Mute  (M)")
        self.vol_btn.clicked.connect(self.engine.toggle_mute)
        self.vol = Slider()
        self.vol.moved.connect(lambda x: self.engine.set_volume(x * 100))
        self.speed_lbl = QLabel("")
        self.speed_lbl.setFont(theme.ui_font(9, theme.QFont.Weight.DemiBold))
        self.tier_lbl = QLabel("")
        self.tier_lbl.setFont(theme.ui_font(8.5, theme.QFont.Weight.DemiBold))
        self.tier_lbl.setCursor(Qt.CursorShape.PointingHandCursor)
        self.tier_lbl.setToolTip("Rendering quality — click to change  (Q cycles)")
        self.tier_lbl.mousePressEvent = lambda e: self._quality_menu()
        tracks = IconButton("tracks", "Audio & subtitle tracks  (T)")
        tracks.clicked.connect(self._tracks_menu)
        self.info_btn = IconButton("info", "Media DNA inspector  (I)")
        self.info_btn.clicked.connect(lambda: self.toggle_inspector())
        openb = IconButton("open", "Open file  (O)")
        openb.clicked.connect(self.open_dialog)
        full = IconButton("full", "Fullscreen  (F)")
        full.clicked.connect(self.toggle_fullscreen)
        for w in (self.play_btn, back, fwd, self.time_lbl):
            row.addWidget(w)
        row.addStretch(1)
        for w in (self.speed_lbl, self.tier_lbl, self.vol_btn, self.vol, tracks, self.info_btn, openb, full):
            row.addWidget(w)
        v.addLayout(row)

    def _track_screen(self):
        """Feed the current monitor's refresh rate to the engine, and follow
        the window when it moves to a different monitor."""
        wh = self.windowHandle()
        if wh is None:
            return
        if not getattr(self, "_screen_hooked", False):
            wh.screenChanged.connect(lambda _s: self._track_screen())
            self._screen_hooked = True
        scr = wh.screen()
        prev = getattr(self, "_hooked_screen", None)
        if scr is not None and scr is not prev:
            if prev is not None:
                prev.refreshRateChanged.disconnect(self._on_refresh)
            scr.refreshRateChanged.connect(self._on_refresh)
            self._hooked_screen = scr
        if scr is not None:
            self._on_refresh(scr.refreshRate())

    def showEvent(self, e):
        super().showEvent(e)
        self._track_screen()

    def _on_refresh(self, hz: float):
        self.engine.set_display_fps(float(hz))

    def resizeEvent(self, e):
        super().resizeEvent(e)
        self._layout()

    def _layout(self):
        W, H = self.root.width(), self.root.height()
        iw = Inspector.WIDTH if self.inspector.isVisible() else 0
        vw = W - iw
        self.surface.setGeometry(0, 0, vw, H)
        self.empty.setGeometry(0, 0, vw, H)
        self.inspector.setGeometry(vw, 0, iw, H)
        cw = min(vw - 32, 1100)
        self.controls.setGeometry(int((vw - cw) / 2), H - 112, int(cw), 96)
        self.topbar.setGeometry(0, 0, vw, 76)

    def _set_has_media(self, has: bool):
        self.empty.setVisible(not has)
        self.controls.setVisible(has)
        self.topbar.setVisible(has)
        if has:
            self.topbar.raise_()
            self.controls.raise_()
        else:
            self.empty.raise_()

    # ------------------------------------------------------ open / probe --
    def open_dialog(self):
        flt = "Media (" + " ".join("*" + x for x in sorted(MEDIA_EXT)) + ");;All files (*)"
        start = self.settings.value("last_dir", QStandardPaths.writableLocation(QStandardPaths.StandardLocation.MoviesLocation))
        files, _ = QFileDialog.getOpenFileNames(self, "Open media", start, flt)
        if files:
            self.settings.setValue("last_dir", os.path.dirname(files[0]))
            self.open_paths(files)

    def open_url_dialog(self):
        from PySide6.QtWidgets import QInputDialog
        clip = QGuiApplication.clipboard().text().strip()
        url, ok = QInputDialog.getText(self, "Open URL", "Stream / page URL:",
                                       text=clip if "://" in clip else "")
        if ok and url.strip():
            self.open_paths([url.strip()])

    def open_paths(self, paths: list[str]):
        paths = [p for p in paths if p]
        if not paths:
            return
        if len(paths) == 1 and os.path.isfile(paths[0]):
            folder = os.path.dirname(os.path.abspath(paths[0]))
            try:
                sib = sorted((os.path.join(folder, f) for f in os.listdir(folder)
                              if os.path.splitext(f)[1].lower() in MEDIA_EXT), key=str.lower)
            except OSError:
                sib = []
            self.playlist = sib or paths
        else:
            self.playlist = paths
        self.open_path(os.path.abspath(paths[0]) if os.path.exists(paths[0]) else paths[0])

    def open_path(self, path: str):
        if self.path and self.pos:
            self._save_resume()
        self.path = path
        self.info = self.sel = None
        self._loading = True          # drop late position events from the previous file
        self.pos, self.duration = 0.0, 0.0
        self.seek.set_state(pos=0.0, duration=0.0, buffered=0.0)
        self._update_time()
        self.thumbs.clear()
        self.seek.chapters = []
        self.title_lbl.setText(os.path.basename(path.rstrip("/")) or path)
        self.badge_lbl.setText("<span style='color:#9a9aae'>tracing…</span>")
        self.setWindowTitle(f"{self.title_lbl.text()} — Lumen")
        self._set_has_media(True)
        self._remember(path)
        start = self._resume_point(path)
        t0 = time.perf_counter()

        def job():
            try:
                info = probe(path)
                return info, select(info, self._pref_lang()), None, t0
            except ProbeError as ex:
                return None, None, str(ex), t0
        fut = self.pool.submit(job)
        self._probe_future = fut
        fut.add_done_callback(lambda f: f is self._probe_future and self.probed.emit(*f.result()[:3], start))

    def _on_probed(self, info, sel, err, start):
        if info is None:
            # tracer couldn't read it – let the decoder try anyway (network, odd devices…)
            self.badge_lbl.setText(f"<span style='color:{theme.WARN.name()}'>trace failed: {err}</span>")
            self.engine.open(self.path, start=start)
            return
        self.info, self.sel = info, sel
        ids = self._mpv_ids(info)
        v, a, s = sel.best_video, sel.best_audio, sel.best_subtitle
        self._pending_tracks = {k: x.index for k, x in (("video", v), ("audio", a), ("sub", s)) if x}
        self.engine.open(self.path, vid=ids.get(v.index) if v else None,
                         aid=ids.get(a.index) if a else None,
                         sid=ids.get(s.index) if s else None, start=start)
        self.badge_lbl.setText(badge_html(sel.badges))
        self.seek.chapters = [c.start for c in info.chapters]
        self.inspector.set_media(info, sel)
        if start:
            self.toast.show_text(f"Resumed at {fmt_time(start)}")
        if info.duration and os.path.exists(self.path):
            self.thumbs.start(self.path, info.duration, v.index if v else None)

    @staticmethod
    def _mpv_ids(info: MediaInfo) -> dict[int, int]:
        """mpv numbers tracks 1..n per type in file order (cover art counts as video)."""
        n = {"video": 0, "audio": 0, "subtitle": 0}
        out = {}
        for s in info.streams:
            if s.kind in n:
                n[s.kind] += 1
                out[s.index] = n[s.kind]
        return out

    def _pref_lang(self) -> str | None:
        lang = self.settings.value("audio_lang")
        if lang:
            return lang
        from PySide6.QtCore import QLocale
        return {"en": "eng", "ja": "jpn", "es": "spa", "fr": "fra", "de": "deu", "it": "ita",
                "pt": "por", "ru": "rus", "zh": "chi", "ko": "kor"}.get(QLocale().name()[:2], "eng")

    # ----------------------------------------------------------- engine --
    def _on_loaded(self, _path):
        self._loading = False

    def _on_tracks(self, tracks: list):
        self.tracks = tracks
        sel = {t["type"]: t.get("ff-index") for t in tracks if t.get("selected")}
        # verify the computed ids landed on the intended streams; correct if not
        for kind, mkind in (("video", "video"), ("audio", "audio"), ("sub", "sub")):
            want = self._pending_tracks.get(kind)
            if want is not None and sel.get(mkind) is not None and sel.get(mkind) != want:
                self.switch_track_ff(kind, want, quiet=True)
        if tracks:
            self._pending_tracks = {}
        for kind in ("video", "audio", "sub"):
            self.inspector.set_playing(kind, sel.get(kind))

    def switch_track_ff(self, kind: str, ff_index: int, quiet=False):
        t = next((t for t in self.tracks if t["type"] == kind and t.get("ff-index") == ff_index), None)
        if t is None:
            return
        cur = next((x for x in self.tracks if x["type"] == kind and x.get("selected")), None)
        if kind == "sub" and cur is t:
            self.engine.set_track("sub", "no")
            if not quiet:
                self.toast.show_text("Subtitles off")
            return
        self.engine.set_track(kind, t["id"])
        if not quiet:
            self.toast.show_text(f"{kind.title()}: {self._track_label(t)}")

    @staticmethod
    def _track_label(t: dict) -> str:
        bits = [t.get("lang") or "", t.get("title") or "", (t.get("codec") or "").upper()]
        if t.get("demux-channel-count"):
            bits.append(f"{t['demux-channel-count']}ch")
        if t.get("demux-w"):
            bits.append(f"{t['demux-w']}×{t['demux-h']}")
        return " · ".join(b for b in bits if b) or f"#{t['id']}"

    def _on_pos(self, p: float):
        if self._loading:
            return
        self.pos = p
        self.seek.set_state(pos=p)
        self._update_time()

    def _on_duration(self, d: float):
        if self._loading:
            return
        self.duration = d
        self.seek.set_state(duration=d)
        self._update_time()

    def _update_time(self):
        h = self.duration >= 3600
        txt = f"{fmt_time(self.pos, h)} / {fmt_time(self.duration, h)}"
        if txt != self.time_lbl.text():
            self.time_lbl.setText(txt)

    def _on_paused(self, paused: bool):
        self.is_paused = paused
        self.play_btn.set_icon("play" if paused else "pause")
        if paused:
            self._wake()

    def _on_ended(self):
        if self.path:
            self.settings.remove(f"resume/{self._key(self.path)}")
        if self.path in self.playlist:
            i = self.playlist.index(self.path)
            if i + 1 < len(self.playlist):
                self.open_path(self.playlist[i + 1])

    def _on_stats(self, st: dict):
        cache = st.get("demuxer-cache-duration")
        if cache is not None:
            self.seek.set_state(buffered=self.pos + float(cache))
        sp = st.get("speed") or 1.0
        txt = "" if abs(sp - 1) < 1e-3 else f"{sp:g}×"
        if txt != self.speed_lbl.text():
            self.speed_lbl.setText(txt)
        self.inspector.update_live(st, self.inspector.graph.stats())

    def _on_tier(self, tier: int, reason: str):
        auto = self.engine.governor.s.auto
        col = [theme.ACCENT_2, theme.GOOD, theme.WARN, theme.BAD][tier].name()
        self.tier_lbl.setText(f"<span style='color:{col}'>{'AUTO · ' if auto else ''}{TIER_NAMES[tier].upper()}</span>")
        if reason not in ("start", "manual") and self.isVisible():
            self.toast.show_text(f"Quality {TIER_NAMES[tier]} — {reason}")

    # hwdec=auto-safe probes GPU decoders and falls back silently by design
    _BENIGN = ("AVHWDeviceContext", "libva", "vaapi", "vdpau", "cuda")

    def _on_log(self, level: str, text: str):
        if level in ("error", "fatal") and not any(b in text.lower() for b in map(str.lower, self._BENIGN)):
            print(f"[mpv {level}] {text}", flush=True)
            if "Failed to recognize" in text or "Failed to open" in text:
                self.toast.show_text("Can't open this file")

    def _on_present(self):
        now = time.perf_counter()
        if self._last_present is not None and not self.is_paused:
            dt = (now - self._last_present) * 1000
            if dt < 250:
                self.inspector.graph.push(dt)
        self._last_present = now

    # ------------------------------------------------------------ preview --
    def _on_seek_hover(self, t: float, x: float):
        if t < 0 or not self.duration:
            self.preview.hide()
            return
        chap = ""
        if self.info and self.info.chapters:
            for c in self.info.chapters:
                if c.start <= t:
                    chap = c.title
        self.preview.set_content(self.thumbs.nearest(t), fmt_time(t, self.duration >= 3600), chap)
        gx = self.seek.mapTo(self.root, self.seek.rect().topLeft()).x() + x
        y = self.controls.y() - self.preview.height() - 8
        self.preview.move(int(max(8, min(gx - self.preview.width() / 2,
                                          self.surface.width() - self.preview.width() - 8))), int(y))
        self.preview.show()
        self.preview.raise_()

    # ------------------------------------------------------------- menus --
    def _tracks_menu(self):
        m = QMenu(self)
        for kind, label in (("video", "Video"), ("audio", "Audio"), ("sub", "Subtitles")):
            ts = [t for t in self.tracks if t["type"] == kind and not t.get("albumart")]
            if not ts:
                continue
            m.addSection(label)
            if kind == "sub":
                off = m.addAction("Off")
                off.setCheckable(True)
                off.setChecked(not any(t.get("selected") for t in ts))
                off.triggered.connect(lambda: self.engine.set_track("sub", "no"))
            for t in ts:
                a = m.addAction(self._track_label(t))
                a.setCheckable(True)
                a.setChecked(bool(t.get("selected")))
                a.triggered.connect(lambda _=False, k=kind, i=t["id"]: self.engine.set_track(k, i))
        if m.isEmpty():
            m.addAction("No tracks").setEnabled(False)
        m.exec(QCursor.pos())

    def _quality_menu(self):
        m = QMenu(self)
        g = self.engine.governor
        a = m.addAction("Auto (adaptive, never drops frames)")
        a.setCheckable(True)
        a.setChecked(g.s.auto)
        a.triggered.connect(lambda: self._set_quality(None))
        m.addSeparator()
        for i, n in enumerate(TIER_NAMES):
            a = m.addAction(n)
            a.setCheckable(True)
            a.setChecked(not g.s.auto and g.tier == i)
            a.triggered.connect(lambda _=False, i=i: self._set_quality(i))
        m.exec(QCursor.pos())

    def _set_quality(self, tier: int | None):
        self.engine.set_auto_quality(tier)
        self._on_tier(self.engine.governor.tier, "manual")
        self.toast.show_text("Quality: " + ("Auto" if tier is None else TIER_NAMES[tier]))

    def _cycle_quality(self):
        g = self.engine.governor
        self._set_quality(0 if g.s.auto else (None if g.tier == len(TIER_NAMES) - 1 else g.tier + 1))

    def _cycle_track(self, kind: str):
        ts = [t for t in self.tracks if t["type"] == kind and not t.get("albumart")]
        if not ts:
            return
        cur = next((i for i, t in enumerate(ts) if t.get("selected")), -1)
        if kind == "sub" and cur == len(ts) - 1:
            self.engine.set_track("sub", "no")
            self.toast.show_text("Subtitles off")
            return
        t = ts[(cur + 1) % len(ts)]
        self.engine.set_track(kind, t["id"])
        self.toast.show_text(f"{'Subtitles' if kind == 'sub' else kind.title()}: {self._track_label(t)}")

    # -------------------------------------------------------- inspector --
    def toggle_inspector(self, show: bool | None = None):
        show = (not self.inspector.isVisible()) if show is None else show
        self.inspector.setVisible(show)
        self.info_btn.checked = show
        self.info_btn.update()
        if self.isFullScreen() is False and show and self.width() < 1100:
            self.resize(self.width() + Inspector.WIDTH, self.height())
        self._layout()

    def export_trace(self):
        if not self.info:
            return
        base = os.path.splitext(os.path.basename(self.path))[0] if self.path else "trace"
        out, _ = QFileDialog.getSaveFileName(self, "Export media trace", base + ".lumen.json", "JSON (*.json)")
        if out:
            data = json.loads(self.info.to_json())
            data["ranking"] = {k: [{"index": r.stream.index, "score": round(r.score, 2), "reasons": r.reasons}
                                   for r in getattr(self.sel, k)] for k in ("video", "audio", "subtitles")}
            data["badges"] = self.sel.badges
            with open(out, "w") as f:
                json.dump(data, f, indent=2, default=str)
            self.toast.show_text("Trace exported")

    # --------------------------------------------------------- shortcuts --
    def _install_shortcuts(self):
        e = self.engine
        speed = lambda f: self._nudge_speed(f)
        binds = {
            "Space": e.toggle_pause, "K": e.toggle_pause,
            "Left": lambda: e.seek(-5, "relative+exact"), "Right": lambda: e.seek(5, "relative+exact"),
            "Shift+Left": lambda: e.seek(-1, "relative+exact"), "Shift+Right": lambda: e.seek(1, "relative+exact"),
            "Ctrl+Left": lambda: e.seek(-60, "relative"), "Ctrl+Right": lambda: e.seek(60, "relative"),
            "J": lambda: e.seek(-10, "relative+exact"), "L": lambda: e.seek(10, "relative+exact"),
            "Up": lambda: self._nudge_volume(5), "Down": lambda: self._nudge_volume(-5),
            "M": e.toggle_mute,
            "F": self.toggle_fullscreen, "Return": self.toggle_fullscreen,
            "Escape": self._escape,
            ",": lambda: e.frame_step(back=True), ".": lambda: e.frame_step(),
            "[": lambda: speed(1 / 1.1), "]": lambda: speed(1.1),
            "Backspace": lambda: (e.set_speed(1.0), self.toast.show_text("Speed 1×")),
            "I": self.toggle_inspector, "Tab": self.toggle_inspector,
            "Q": self._cycle_quality, "A": lambda: self._cycle_track("audio"),
            "C": lambda: self._cycle_track("sub"), "V": lambda: self._cycle_track("video"),
            "T": self._tracks_menu,
            "N": lambda: self._step_playlist(1), "P": lambda: self._step_playlist(-1),
            "O": self.open_dialog, "Ctrl+O": self.open_dialog, "Ctrl+L": self.open_url_dialog,
            "Ctrl+S": self._screenshot, "Ctrl+Q": self.close,
        }
        for i in range(10):
            binds[str(i)] = lambda i=i: self.duration and e.seek(self.duration * i / 10, "absolute+exact")
        for key, fn in binds.items():
            act = QAction(self)
            act.setShortcut(QKeySequence(key))
            act.setShortcutContext(Qt.ShortcutContext.WindowShortcut)
            act.triggered.connect(fn)
            self.addAction(act)

    def _nudge_volume(self, d: float):
        v = max(0.0, min(130.0, float(self.engine.state.get("volume") or 0) + d))
        self.engine.set_volume(v)
        self.toast.show_text(f"Volume {v:.0f}%")

    def _nudge_speed(self, f: float):
        s = max(0.1, min(8.0, round(float(self.engine.state.get("speed") or 1) * f, 3)))
        if abs(s - 1) < 0.03:
            s = 1.0
        self.engine.set_speed(s)
        self.toast.show_text(f"Speed {s:g}×")

    def _escape(self):
        if self.isFullScreen():
            self.toggle_fullscreen()
        elif self.inspector.isVisible():
            self.toggle_inspector(False)

    def _step_playlist(self, d: int):
        if self.path in self.playlist:
            i = self.playlist.index(self.path) + d
            if 0 <= i < len(self.playlist):
                self.open_path(self.playlist[i])

    def _screenshot(self):
        if not self.path:
            return
        d = QStandardPaths.writableLocation(QStandardPaths.StandardLocation.PicturesLocation) or os.path.expanduser("~")
        os.makedirs(d, exist_ok=True)
        out = os.path.join(d, f"lumen-{os.path.splitext(os.path.basename(self.path))[0]}-{self.pos:09.3f}.png")
        self.engine.screenshot(out)
        self.toast.show_text("Saved full-resolution frame")

    def toggle_fullscreen(self):
        if self.isFullScreen():
            self.showNormal()
        else:
            self.showFullScreen()

    # ------------------------------------------------------- idle / input --
    def eventFilter(self, obj: QObject, ev: QEvent):
        t = ev.type()
        if t in (QEvent.Type.MouseMove, QEvent.Type.MouseButtonPress, QEvent.Type.Wheel):
            self._wake()
        if obj is self.surface:
            if t == QEvent.Type.MouseButtonDblClick:
                self.toggle_fullscreen()
                return True
            if t == QEvent.Type.MouseButtonRelease and ev.button() == Qt.MouseButton.LeftButton:
                self.engine.toggle_pause()
                return True
            if t == QEvent.Type.Wheel:
                self._nudge_volume(5 if ev.angleDelta().y() > 0 else -5)
                return True
        return super().eventFilter(obj, ev)

    def _wake(self):
        if not self.path:
            return
        if not self._ui_visible:
            self.seek.update()
            self._ui_visible = True
            self.root.unsetCursor()
            self.surface.unsetCursor()
            for w, fx, a in self._fx:
                fx.setEnabled(True)
                w.show()
                a.stop(); a.setEndValue(1.0); a.start()
        self._idle.start()

    def _go_idle(self):
        over = self.controls.geometry().contains(self.root.mapFromGlobal(QCursor.pos()))
        if self.is_paused or not self.path or over:
            self._idle.start()
            return
        self._ui_visible = False
        self.preview.hide()
        self.surface.setCursor(Qt.CursorShape.BlankCursor)
        for w, fx, a in self._fx:
            fx.setEnabled(True)
            a.stop(); a.setEndValue(0.0); a.start()

    # ----------------------------------------------------------- drag/drop --
    def dragEnterEvent(self, e):
        if e.mimeData().hasUrls() or e.mimeData().hasText():
            e.acceptProposedAction()

    def dropEvent(self, e):
        md = e.mimeData()
        paths = [u.toLocalFile() if u.isLocalFile() else u.toString() for u in md.urls()] if md.hasUrls() \
            else [md.text().strip()]
        self.open_paths(paths)

    # ------------------------------------------------------ persistence --
    @staticmethod
    def _key(path: str) -> str:
        try:
            st = os.stat(path)
            ident = f"{os.path.basename(path)}|{st.st_size}"
        except OSError:
            ident = path
        return hashlib.sha1(ident.encode()).hexdigest()[:16]

    def _save_resume(self):
        if self.path and self.duration > 60 and 10 < self.pos < self.duration - 15:
            self.settings.setValue(f"resume/{self._key(self.path)}", round(self.pos, 2))

    def _resume_point(self, path: str) -> float:
        try:
            return float(self.settings.value(f"resume/{self._key(path)}", 0) or 0)
        except (TypeError, ValueError):
            return 0.0

    def _recent(self) -> list[str]:
        r = self.settings.value("recent", [])
        return [r] if isinstance(r, str) else list(r or [])

    def _remember(self, path: str):
        r = [p for p in self._recent() if p != path]
        r.insert(0, path)
        self.settings.setValue("recent", r[:12])
        self.empty.recent = r[:12]

    def closeEvent(self, e):
        self._save_resume()
        self.thumbs.stop()
        self.pool.shutdown(wait=False, cancel_futures=True)
        self.surface.release()
        self.engine.shutdown()
        super().closeEvent(e)

