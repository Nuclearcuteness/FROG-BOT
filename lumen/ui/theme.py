"""Visual language: near-black canvas, frosted glass overlays, one accent."""
from PySide6.QtGui import QColor, QFont

ACCENT = QColor(124, 92, 255)        # violet
ACCENT_2 = QColor(56, 205, 255)      # cyan, used in gradients
TEXT = QColor(242, 242, 247)
MUTED = QColor(160, 160, 175)
GLASS = QColor(18, 18, 24, 196)
GLASS_EDGE = QColor(255, 255, 255, 28)
TRACK = QColor(255, 255, 255, 46)
BUFFER = QColor(255, 255, 255, 80)
GOOD = QColor(64, 220, 140)
WARN = QColor(255, 190, 60)
BAD = QColor(255, 84, 104)
BG = QColor(6, 6, 9)

BADGE_COLORS = {
    "8K": "#ff5c8a", "4K": "#ff7a59", "1440p": "#ffb35c", "1080p": "#8fd16a", "720p": "#5cc8ff",
    "HDR10": "#ffd34d", "HDR10+": "#ffe066", "HLG": "#ffcf70", "Dolby Vision": "#d8a6ff", "PQ": "#ffd34d",
    "Dolby Atmos": "#a6c8ff", "DTS:X": "#a6c8ff", "Lossless": "#5cf2c1", "VFR": "#ff9f9f",
}


def ui_font(size: float = 10.0, weight: QFont.Weight = QFont.Weight.Normal) -> QFont:
    f = QFont()
    f.setFamilies(["Inter", "SF Pro Text", "Segoe UI Variable", "Segoe UI", "Cantarell",
                   "Noto Sans", "DejaVu Sans"])
    f.setPointSizeF(size)
    f.setWeight(weight)
    f.setHintingPreference(QFont.HintingPreference.PreferNoHinting)
    return f


def mono_font(size: float = 9.0) -> QFont:
    f = QFont()
    f.setFamilies(["JetBrains Mono", "SF Mono", "Cascadia Code", "Consolas", "DejaVu Sans Mono", "monospace"])
    f.setStyleHint(QFont.StyleHint.Monospace)
    f.setPointSizeF(size)
    return f


STYLE = f"""
QWidget {{ color: {TEXT.name()}; }}
QMainWindow, #Root {{ background: {BG.name()}; }}
QToolTip {{ background: #15151c; color: #eee; border: 1px solid #2a2a36; padding: 6px 8px;
            border-radius: 6px; }}
QScrollArea, QScrollArea > QWidget > QWidget {{ background: transparent; border: none; }}
QScrollBar:vertical {{ background: transparent; width: 8px; margin: 4px 2px; }}
QScrollBar::handle:vertical {{ background: rgba(255,255,255,40); border-radius: 3px; min-height: 30px; }}
QScrollBar::handle:vertical:hover {{ background: rgba(255,255,255,80); }}
QScrollBar::add-line, QScrollBar::sub-line, QScrollBar::add-page, QScrollBar::sub-page {{
    height: 0; background: none; }}
QScrollBar:horizontal {{ height: 0; }}
QLineEdit {{ background: rgba(255,255,255,14); border: 1px solid rgba(255,255,255,24);
             border-radius: 8px; padding: 6px 10px; selection-background-color: {ACCENT.name()}; }}
QLineEdit:focus {{ border-color: {ACCENT.name()}; }}
QTreeWidget {{ background: transparent; border: none; outline: none; }}
QTreeWidget::item {{ padding: 2px 0; }}
QTreeWidget::item:selected {{ background: rgba(124,92,255,70); }}
QHeaderView {{ background: transparent; border: none; }}
QHeaderView::section {{ background: transparent; color: {MUTED.name()}; border: none; padding: 4px; }}
QMenu {{ background: #15151c; border: 1px solid #2a2a36; border-radius: 10px; padding: 6px; }}
QMenu::item {{ padding: 6px 22px 6px 14px; border-radius: 6px; }}
QMenu::item:selected {{ background: rgba(124,92,255,110); }}
QMenu::item:checked {{ color: {ACCENT_2.name()}; }}
QMenu::separator {{ height: 1px; background: #2a2a36; margin: 5px 8px; }}
"""
