"""End-to-end GUI test: web embeds, HLS ad stripping, ad skipping, extraction.

    xvfb-run -s "-screen 0 1920x1080x24" python tests/gui_web.py OUTDIR
"""
from __future__ import annotations

import faulthandler
import os
import shutil
import subprocess
import sys
import tempfile
import time

os.environ.setdefault("LUMEN_AO", "null")
from PySide6.QtGui import QSurfaceFormat  # noqa: E402
from PySide6.QtWidgets import QApplication, QFileDialog  # noqa: E402

HERE = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, os.path.join(HERE, ".."))
sys.path.insert(0, HERE)
from lumen.engine import default_surface_format  # noqa: E402
from lumen.ui import theme  # noqa: E402
from lumen.ui.window import MainWindow  # noqa: E402
from make_samples import build as build_samples  # noqa: E402
from web_fixture import Fixture  # noqa: E402

faulthandler.dump_traceback_later(int(os.environ.get("LUMEN_WATCHDOG", "240")), exit=True)
out = sys.argv[1]
os.makedirs(out, exist_ok=True)
build_samples(os.path.join(HERE, "samples"))
web = Fixture()
QSurfaceFormat.setDefaultFormat(default_surface_format())
app = QApplication(sys.argv[:1])
app.setFont(theme.ui_font(10))
w = MainWindow()
w.resize(1600, 900)
w.show()
w.activateWindow()
failures, toasts = [], []
orig_toast = w.toast.show_text
w.toast.show_text = lambda t: (toasts.append(t), orig_toast(t))[1]


def pump(secs):
    end = time.monotonic() + secs
    while time.monotonic() < end:
        app.processEvents()
        time.sleep(0.004)


def wait(pred, secs, what):
    end = time.monotonic() + secs
    while time.monotonic() < end:
        if pred():
            print("   ok  :", what, flush=True)
            return True
        pump(0.05)
    failures.append(what)
    print("   FAIL:", what, flush=True)
    return False


def check(cond, what):
    print(("   ok  : " if cond else "   FAIL: ") + what, flush=True)
    if not cond:
        failures.append(what)


def playing_codec():
    fut = w.engine.query("video-format", "height")
    while not fut.done():
        pump(0.02)
    return fut.result()


print("== embedded player page")
w.open_paths([web.url("page_iframe.html")])
w.playlist = []
wait(lambda: w.sel is not None and not w._loading and w.pos > 0.3, 15, "page resolves and plays")
st = playing_codec()
check(st.get("height") == 1080, f"best source (1080p) is what's playing (got {st})")
check(len(w.embedded) >= 2, f"all page sources listed ({len(w.embedded)})")
check(not any("doubleclick" in p or "vast" in p for p in web.log), "no ad URL was requested")
w.toggle_inspector(True)
pump(0.6)
w.grab().save(os.path.join(out, "web_page_sources.png"))
w.toggle_inspector(False)

print("== HLS with stitched ads")
web.log.clear()
w.open_paths([web.url("hls/master.m3u8")])
w.playlist = []
wait(lambda: abs(w.duration - 12.0) < 0.5, 15, "ad-stripped duration = 12 s of content")
wait(lambda: w.pos > 1.0, 10, "HLS plays")
w.engine.set_speed(8)
wait(lambda: w.pos >= 11.0, 20, "plays through all content")
w.engine.set_speed(1)
segs = [p for p in web.log if p.endswith(".ts")]
check(bool(segs) and not any("/ad" in p for p in segs), f"zero ad segments fetched ({len(segs)} content)")
check(any("Ad blocker: removed 3" in t for t in toasts), "user told ads were removed")
w.grab().save(os.path.join(out, "web_hls_adfree.png"))

print("== recording with commercial break (comskip EDL)")
tmp = tempfile.mkdtemp()
rec = os.path.join(tmp, "show.mkv")
subprocess.run(["ffmpeg", "-y", "-v", "error", "-f", "lavfi", "-i", "testsrc2=s=640x360:r=30:d=8",
                "-c:v", "libx264", "-preset", "ultrafast", rec], check=True)
with open(os.path.join(tmp, "show.edl"), "w") as f:
    f.write("2.0\t5.0\t3\n")
toasts.clear()
w.open_paths([rec])
w.playlist = []
wait(lambda: w.seek.skip_ranges == [(2.0, 5.0)], 8, "commercial marked on the seek bar")
w.grab().save(os.path.join(out, "skip_marked.png"))
wait(lambda: w.pos >= 5.0, 10, "playback jumps over the commercial")
check(any("Skipped commercial" in t for t in toasts), "skip announced")
w._seek_to(3.0)
pump(1.0)
check(2.9 <= w.pos < 5.0, f"a deliberate seek into the break is respected (pos {w.pos:.2f})")

print("== extract original streams straight from a web source")
dest = tempfile.mkdtemp()
QFileDialog.getExistingDirectory = staticmethod(lambda *a, **k: dest)
w.open_paths([web.url("page_og.html")])
w.playlist = []
wait(lambda: w.sel is not None and not w._loading and w.pos > 0.2, 15, "OG page plays")
toasts.clear()
w.extract("streams")
wait(lambda: any(t.startswith("Extracted") for t in toasts), 30, "extraction finished")
files = sorted(os.listdir(dest))
check(any(f.endswith(".ivf") for f in files) and any(f.endswith(".opus") for f in files),
      f"VP9 → .ivf and Opus → .opus raw streams written ({files})")

print("== right-click menu")
shown = []


def walk(m, depth=0):
    for act in m.actions():
        shown.append(("  " * depth) + act.text())
        if act.menu():
            walk(act.menu(), depth + 1)


walk(w.build_context_menu())
text = "\n".join(shown)
for item in ("Open URL / page", "Open DVD", "Find embedded videos", "Original streams (bit-exact elementary)",
             "Lossless remux", "Decoded raw frames", "Ad blocking", "Update filter lists"):
    check(item in text, f"menu has '{item}'")

print(f"\n{'PASS' if not failures else 'FAIL'}: {len(failures)} failed checks")
w.close()
pump(0.3)
web.close()
shutil.rmtree(tmp, ignore_errors=True)
sys.exit(1 if failures else 0)
