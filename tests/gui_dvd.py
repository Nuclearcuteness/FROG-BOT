"""End-to-end DVD menu test against the real GUI (run under a display / Xvfb):

    xvfb-run -s "-screen 0 1920x1080x24" python tests/gui_dvd.py OUTDIR

Builds the menu-test DVD, then: menu appears with 2 buttons → keyboard Right
selects button 2 → Enter plays title 2 and the title clock advances → the
disc's post command returns to the menu → a mouse click on button 1 plays
title 1 → next-chapter jumps to chapter 2 → seek lands near the target →
Ctrl+M (root menu) returns to the menu.  Same flow is repeated from the
VIDEO_TS folder.  Screenshots at each step; non-zero exit on failure.
"""
from __future__ import annotations

import faulthandler
import os
import sys
import time

os.environ.setdefault("LUMEN_AO", "null")
from PySide6.QtCore import QPoint, Qt  # noqa: E402
from PySide6.QtGui import QSurfaceFormat  # noqa: E402
from PySide6.QtTest import QTest  # noqa: E402
from PySide6.QtWidgets import QApplication  # noqa: E402

HERE = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, os.path.join(HERE, ".."))
sys.path.insert(0, HERE)
from lumen.engine import default_surface_format  # noqa: E402
from lumen.ui import theme  # noqa: E402
from lumen.ui.window import MainWindow  # noqa: E402
from make_dvd import build  # noqa: E402

faulthandler.dump_traceback_later(int(os.environ.get("LUMEN_WATCHDOG", "240")), exit=True)
out = sys.argv[1]
os.makedirs(out, exist_ok=True)
QSurfaceFormat.setDefaultFormat(default_surface_format())
app = QApplication(sys.argv[:1])
app.setFont(theme.ui_font(10))
disc_dir = build(os.path.join(HERE, "samples", "dvd"))
w = MainWindow()
w.resize(1600, 900)
w.show()
w.activateWindow()   # no window manager under Xvfb: activate so shortcuts are delivered
failures: list[str] = []
errors: list[str] = []
w.engine.log.connect(lambda lvl, t: lvl in ("error", "fatal") and errors.append(t))


def pump(secs):
    end = time.monotonic() + secs
    while time.monotonic() < end:
        app.processEvents()
        time.sleep(0.004)


def wait(pred, secs, what):
    end = time.monotonic() + secs
    while time.monotonic() < end:
        if pred():
            return True
        pump(0.05)
    failures.append(what)
    print("   FAIL:", what, flush=True)
    return False


def check(cond, what):
    print(("   ok  : " if cond else "   FAIL: ") + what, flush=True)
    if not cond:
        failures.append(what)


def key(k, mod=Qt.KeyboardModifier.NoModifier):
    QTest.keyClick(w, k, mod)
    pump(0.05)


def snap(name):
    w.grab().save(os.path.join(out, name))


def run(src: str, tag: str):
    print(f"== {tag}: {src}", flush=True)
    w.open_paths([src])
    d = w.dvd
    check(d is not None, "DVD session opened")
    if not d:
        return
    wait(lambda: w._dvd_in_menu() and len(d.menu.buttons) == 2, 8, "root menu with 2 buttons")
    pump(0.8)
    check(w.dvd_overlay.isVisible(), "highlight overlay visible in menu")
    check(d.menu.selected == 1, f"button 1 selected initially (got {d.menu.selected})")
    snap(f"{tag}_1_menu.png")
    key(Qt.Key.Key_Right)
    check(d.menu.selected == 2, f"Right → button 2 (got {d.menu.selected})")
    pump(0.3)
    snap(f"{tag}_2_menu_button2.png")
    key(Qt.Key.Key_Return)
    wait(lambda: d.title.title == 2, 6, "Enter plays title 2")
    wait(lambda: w.pos > 1.0, 8, "title 2 clock advances past 1 s")
    check(abs(w.duration - 4.0) < 0.6, f"title 2 duration ≈ 4 s (got {w.duration:.2f})")
    snap(f"{tag}_3_title2.png")
    wait(lambda: w._dvd_in_menu(), 10, "post-command returns to menu after title 2")
    pump(0.6)
    # mouse: click the centre of button 1
    b1 = next(b for b in d.menu.buttons if b.n == 1)
    r = w.dvd_overlay._btn_rect(b1)
    pt = QPoint(int(r.center().x()), int(r.center().y()))
    QTest.mouseMove(w.surface, pt)
    pump(0.2)
    check(d.menu.selected == 1, "mouse hover selects button 1")
    QTest.mouseClick(w.surface, Qt.MouseButton.LeftButton, Qt.KeyboardModifier.NoModifier, pt)
    wait(lambda: d.title.title == 1, 6, "mouse click plays title 1")
    wait(lambda: w.pos > 0.3, 6, "title 1 playing")
    check(len(w.seek.chapters) == 2, f"seekbar shows 2 chapter marks (got {w.seek.chapters})")
    key(Qt.Key.Key_PageDown)
    wait(lambda: d.title.chapter == 2, 5, "PgDown → chapter 2")
    wait(lambda: w.pos >= 1.5, 5, "clock follows chapter jump")
    snap(f"{tag}_4_title1_ch2.png")
    w._seek_to(4.5, True)
    wait(lambda: d.title.chapter == 3 and w.pos >= 4.2, 6, "seek to 4.5 s lands in chapter 3")
    key(Qt.Key.Key_M, Qt.KeyboardModifier.ControlModifier)
    wait(lambda: w._dvd_in_menu(), 6, "Ctrl+M returns to root menu")
    pump(0.5)
    snap(f"{tag}_5_back_to_menu.png")


run(os.path.join(disc_dir, "menu_test.iso"), "iso")
run(os.path.join(disc_dir, "disc", "VIDEO_TS"), "folder")
# switching from a DVD back to a normal file must tear the session down cleanly
sample = os.path.join(HERE, "samples", "h264_aac.mp4")
if os.path.exists(sample):
    w.open_paths([sample])
    w.playlist = [w.path]
    wait(lambda: not w._loading and w.pos > 0.3, 8, "normal file plays after DVD")
    check(w.dvd is None and not w.dvd_overlay.isVisible(), "DVD state cleared")

benign = ("AVHWDeviceContext", "libva", "vaapi", "vdpau", "cuda")
real = [e for e in errors if not any(b.lower() in e.lower() for b in benign)]
for e in real:
    print("   mpv error:", e)
print(f"\n{'PASS' if not failures and not real else 'FAIL'}: {len(failures)} failed checks, {len(real)} mpv errors")
w.close()
pump(0.3)
sys.exit(1 if failures or real else 0)
