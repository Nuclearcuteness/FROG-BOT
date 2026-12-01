"""End-to-end smoke test of the real GUI (run under a display or Xvfb):

    xvfb-run -s "-screen 0 1920x1080x24" python tests/gui_smoke.py OUTDIR FILE...

For each file: open → wait for playback → check position advances, the right
tracks were picked, no mpv errors → screenshot.  Also screenshots the
inspector pages.  Exits non-zero on any failure.
"""
from __future__ import annotations

import faulthandler
import os
import sys
import time

os.environ.setdefault("LUMEN_AO", "null")  # CI boxes have no sound card
from PySide6.QtCore import QTimer
from PySide6.QtGui import QSurfaceFormat
from PySide6.QtWidgets import QApplication

sys.path.insert(0, os.path.join(os.path.dirname(__file__), ".."))
from lumen.engine import default_surface_format  # noqa: E402
from lumen.ui import theme  # noqa: E402
from lumen.ui.window import MainWindow  # noqa: E402

# watchdog: dump every thread's stack and exit if the test wedges
faulthandler.dump_traceback_later(int(os.environ.get("LUMEN_WATCHDOG", "180")), exit=True)
out, files = sys.argv[1], sys.argv[2:]
os.makedirs(out, exist_ok=True)
QSurfaceFormat.setDefaultFormat(default_surface_format())
app = QApplication(sys.argv[:1])
app.setFont(theme.ui_font(10))
w = MainWindow()
ww, wh = (int(x) for x in os.environ.get("LUMEN_WINDOW", "1600x900").split("x"))
w.resize(ww, wh)
w.show()
errors: list[str] = []
results: list[str] = []
logs: list[str] = []
w.engine.log.connect(lambda lvl, t: logs.append(f"{lvl}: {t}"))


def pump(secs: float):
    end = time.monotonic() + secs
    while time.monotonic() < end:
        app.processEvents()
        time.sleep(0.004)


def snap(name: str):
    w.grab().save(os.path.join(out, name))


pump(0.5)
snap("00_empty.png")
for n, f in enumerate(files, 1):
    logs.clear()
    w.inspector.graph.samples.clear()
    w.open_paths([f])
    w.playlist = [w.path]   # no auto-advance: keep the check on this file
    t0 = time.monotonic()
    while time.monotonic() - t0 < 8 and (w._loading or (w.pos or 0) < 0.6):
        pump(0.05)
    p1 = w.pos
    pump(0.4)
    p2 = w.pos
    # hwdec=auto-safe probes GPU decoders and falls back to software by
    # design; on a machine without that GPU the probe logs errors.  Audio
    # output errors are expected on boxes without a sound card.
    benign = ("AVHWDeviceContext", "libva", "vaapi", "vdpau", "cuda", "[ao", "audio device")
    errs = [l for l in logs if l.startswith(("error", "fatal"))
            and not any(b.lower() in l.lower() for b in benign)]
    fallbacks = sorted({l.split("] ", 1)[-1][:60] for l in logs if l.startswith("error") and l not in errs})
    fut = w.engine.query("hwdec-current", "video-codec", "frame-drop-count",
                         "estimated-vf-fps", "container-fps", "video-format")
    while not fut.done():
        pump(0.02)
    st = fut.result()
    sel = {t["type"]: t.get("ff-index") for t in w.tracks if t.get("selected")}
    want = {}
    if w.sel:
        for k, s in (("video", w.sel.best_video), ("audio", w.sel.best_audio), ("sub", w.sel.best_subtitle)):
            if s is not None:
                want[k] = s.index
    ok_pos = p2 > p1 > 0 or (w.duration and p2 >= w.duration - 0.5)
    ok_tracks = all(sel.get(k) == v for k, v in want.items())
    # what mpv is really decoding must be what the tracer chose
    best = w.sel.best_video if w.sel else None
    ok_codec = best is None or st.get("video-format") == best.codec
    if not ok_codec:
        errs.append(f"decoding {st.get('video-format')} but tracer chose {best.codec}")
    status = "PASS" if ok_pos and ok_tracks and not errs else "FAIL"
    present = w.inspector.graph.stats()
    line = (f"{status} {os.path.basename(f):22} pos {p1:5.2f}->{p2:5.2f} dur {w.duration:5.2f} "
            f"tracks {sel} want {want} codec={st['video-codec']!s:.38} drops={st['frame-drop-count']} "
            f"vf-fps={st['estimated-vf-fps']} present_avg={present[0]:.2f}ms jitter={present[2]:.2f}ms "
            f"badges={w.sel.badges if w.sel else None}")
    results.append(line)
    print(line, flush=True)
    for e in errs:
        print("      ERROR", e)
    if fallbacks:
        print("      (expected hw-decode/audio fallbacks:", "; ".join(fallbacks), ")")
    if status == "FAIL":
        errors.append(line)
    snap(f"{n:02d}_{os.path.splitext(os.path.basename(f))[0]}.png")

# inspector pages on the last (richest) file
w.engine.set_pause(True)
w._wake()
w.toggle_inspector(True)
for i, name in enumerate(["overview", "streams", "live", "raw"]):
    w.inspector.seg.select(i)
    w.engine.set_pause(i != 2)
    pump(2.5 if i == 2 else 0.6)
    snap(f"inspector_{name}.png")
# hover preview on the seekbar
w.toggle_inspector(False)
w.engine.set_pause(True)
pump(1.0)
sb = w.seek
w._on_seek_hover(w.duration * 0.6, sb.width() * 0.6)
pump(0.3)
snap("scrub_preview.png")

print(f"\n{len(results) - len(errors)}/{len(results)} passed", flush=True)
QTimer.singleShot(0, w.close)
pump(0.5)
sys.exit(1 if errors else 0)
