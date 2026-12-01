"""Entry point.

    python -m lumen [files or URLs…]        play
    python -m lumen --probe FILE [--json]   print the media trace and exit
"""
from __future__ import annotations

import argparse
import os
import sys


def _print_trace(path: str, as_json: bool) -> int:
    from .probe import ProbeError, probe
    from .quality import select
    try:
        info = probe(path)
    except ProbeError as e:
        print(f"error: {e}", file=sys.stderr)
        return 1
    sel = select(info)
    if as_json:
        print(info.to_json())
        return 0
    print(f"{path}\n  {info.container_long}  ·  {info.duration or 0:.3f}s  ·  "
          f"{(info.bitrate or 0) / 1e6:.2f} Mb/s\n  badges: {', '.join(sel.badges)}")
    for kind in ("video", "audio", "subtitles"):
        for i, r in enumerate(getattr(sel, kind)):
            mark = "★" if i == 0 and r.score > 0 else " "
            print(f"  {mark} {kind[:5]:5} {r.score:6.1f}  {r.stream.label}\n            {'; '.join(r.reasons)}")
    for c in info.chapters:
        print(f"    chapter {c.start:9.3f}  {c.title}")
    return 0


def main(argv: list[str] | None = None) -> int:
    ap = argparse.ArgumentParser(prog="lumen", description="Lumen video player")
    ap.add_argument("media", nargs="*", help="files or URLs to play")
    ap.add_argument("--probe", metavar="FILE", help="print the deep media trace and exit")
    ap.add_argument("--json", action="store_true", help="with --probe: raw JSON output")
    ap.add_argument("--fullscreen", action="store_true")
    ap.add_argument("--quality", choices=["auto", "ultra", "high", "balanced", "performance"], default="auto")
    args = ap.parse_args(argv)
    if args.probe:
        return _print_trace(args.probe, args.json)

    # Crisp on 4K / fractional-scaling displays.
    os.environ.setdefault("QT_ENABLE_HIGHDPI_SCALING", "1")
    from PySide6.QtCore import Qt
    from PySide6.QtGui import QGuiApplication, QSurfaceFormat
    from PySide6.QtWidgets import QApplication

    from .engine import default_surface_format

    QGuiApplication.setHighDpiScaleFactorRoundingPolicy(Qt.HighDpiScaleFactorRoundingPolicy.PassThrough)
    QSurfaceFormat.setDefaultFormat(default_surface_format())
    app = QApplication(sys.argv[:1])
    app.setApplicationName("Lumen")
    app.setOrganizationName("Lumen")

    from .governor import TIER_NAMES
    from .ui import theme
    from .ui.window import MainWindow
    app.setFont(theme.ui_font(10))
    w = MainWindow()
    if args.quality != "auto":
        w._set_quality(TIER_NAMES.index(args.quality.title()))
    w.showFullScreen() if args.fullscreen else w.show()
    if args.media:
        w.open_paths(args.media)
    return app.exec()


if __name__ == "__main__":
    sys.exit(main())
