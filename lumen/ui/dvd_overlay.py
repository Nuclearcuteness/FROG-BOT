"""Menu-button highlight layer drawn over the video for DVD menus."""
from __future__ import annotations

from PySide6.QtCore import QPointF, QRectF, Qt
from PySide6.QtGui import QColor, QPainter, QPen
from PySide6.QtWidgets import QWidget

from ..dvd import MenuState
from . import theme


class DVDOverlay(QWidget):
    def __init__(self, parent=None):
        super().__init__(parent)
        self.setAttribute(Qt.WidgetAttribute.WA_TransparentForMouseEvents)
        self.menu = MenuState()
        self.hide()

    def set_menu(self, m: MenuState):
        self.menu = m
        self.setVisible(m.in_menu and bool(m.buttons))
        self.update()

    def video_rect(self) -> QRectF:
        """Where mpv letterboxes the DVD frame inside this widget."""
        W, H = self.width(), self.height()
        dar = self.menu.aspect or 4 / 3
        if W / max(H, 1) > dar:
            vw, vh = H * dar, H
        else:
            vw, vh = W, W / dar
        return QRectF((W - vw) / 2, (H - vh) / 2, vw, vh)

    def to_dvd(self, p: QPointF) -> tuple[int, int] | None:
        r = self.video_rect()
        if not r.contains(p):
            return None
        return (int((p.x() - r.x()) / r.width() * self.menu.width),
                int((p.y() - r.y()) / r.height() * self.menu.height))

    def _btn_rect(self, b) -> QRectF:
        r = self.video_rect()
        sx, sy = r.width() / self.menu.width, r.height() / self.menu.height
        return QRectF(r.x() + b.x0 * sx, r.y() + b.y0 * sy, (b.x1 - b.x0) * sx, (b.y1 - b.y0) * sy)

    def paintEvent(self, _):
        if not self.menu.buttons:
            return
        p = QPainter(self)
        p.setRenderHint(QPainter.RenderHint.Antialiasing)
        for b in self.menu.buttons:
            br = self._btn_rect(b).adjusted(-4, -4, 4, 4)
            if b.n == self.menu.selected:
                for i, a in enumerate((60, 30, 14)):          # soft outer glow
                    glow = QColor(theme.ACCENT_2)
                    glow.setAlpha(a)
                    p.setPen(QPen(glow, 2 + i * 3))
                    p.setBrush(Qt.BrushStyle.NoBrush)
                    p.drawRoundedRect(br.adjusted(-i * 2, -i * 2, i * 2, i * 2), 10, 10)
                fill = QColor(theme.ACCENT)
                fill.setAlpha(46)
                p.setBrush(fill)
                p.setPen(QPen(theme.TEXT, 2))
                p.drawRoundedRect(br, 10, 10)
            else:
                p.setBrush(Qt.BrushStyle.NoBrush)
                p.setPen(QPen(QColor(255, 255, 255, 50), 1, Qt.PenStyle.DashLine))
                p.drawRoundedRect(br, 10, 10)
