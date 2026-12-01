"""Author a small but real DVD-Video with an interactive menu (test fixture).

    python tests/make_dvd.py [outdir]

Produces ``outdir/disc/VIDEO_TS`` (a DVD folder) and ``outdir/menu_test.iso``: a VMGM root menu
(still frame, infinite pause) with two subpicture buttons. Button 1 plays
title 1, button 2 plays title 2, and each title returns to the menu when it
ends. Title 1 has 3 chapters.
"""
from __future__ import annotations

import os
import shutil
import subprocess
import sys

from PySide6.QtCore import Qt
from PySide6.QtGui import QColor, QGuiApplication, QImage, QPainter

FF = shutil.which("ffmpeg") or "ffmpeg"
W, H = 720, 480
_APP = None
BUTTONS = [("b1", 160, 300, 340, 360, "title 1"), ("b2", 380, 300, 560, 360, "title 2")]


def run(cmd, **kw):
    p = subprocess.run(cmd, capture_output=True, text=True, **kw)
    if p.returncode:
        raise RuntimeError(f"{cmd[0]} failed:\n{p.stderr[-2000:]}")
    return p


def button_png(path: str, color: QColor):
    img = QImage(W, H, QImage.Format.Format_ARGB32)
    img.fill(Qt.GlobalColor.transparent)
    p = QPainter(img)
    for _, x0, y0, x1, y1, _t in BUTTONS:
        p.fillRect(x0, y0, x1 - x0, 6, color)
        p.fillRect(x0, y1 - 6, x1 - x0, 6, color)
        p.fillRect(x0, y0, 6, y1 - y0, color)
        p.fillRect(x1 - 6, y0, 6, y1 - y0, color)
    p.end()
    img.save(path)


def build(out: str) -> str:
    os.makedirs(out, exist_ok=True)
    iso = os.path.join(out, "menu_test.iso")
    if os.path.exists(iso):
        return out
    global _APP                      # QPainter needs a live application object
    _APP = QGuiApplication.instance() or QGuiApplication(["x", "-platform", "offscreen"])
    w = os.path.join(out, "_work")
    os.makedirs(w, exist_ok=True)
    # menu background: two drawn "buttons" on a dark gradient, one frame + silence
    bg = (f"color=c=0x101030:s={W}x{H}:d=1,drawbox=x=160:y=300:w=180:h=60:color=0x5050c0:t=fill,"
          f"drawbox=x=380:y=300:w=180:h=60:color=0x50c050:t=fill,"
          f"drawbox=x=120:y=100:w=480:h=80:color=0xc0c0c0:t=fill")
    run([FF, "-y", "-v", "error", "-f", "lavfi", "-i", bg, "-f", "lavfi", "-i",
         "anullsrc=r=48000:cl=stereo", "-t", "1", "-target", "ntsc-dvd", "-aspect", "4:3",
         os.path.join(w, "menu_bg.mpg")])
    button_png(os.path.join(w, "hl.png"), QColor(255, 255, 0))
    button_png(os.path.join(w, "sel.png"), QColor(255, 0, 0))
    button_png(os.path.join(w, "norm.png"), QColor(255, 255, 255, 0))
    btn_xml = "\n".join(
        f'<button name="{n}" x0="{x0}" y0="{y0}" x1="{x1}" y1="{y1}" '
        + ('right="b2"' if n == "b1" else 'left="b1"') + "/>"
        for n, x0, y0, x1, y1, _ in BUTTONS)
    with open(os.path.join(w, "spu.xml"), "w") as f:
        f.write(f'<subpictures><stream><spu force="yes" start="00:00:00.00" '
                f'highlight="hl.png" select="sel.png">{btn_xml}</spu></stream></subpictures>')
    with open(os.path.join(w, "menu_bg.mpg"), "rb") as src, open(os.path.join(w, "menu.mpg"), "wb") as dst:
        p = subprocess.run(["spumux", "spu.xml"], stdin=src, stdout=dst, cwd=w,
                           capture_output=False, stderr=subprocess.PIPE, text=True)
        if p.returncode:
            raise RuntimeError("spumux failed:\n" + p.stderr[-2000:])
    for i, (src, secs) in enumerate((("testsrc2", 6), ("smptebars", 4)), 1):
        run([FF, "-y", "-v", "error", "-f", "lavfi", "-i", f"{src}=s={W}x{H}:r=30000/1001:d={secs}",
             "-f", "lavfi", "-i", f"sine=f={330 * i}:r=48000:d={secs}", "-ac", "2",
             "-target", "ntsc-dvd", "-aspect", "4:3", os.path.join(w, f"t{i}.mpg")])
    actions = "\n".join(f'<button name="{n}">jump {t};</button>' for n, *_, t in BUTTONS)
    disc = os.path.join(out, "disc")
    xml = f"""<dvdauthor dest="{os.path.abspath(disc)}">
  <vmgm><menus><video format="ntsc" aspect="4:3"/>
    <pgc entry="title"><vob file="{w}/menu.mpg" pause="inf"/>{actions}</pgc>
  </menus></vmgm>
  <titleset><titles><video format="ntsc" aspect="4:3"/><audio lang="en"/>
    <pgc><vob file="{w}/t1.mpg" chapters="0,00:00:02.000,00:00:04.000"/><post>call vmgm menu 1;</post></pgc>
    <pgc><vob file="{w}/t2.mpg"/><post>call vmgm menu 1;</post></pgc>
  </titles></titleset>
</dvdauthor>"""
    with open(os.path.join(w, "dvd.xml"), "w") as f:
        f.write(xml)
    shutil.rmtree(disc, ignore_errors=True)
    run(["dvdauthor", "-x", os.path.join(w, "dvd.xml")], env=dict(os.environ, VIDEO_FORMAT="NTSC"))
    run(["genisoimage", "-quiet", "-dvd-video", "-V", "LUMEN_MENU_TEST", "-o", iso, disc])
    return out


if __name__ == "__main__":
    print(build(sys.argv[1] if len(sys.argv) > 1 else os.path.join(os.path.dirname(__file__), "samples", "dvd")))
