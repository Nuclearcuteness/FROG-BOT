"""Hand-painted controls.  Everything is vector so it stays razor sharp on
4K / high-DPI screens, and nothing repaints unless its state changed."""
from __future__ import annotations

import math
from collections import deque

from PySide6.QtCore import (Property, QEasingCurve, QPointF, QPropertyAnimation, QRectF, Qt,
                            QTimer, Signal)
from PySide6.QtGui import (QColor, QImage, QLinearGradient, QPainter, QPainterPath, QPen)
from PySide6.QtWidgets import QWidget

from . import theme


def fmt_time(t: float | None, force_hours: bool = False) -> str:
    if t is None or not math.isfinite(t) or t < 0:
        t = 0
    t = int(t)
    h, m, s = t // 3600, t % 3600 // 60, t % 60
    return f"{h}:{m:02d}:{s:02d}" if h or force_hours else f"{m}:{s:02d}"


# ----------------------------------------------------------------- icons ---
def icon_path(name: str, r: QRectF) -> QPainterPath:
    p = QPainterPath()
    x, y, w, h = r.x(), r.y(), r.width(), r.height()
    cx, cy = r.center().x(), r.center().y()
    if name == "play":
        p.moveTo(x + w * 0.28, y + h * 0.18)
        p.lineTo(x + w * 0.84, cy)
        p.lineTo(x + w * 0.28, y + h * 0.82)
        p.closeSubpath()
    elif name == "pause":
        bw = w * 0.2
        p.addRoundedRect(QRectF(x + w * 0.24, y + h * 0.18, bw, h * 0.64), 2, 2)
        p.addRoundedRect(QRectF(x + w * 0.56, y + h * 0.18, bw, h * 0.64), 2, 2)
    elif name in ("back", "fwd"):
        s = -1 if name == "back" else 1
        for off in (0.0, 0.32):
            ox = cx + s * (off - 0.16) * w
            p.moveTo(ox - s * w * 0.2, y + h * 0.24)
            p.lineTo(ox + s * w * 0.14, cy)
            p.lineTo(ox - s * w * 0.2, y + h * 0.76)
            p.closeSubpath()
    elif name.startswith("vol"):
        p.moveTo(x + w * 0.12, y + h * 0.38)
        p.lineTo(x + w * 0.3, y + h * 0.38)
        p.lineTo(x + w * 0.52, y + h * 0.18)
        p.lineTo(x + w * 0.52, y + h * 0.82)
        p.lineTo(x + w * 0.3, y + h * 0.62)
        p.lineTo(x + w * 0.12, y + h * 0.62)
        p.closeSubpath()
    elif name == "full":
        k = w * 0.22
        for (ax, ay, dx, dy) in ((x + w * .16, y + h * .16, 1, 1), (x + w * .84, y + h * .16, -1, 1),
                                 (x + w * .16, y + h * .84, 1, -1), (x + w * .84, y + h * .84, -1, -1)):
            p.moveTo(ax + dx * k, ay)
            p.lineTo(ax, ay)
            p.lineTo(ax, ay + dy * k)
    elif name == "info":
        p.addEllipse(QRectF(x + w * .14, y + h * .14, w * .72, h * .72))
    elif name == "open":
        p.moveTo(x + w * .14, y + h * .3)
        p.lineTo(x + w * .4, y + h * .3)
        p.lineTo(x + w * .48, y + h * .38)
        p.lineTo(x + w * .86, y + h * .38)
        p.lineTo(x + w * .86, y + h * .78)
        p.lineTo(x + w * .14, y + h * .78)
        p.closeSubpath()
    elif name == "dvdmenu":                       # 2×2 tile grid
        g = w * 0.08
        cw = (w * 0.68 - g) / 2
        for i in range(2):
            for j in range(2):
                p.addRoundedRect(QRectF(x + w * .16 + i * (cw + g), y + h * .16 + j * (cw + g), cw, cw), 2, 2)
    elif name == "tracks":
        for i, ln in enumerate((0.7, 0.5, 0.62)):
            yy = y + h * (0.3 + i * 0.2)
            p.moveTo(x + w * .16, yy)
            p.lineTo(x + w * (.16 + ln), yy)
    return p


class IconButton(QWidget):
    clicked = Signal()

    def __init__(self, icon: str, tip: str = "", size: int = 36, primary=False, parent=None):
        super().__init__(parent)
        self.icon, self.primary = icon, primary
        self._hover = 0.0
        self.setFixedSize(size, size)
        self.setCursor(Qt.CursorShape.PointingHandCursor)
        self.setToolTip(tip)
        self._anim = QPropertyAnimation(self, b"hover", self)
        self._anim.setDuration(140)
        self._anim.setEasingCurve(QEasingCurve.Type.OutCubic)
        self.checked = False

    def get_hover(self):
        return self._hover

    def set_hover(self, v):
        self._hover = v
        self.update()

    hover = Property(float, get_hover, set_hover)

    def set_icon(self, icon: str):
        if icon != self.icon:
            self.icon = icon
            self.update()

    def enterEvent(self, e):
        self._anim.stop(); self._anim.setEndValue(1.0); self._anim.start()

    def leaveEvent(self, e):
        self._anim.stop(); self._anim.setEndValue(0.0); self._anim.start()

    def mouseReleaseEvent(self, e):
        if e.button() == Qt.MouseButton.LeftButton and self.rect().contains(e.position().toPoint()):
            self.clicked.emit()

    def paintEvent(self, _):
        p = QPainter(self)
        p.setRenderHint(QPainter.RenderHint.Antialiasing)
        r = QRectF(self.rect()).adjusted(1, 1, -1, -1)
        if self.primary:
            g = QLinearGradient(r.topLeft(), r.bottomRight())
            g.setColorAt(0, theme.ACCENT.lighter(100 + int(18 * self._hover)))
            g.setColorAt(1, theme.ACCENT_2.darker(110 - int(10 * self._hover)))
            p.setBrush(g)
            p.setPen(Qt.PenStyle.NoPen)
            p.drawEllipse(r)
        elif self._hover > 0 or self.checked:
            a = int(36 * max(self._hover, 0.8 if self.checked else 0))
            p.setBrush(QColor(255, 255, 255, a))
            p.setPen(Qt.PenStyle.NoPen)
            p.drawRoundedRect(r, r.height() / 2, r.height() / 2)
        inset = r.width() * (0.26 if self.primary else 0.22)
        ir = r.adjusted(inset, inset, -inset, -inset)
        col = theme.ACCENT_2 if self.checked and not self.primary else theme.TEXT
        path = icon_path(self.icon if not self.icon.startswith("vol") else "vol", ir)
        stroke_only = self.icon in ("full", "info", "tracks", "open", "dvdmenu")
        if stroke_only:
            p.setPen(QPen(col, max(1.6, ir.width() * 0.1), Qt.PenStyle.SolidLine,
                          Qt.PenCapStyle.RoundCap, Qt.PenJoinStyle.RoundJoin))
            p.setBrush(Qt.BrushStyle.NoBrush)
            p.drawPath(path)
            if self.icon == "info":
                c = ir.center()
                p.drawLine(QPointF(c.x(), c.y() - ir.height() * .02), QPointF(c.x(), c.y() + ir.height() * .2))
                p.setBrush(col)
                p.drawEllipse(QPointF(c.x(), c.y() - ir.height() * .18), ir.width() * .035, ir.width() * .035)
        else:
            p.setPen(Qt.PenStyle.NoPen)
            p.setBrush(col)
            p.drawPath(path)
        if self.icon.startswith("vol"):
            p.setPen(QPen(col, max(1.5, ir.width() * 0.09), Qt.PenStyle.SolidLine, Qt.PenCapStyle.RoundCap))
            p.setBrush(Qt.BrushStyle.NoBrush)
            if self.icon == "vol-mute":
                p.drawLine(QPointF(ir.x() + ir.width() * .64, ir.y() + ir.height() * .36),
                           QPointF(ir.x() + ir.width() * .9, ir.y() + ir.height() * .64))
                p.drawLine(QPointF(ir.x() + ir.width() * .9, ir.y() + ir.height() * .36),
                           QPointF(ir.x() + ir.width() * .64, ir.y() + ir.height() * .64))
            else:
                waves = 2 if self.icon == "vol-hi" else 1
                for i in range(waves):
                    rr = ir.width() * (0.2 + 0.16 * i)
                    c = QPointF(ir.x() + ir.width() * .52, ir.center().y())
                    p.drawArc(QRectF(c.x() - rr, c.y() - rr, rr * 2, rr * 2), -50 * 16, 100 * 16)


# --------------------------------------------------------------- sliders ---
class Slider(QWidget):
    """Minimal horizontal slider (volume)."""
    moved = Signal(float)

    def __init__(self, parent=None, width=96):
        super().__init__(parent)
        self.setFixedSize(width, 28)
        self.value = 1.0
        self.setCursor(Qt.CursorShape.PointingHandCursor)

    def set_value(self, v: float):
        v = max(0.0, min(1.0, v))
        if abs(v - self.value) > 1e-4:
            self.value = v
            self.update()

    def _from_x(self, x):
        self.set_value((x - 6) / max(1, self.width() - 12))
        self.moved.emit(self.value)

    def mousePressEvent(self, e):
        self._from_x(e.position().x())

    def mouseMoveEvent(self, e):
        if e.buttons():
            self._from_x(e.position().x())

    def wheelEvent(self, e):
        self.set_value(self.value + (0.05 if e.angleDelta().y() > 0 else -0.05))
        self.moved.emit(self.value)

    def paintEvent(self, _):
        p = QPainter(self)
        p.setRenderHint(QPainter.RenderHint.Antialiasing)
        cy, x0, x1 = self.height() / 2, 6.0, self.width() - 6.0
        p.setPen(Qt.PenStyle.NoPen)
        p.setBrush(theme.TRACK)
        p.drawRoundedRect(QRectF(x0, cy - 2, x1 - x0, 4), 2, 2)
        xv = x0 + (x1 - x0) * self.value
        p.setBrush(theme.TEXT)
        p.drawRoundedRect(QRectF(x0, cy - 2, xv - x0, 4), 2, 2)
        p.drawEllipse(QPointF(xv, cy), 6, 6)


class SeekBar(QWidget):
    """Timeline with buffered range, chapter gaps, hover scrub-preview and
    exact seeking.  Height grows smoothly on hover."""
    seek_requested = Signal(float, bool)      # seconds, exact
    hover_changed = Signal(float, float)      # seconds (-1 = left), x in widget

    def __init__(self, parent=None):
        super().__init__(parent)
        self.setMinimumHeight(26)
        self.setMouseTracking(True)
        self.setCursor(Qt.CursorShape.PointingHandCursor)
        self.duration = 0.0
        self.pos = 0.0
        self.buffered = 0.0
        self.chapters: list[float] = []
        self.skip_ranges: list[tuple[float, float]] = []    # ads / sponsors, drawn in amber
        self._hover_x: float | None = None
        self._drag = False
        self._grow = 0.0
        self._anim = QPropertyAnimation(self, b"grow", self)
        self._anim.setDuration(160)
        self._anim.setEasingCurve(QEasingCurve.Type.OutCubic)

    def get_grow(self):
        return self._grow

    def set_grow(self, v):
        self._grow = v
        self.update()

    grow = Property(float, get_grow, set_grow)

    def _px(self, t: float) -> float:
        """Device-pixel x of time t (what's actually visible)."""
        span = (self.width() - 16) * self.devicePixelRatioF()
        return span * min(1.0, t / self.duration) if self.duration > 0 else 0.0

    def set_state(self, pos=None, duration=None, buffered=None):
        # time-pos arrives ~every frame; only repaint when the playhead or
        # buffer edge moves by ≥ ½ device pixel, so a long film costs a few
        # repaints a minute instead of 60 per second.
        dirty = False
        if duration is not None and abs(self.duration - duration) > 1e-3:
            self.duration, dirty = duration, True
        for name, v in (("pos", pos), ("buffered", buffered)):
            if v is None:
                continue
            old = getattr(self, name)
            setattr(self, name, v)
            if abs(self._px(v) - self._px(old)) >= 0.5:
                dirty = True
        if dirty and not self._drag and self.isVisible():
            self.update()

    def _t(self, x: float) -> float:
        return max(0.0, min(1.0, (x - 8) / max(1.0, self.width() - 16))) * self.duration

    def enterEvent(self, e):
        self._anim.stop(); self._anim.setEndValue(1.0); self._anim.start()

    def leaveEvent(self, e):
        self._hover_x = None
        self.hover_changed.emit(-1, 0)
        self._anim.stop(); self._anim.setEndValue(0.0); self._anim.start()

    def mousePressEvent(self, e):
        if self.duration > 0 and e.button() == Qt.MouseButton.LeftButton:
            self._drag = True
            self.pos = self._t(e.position().x())
            self.seek_requested.emit(self.pos, False)   # fast keyframe seek while scrubbing
            self.update()

    def mouseMoveEvent(self, e):
        self._hover_x = e.position().x()
        if self.duration > 0:
            self.hover_changed.emit(self._t(self._hover_x), self._hover_x)
        if self._drag:
            self.pos = self._t(self._hover_x)
            self.seek_requested.emit(self.pos, False)
        self.update()

    def mouseReleaseEvent(self, e):
        if self._drag:
            self._drag = False
            self.pos = self._t(e.position().x())
            self.seek_requested.emit(self.pos, True)    # land frame-exact
            self.update()

    def paintEvent(self, _):
        p = QPainter(self)
        p.setRenderHint(QPainter.RenderHint.Antialiasing)
        x0, x1 = 8.0, self.width() - 8.0
        th = 4 + 3 * self._grow
        cy = self.height() / 2
        span = x1 - x0
        d = self.duration or 1.0
        # chapter gaps carve the bar into segments
        cuts = sorted(x0 + span * (c / d) for c in self.chapters if 0 < c < d)
        segs, last = [], x0
        for c in cuts:
            segs.append((last, c - 1.5))
            last = c + 1.5
        segs.append((last, x1))

        def fill(upto: float, brush):
            p.setBrush(brush)
            for a, b in segs:
                if upto <= a:
                    break
                p.drawRoundedRect(QRectF(a, cy - th / 2, min(b, upto) - a, th), th / 2, th / 2)

        p.setPen(Qt.PenStyle.NoPen)
        fill(x1, theme.TRACK)
        if self.buffered > 0:
            fill(x0 + span * min(1.0, self.buffered / d), theme.BUFFER)
        if self._hover_x is not None and not self._drag:
            fill(max(x0, min(self._hover_x, x1)), QColor(255, 255, 255, 60))
        if self.skip_ranges and self.duration:
            amber = QColor(theme.WARN)
            amber.setAlpha(200)
            p.setBrush(amber)
            for a, b in self.skip_ranges:
                xa, xb = x0 + span * max(0.0, a / d), x0 + span * min(1.0, b / d)
                p.drawRoundedRect(QRectF(xa, cy - th / 2, max(2.0, xb - xa), th), th / 2, th / 2)
        xp = x0 + span * min(1.0, self.pos / d) if self.duration else x0
        g = QLinearGradient(QPointF(x0, 0), QPointF(x1, 0))
        g.setColorAt(0, theme.ACCENT)
        g.setColorAt(1, theme.ACCENT_2)
        fill(xp, g)
        if self.duration:
            rad = 4 + 3.5 * self._grow
            p.setBrush(theme.TEXT)
            p.drawEllipse(QPointF(xp, cy), rad, rad)


# ----------------------------------------------------------- frame graph ---
class FrameGraph(QWidget):
    """Presentation-interval graph: one bar per displayed frame, coloured by
    how far it deviates from the ideal vsync interval."""

    def __init__(self, parent=None, samples=240):
        super().__init__(parent)
        self.samples: deque[float] = deque(maxlen=samples)
        self.target_ms = 1000 / 60
        self.setMinimumHeight(72)
        self._dirty = False
        t = QTimer(self)
        t.setInterval(100)        # repaint at 10 Hz, never per-frame
        t.timeout.connect(self._flush)
        t.start()

    def push(self, ms: float):
        self.samples.append(ms)
        self._dirty = True

    def _flush(self):
        if self._dirty and self.isVisible():
            self._dirty = False
            self.update()

    def stats(self) -> tuple[float, float, float]:
        if not self.samples:
            return 0.0, 0.0, 0.0
        s = sorted(self.samples)
        avg = sum(s) / len(s)
        p99 = s[min(len(s) - 1, int(len(s) * 0.99))]
        jitter = math.sqrt(sum((x - avg) ** 2 for x in s) / len(s))
        return avg, p99, jitter

    def paintEvent(self, _):
        p = QPainter(self)
        r = QRectF(self.rect())
        p.setRenderHint(QPainter.RenderHint.Antialiasing)
        p.setPen(Qt.PenStyle.NoPen)
        p.setBrush(QColor(255, 255, 255, 10))
        p.drawRoundedRect(r, 8, 8)
        if not self.samples:
            return
        top = self.target_ms * 3
        n = self.samples.maxlen or 1
        bw = r.width() / n
        ty = r.bottom() - r.height() * (self.target_ms / top)
        p.setPen(QPen(QColor(255, 255, 255, 50), 1, Qt.PenStyle.DashLine))
        p.drawLine(QPointF(r.left(), ty), QPointF(r.right(), ty))
        p.setPen(Qt.PenStyle.NoPen)
        x = r.right() - bw * len(self.samples)
        for v in self.samples:
            dev = abs(v - self.target_ms) / self.target_ms
            c = theme.GOOD if dev < 0.25 else theme.WARN if dev < 0.6 else theme.BAD
            h = r.height() * min(v, top) / top
            p.setBrush(c)
            p.drawRect(QRectF(x, r.bottom() - h, max(bw - 0.5, 0.5), h))
            x += bw


# ----------------------------------------------------------------- toast ---
class Toast(QWidget):
    """Transient centred message (volume, speed, track switched…)."""

    def __init__(self, parent=None):
        super().__init__(parent)
        self.setAttribute(Qt.WidgetAttribute.WA_TransparentForMouseEvents)
        self.text = ""
        self._opacity = 0.0
        self._anim = QPropertyAnimation(self, b"opacity", self)
        self._anim.setDuration(220)
        self._timer = QTimer(self, singleShot=True, interval=1100)
        self._timer.timeout.connect(lambda: self._fade(0.0))
        self.hide()

    def get_opacity(self):
        return self._opacity

    def set_opacity(self, v):
        self._opacity = v
        if v <= 0.001:
            self.hide()
        self.update()

    opacity = Property(float, get_opacity, set_opacity)

    def _fade(self, to):
        self._anim.stop(); self._anim.setEndValue(to); self._anim.start()

    def show_text(self, text: str):
        self.text = text
        fm = self.fontMetrics()
        w = fm.horizontalAdvance(text) + 44
        par = self.parentWidget()
        self.setGeometry(int((par.width() - w) / 2), int(par.height() * 0.14), w, fm.height() + 22)
        self.show()
        self.raise_()
        self._fade(1.0)
        self._timer.start()

    def paintEvent(self, _):
        p = QPainter(self)
        p.setOpacity(self._opacity)
        p.setRenderHint(QPainter.RenderHint.Antialiasing)
        r = QRectF(self.rect()).adjusted(0.5, 0.5, -0.5, -0.5)
        p.setBrush(theme.GLASS)
        p.setPen(QPen(theme.GLASS_EDGE, 1))
        p.drawRoundedRect(r, r.height() / 2, r.height() / 2)
        p.setPen(theme.TEXT)
        p.drawText(r, Qt.AlignmentFlag.AlignCenter, self.text)


class ThumbPreview(QWidget):
    """Floating scrub preview: thumbnail + timestamp + chapter name."""

    def __init__(self, parent=None):
        super().__init__(parent)
        self.setAttribute(Qt.WidgetAttribute.WA_TransparentForMouseEvents)
        self.img: QImage | None = None
        self.label = ""
        self.chapter = ""
        self.hide()

    def set_content(self, img: QImage | None, label: str, chapter: str):
        self.img, self.label, self.chapter = img, label, chapter
        tw = 240 if img is not None else 0
        th = int(tw * img.height() / max(1, img.width())) if img is not None else 0
        lines = 1 + (1 if chapter else 0)
        self.resize(max(tw, 110, self.fontMetrics().horizontalAdvance(chapter) + 24) + 8,
                    th + 8 + lines * (self.fontMetrics().height() + 2) + 10)
        self.update()

    def paintEvent(self, _):
        p = QPainter(self)
        p.setRenderHint(QPainter.RenderHint.Antialiasing)
        p.setRenderHint(QPainter.RenderHint.SmoothPixmapTransform)
        r = QRectF(self.rect()).adjusted(0.5, 0.5, -0.5, -0.5)
        p.setBrush(theme.GLASS)
        p.setPen(QPen(theme.GLASS_EDGE, 1))
        p.drawRoundedRect(r, 10, 10)
        y = 4.0
        if self.img is not None:
            tw = r.width() - 8
            th = tw * self.img.height() / max(1, self.img.width())
            clip = QPainterPath()
            ir = QRectF(4, 4, tw, th)
            clip.addRoundedRect(ir, 7, 7)
            p.save()
            p.setClipPath(clip)
            p.drawImage(ir, self.img)
            p.restore()
            y += th + 2
        fm = self.fontMetrics()
        p.setPen(theme.TEXT)
        if self.chapter:
            p.drawText(QRectF(0, y + 2, r.width(), fm.height()), Qt.AlignmentFlag.AlignCenter, self.chapter)
            y += fm.height() + 2
            p.setPen(theme.MUTED)
        p.drawText(QRectF(0, y + 3, r.width(), fm.height()), Qt.AlignmentFlag.AlignCenter, self.label)
