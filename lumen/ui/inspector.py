"""Media DNA inspector: slide-in panel showing everything the tracer found,
why each track was ranked where it was, live renderer telemetry and the
complete raw metadata tree."""
from __future__ import annotations

import html
import json

from PySide6.QtCore import QRectF, Qt, Signal
from PySide6.QtGui import QPainter, QPen
from PySide6.QtWidgets import (QFrame, QHBoxLayout, QLabel, QLineEdit, QPushButton,
                               QScrollArea, QStackedWidget, QTreeWidget, QTreeWidgetItem,
                               QVBoxLayout, QWidget)

from ..probe import MediaInfo, StreamInfo
from ..quality import Ranked, Selection
from . import theme
from .widgets import FrameGraph, fmt_time

MUTED = theme.MUTED.name()


def _sz(n: int | None) -> str:
    if not n:
        return "—"
    for unit in ("B", "KB", "MB", "GB", "TB"):
        if n < 1024 or unit == "TB":
            return f"{n:.1f} {unit}" if unit != "B" else f"{n} B"
        n /= 1024
    return "—"


def _br(b: int | None) -> str:
    if not b:
        return "—"
    return f"{b / 1e6:.2f} Mb/s" if b >= 1e6 else f"{b / 1e3:.0f} kb/s"


def _rows(pairs: list[tuple[str, object]]) -> str:
    out = []
    for k, v in pairs:
        if v in (None, "", [], {}):
            continue
        out.append(f"<tr><td style='color:{MUTED};padding:1px 14px 1px 0'>{html.escape(k)}</td>"
                   f"<td>{html.escape(str(v))}</td></tr>")
    return "<table cellspacing=0 cellpadding=0>" + "".join(out) + "</table>"


def badge_html(badges: list[str]) -> str:
    out = []
    for b in badges:
        key = next((k for k in theme.BADGE_COLORS if b.startswith(k)), None)
        col = theme.BADGE_COLORS.get(key, "#c9c9d6")
        out.append(f"<span style='color:{col};font-weight:600'>{html.escape(b)}</span>")
    return " &nbsp;·&nbsp; ".join(out)


class Card(QFrame):
    clicked = Signal()

    def __init__(self, title: str, body: str, active=False, clickable=False, parent=None):
        super().__init__(parent)
        self.active, self.clickable = active, clickable
        lay = QVBoxLayout(self)
        lay.setContentsMargins(14, 11, 14, 12)
        lay.setSpacing(5)
        if title:
            t = QLabel(title)
            t.setFont(theme.ui_font(10, theme.QFont.Weight.DemiBold))
            t.setTextFormat(Qt.TextFormat.RichText)
            t.setWordWrap(True)
            lay.addWidget(t)
        if body:
            b = QLabel(body)
            b.setFont(theme.ui_font(9))
            b.setTextFormat(Qt.TextFormat.RichText)
            b.setWordWrap(True)
            b.setTextInteractionFlags(Qt.TextInteractionFlag.TextSelectableByMouse)
            lay.addWidget(b)
        if clickable:
            self.setCursor(Qt.CursorShape.PointingHandCursor)
            self.setToolTip("Click to switch to this track")

    def mouseReleaseEvent(self, e):
        if self.clickable:
            self.clicked.emit()

    def paintEvent(self, _):
        p = QPainter(self)
        p.setRenderHint(QPainter.RenderHint.Antialiasing)
        r = QRectF(self.rect()).adjusted(0.5, 0.5, -0.5, -0.5)
        p.setBrush(theme.QColor(255, 255, 255, 16 if not self.active else 24))
        p.setPen(QPen(theme.ACCENT if self.active else theme.QColor(255, 255, 255, 20), 1.2 if self.active else 1))
        p.drawRoundedRect(r, 12, 12)


class Segmented(QWidget):
    changed = Signal(int)

    def __init__(self, labels: list[str], parent=None):
        super().__init__(parent)
        lay = QHBoxLayout(self)
        lay.setContentsMargins(0, 0, 0, 0)
        lay.setSpacing(4)
        self.btns = []
        for i, l in enumerate(labels):
            b = QPushButton(l)
            b.setCheckable(True)
            b.setCursor(Qt.CursorShape.PointingHandCursor)
            b.clicked.connect(lambda _=False, i=i: self.select(i))
            b.setFont(theme.ui_font(9, theme.QFont.Weight.Medium))
            b.setStyleSheet(
                "QPushButton{background:transparent;border:none;border-radius:8px;padding:6px 12px;"
                f"color:{MUTED}}}QPushButton:hover{{background:rgba(255,255,255,18);color:#fff}}"
                "QPushButton:checked{background:rgba(124,92,255,150);color:#fff}")
            lay.addWidget(b)
            self.btns.append(b)
        lay.addStretch(1)
        self.select(0)

    def select(self, i: int):
        for j, b in enumerate(self.btns):
            b.setChecked(i == j)
        self.changed.emit(i)


class Inspector(QWidget):
    track_requested = Signal(str, int)   # kind ("video"/"audio"/"sub"), ffprobe index
    title_requested = Signal(int)        # DVD title number
    embedded_requested = Signal(int)     # index into the embedded list
    export_requested = Signal()
    closed = Signal()
    WIDTH = 440

    def __init__(self, parent=None):
        super().__init__(parent)
        self.setFixedWidth(self.WIDTH)
        self.info: MediaInfo | None = None
        self._dvd: tuple | None = None
        self._embedded: tuple[list, int] = ([], 0)
        self.sel: Selection | None = None
        self.playing: dict[str, int | None] = {}
        root = QVBoxLayout(self)
        root.setContentsMargins(18, 18, 14, 14)
        root.setSpacing(12)

        head = QHBoxLayout()
        self.title = QLabel("Media DNA")
        self.title.setFont(theme.ui_font(13, theme.QFont.Weight.Bold))
        head.addWidget(self.title, 1)
        exp = QPushButton("Export")
        exp.setCursor(Qt.CursorShape.PointingHandCursor)
        exp.setToolTip("Save the full trace as JSON")
        exp.setStyleSheet("QPushButton{background:rgba(255,255,255,18);border:none;border-radius:8px;"
                          "padding:5px 12px}QPushButton:hover{background:rgba(255,255,255,34)}")
        exp.clicked.connect(self.export_requested)
        head.addWidget(exp)
        close = QPushButton("✕")
        close.setCursor(Qt.CursorShape.PointingHandCursor)
        close.setFixedSize(30, 30)
        close.setStyleSheet("QPushButton{background:transparent;border:none;border-radius:15px;font-size:14px}"
                            "QPushButton:hover{background:rgba(255,255,255,24)}")
        close.clicked.connect(self.closed)
        head.addWidget(close)
        root.addLayout(head)

        self.badges = QLabel()
        self.badges.setTextFormat(Qt.TextFormat.RichText)
        self.badges.setWordWrap(True)
        self.badges.setFont(theme.ui_font(9.5))
        root.addWidget(self.badges)

        self.seg = Segmented(["Overview", "Streams", "Live", "Raw"])
        root.addWidget(self.seg)
        self.stack = QStackedWidget()
        root.addWidget(self.stack, 1)
        self.pages = []
        for _ in range(3):
            sa = QScrollArea()
            sa.setWidgetResizable(True)
            sa.setHorizontalScrollBarPolicy(Qt.ScrollBarPolicy.ScrollBarAlwaysOff)
            host = QWidget()
            lay = QVBoxLayout(host)
            lay.setContentsMargins(0, 0, 6, 0)
            lay.setSpacing(10)
            lay.addStretch(1)
            sa.setWidget(host)
            self.stack.addWidget(sa)
            self.pages.append(lay)
        # live page widgets are persistent (updated every second, never rebuilt)
        live = self.pages[2]
        self.graph = FrameGraph()
        self.graph_lbl = QLabel()
        self.graph_lbl.setFont(theme.mono_font(8.5))
        self.live_lbl = QLabel()
        self.live_lbl.setFont(theme.mono_font(8.5))
        self.live_lbl.setTextFormat(Qt.TextFormat.RichText)
        self.live_lbl.setWordWrap(True)
        self.live_lbl.setTextInteractionFlags(Qt.TextInteractionFlag.TextSelectableByMouse)
        sub = QLabel("Frame pacing · last 240 presented frames (dashed = display refresh)")
        sub.setStyleSheet(f"color:{MUTED}")
        sub.setFont(theme.ui_font(8.5))
        for w in (sub, self.graph, self.graph_lbl, self.live_lbl):
            live.insertWidget(live.count() - 1, w)
        # raw page
        raw = QWidget()
        rl = QVBoxLayout(raw)
        rl.setContentsMargins(0, 0, 0, 0)
        self.filter = QLineEdit()
        self.filter.setPlaceholderText("Filter keys / values…")
        self.filter.textChanged.connect(self._filter_raw)
        self.tree = QTreeWidget()
        self.tree.setHeaderLabels(["Key", "Value"])
        self.tree.setColumnWidth(0, 190)
        self.tree.setFont(theme.mono_font(8.5))
        self.tree.setUniformRowHeights(True)
        rl.addWidget(self.filter)
        rl.addWidget(self.tree, 1)
        self.stack.addWidget(raw)
        self.seg.changed.connect(self.stack.setCurrentIndex)

    # ------------------------------------------------------------- render --
    def paintEvent(self, _):
        p = QPainter(self)
        p.setRenderHint(QPainter.RenderHint.Antialiasing)
        r = QRectF(self.rect()).adjusted(0, 0, 0, 0)
        p.setPen(Qt.PenStyle.NoPen)
        p.setBrush(theme.QColor(14, 14, 20, 236))
        p.drawRect(r)
        p.setPen(QPen(theme.GLASS_EDGE, 1))
        p.drawLine(r.topLeft(), r.bottomLeft())

    def _clear(self, lay: QVBoxLayout):
        while lay.count() > 1:
            w = lay.takeAt(0).widget()
            if w:
                w.deleteLater()

    def _add(self, lay: QVBoxLayout, w: QWidget):
        lay.insertWidget(lay.count() - 1, w)

    def _section(self, lay, text):
        l = QLabel(text.upper())
        l.setFont(theme.ui_font(8, theme.QFont.Weight.Bold))
        l.setStyleSheet(f"color:{MUTED};letter-spacing:1px;padding-top:4px")
        self._add(lay, l)

    def set_media(self, info: MediaInfo, sel: Selection):
        self.info, self.sel, self._dvd = info, sel, None
        name = info.tags.get("title") or info.path.replace("\\", "/").rsplit("/", 1)[-1]
        self.title.setText(name)
        self.title.setToolTip(info.path)
        self.badges.setText(badge_html(sel.badges))
        self._build_overview()
        self._build_streams()
        self._build_raw()

    def set_playing(self, kind: str, ff_index: int | None):
        if self.playing.get(kind) != ff_index:
            self.playing[kind] = ff_index
            if kind == "dvd" and self._dvd:
                self.set_dvd(*self._dvd)
            elif self.info:
                self._build_streams()

    def set_embedded(self, found: list, current: int):
        """Remember embedded videos; they're listed at the top of Overview."""
        self._embedded = (found, current)

    def _embedded_cards(self, lay):
        found, current = self._embedded
        if not found:
            return
        web = not hasattr(found[0], "container")
        self._section(lay, f"{'Videos on this page' if web else 'Embedded videos'} · {len(found)}")
        for i, e in enumerate(found):
            detail = e.label.replace(f"{e.title} · ", "", 1) if web and e.title else e.label
            detail = detail.removeprefix(f"{e.where} · ")           # the card title already says where
            c = Card(html.escape(e.where), html.escape(detail), active=(i == current), clickable=True)
            c.setToolTip("Click to play this video")
            c.clicked.connect(lambda i=i: self.embedded_requested.emit(i))
            self._add(lay, c)

    def set_dvd(self, disc: str, titles: list[tuple[int, float, int]]):
        """Overview page for a DVD: every title, clickable to play it."""
        self.info = self.sel = None
        self._dvd = (disc, titles)
        self.title.setText(disc)
        self.badges.setText(badge_html(["DVD-Video", f"{len(titles)} titles", "Menus"]))
        lay = self.pages[0]
        self._clear(lay)
        self._clear(self.pages[1])
        self.tree.clear()
        self._section(lay, f"Titles · {len(titles)}")
        cur = self.playing.get("dvd")
        for n, dur, chapters in titles:
            c = Card(f"Title {n}", _rows([("Duration", fmt_time(dur, True)), ("Chapters", chapters)]),
                     active=(n == cur), clickable=True)
            c.setToolTip("Click to play this title")
            c.clicked.connect(lambda n=n: self.title_requested.emit(n))
            self._add(lay, c)

    def _build_overview(self):
        lay, info, sel = self.pages[0], self.info, self.sel
        self._clear(lay)
        self._embedded_cards(lay)
        v, a = sel.best_video, sel.best_audio
        self._section(lay, "Container")
        self._add(lay, Card(html.escape(info.container_long or info.container), _rows([
            ("Format", info.container), ("Duration", fmt_time(info.duration, True) if info.duration else "live / unknown"),
            ("Size", _sz(info.size)), ("Overall bitrate", _br(info.bitrate)),
            ("Streams", f"{len(info.video)} video · {len(info.audio)} audio · {len(info.subtitles)} subtitle"
                        + (f" · {len(info.of_kind('attachment'))} attachment" if info.of_kind('attachment') else "")),
            ("Start offset", f"{info.start_time:.3f} s" if info.start_time else None),
            *[(k.title(), v_) for k, v_ in info.tags.items() if k not in ("encoder",) and len(str(v_)) < 120][:12],
            ("Encoder", info.tags.get("encoder")),
        ])))
        if v:
            self._section(lay, "Best picture")
            self._add(lay, Card(html.escape(v.label), self._video_rows(v)))
            if v.hdr and v.hdr.format != "SDR":
                h = v.hdr
                self._add(lay, Card(f"HDR · {html.escape(h.format)}", _rows([
                    ("Mastering peak", f"{h.mastering_max_lum:g} nits" if h.mastering_max_lum else None),
                    ("Mastering black", f"{h.mastering_min_lum:g} nits" if h.mastering_min_lum is not None else None),
                    ("MaxCLL", f"{h.max_cll} nits" if h.max_cll else None),
                    ("MaxFALL", f"{h.max_fall} nits" if h.max_fall else None),
                    ("DV profile / level", f"{h.dolby_vision_profile} / {h.dolby_vision_level}"
                        if h.dolby_vision_profile is not None else None),
                    ("Layers", ", ".join(h.layers) if h.layers else None),
                    ("Primaries", ", ".join(f"{k}={v_:.4f}" for k, v_ in (h.mastering_primaries or {}).items())),
                ])))
        if a:
            self._section(lay, "Best sound")
            self._add(lay, Card(html.escape(a.label), self._audio_rows(a)))
        if info.chapters:
            self._section(lay, f"Chapters · {len(info.chapters)}")
            body = "<br>".join(f"<span style='color:{MUTED}'>{fmt_time(c.start, True)}</span>&nbsp;&nbsp;"
                               f"{html.escape(c.title)}" for c in info.chapters[:200])
            self._add(lay, Card("", body))

    def _video_rows(self, v: StreamInfo) -> str:
        return _rows([
            ("Codec", f"{v.codec_long or v.codec}"), ("Profile", v.profile), ("Level", v.level),
            ("Resolution", f"{v.width}×{v.height}" + (f" (coded {v.coded_width}×{v.coded_height})"
                           if v.coded_width and (v.coded_width, v.coded_height) != (v.width, v.height) else "")),
            ("Aspect", f"SAR {v.sar} · DAR {v.dar}" if v.dar else None),
            ("Frame rate", f"{v.fps:.3f} fps" + (" (variable)" if v.vfr else "") if v.fps else None),
            ("Scan", f"interlaced ({v.interlaced})" if v.interlaced else "progressive"),
            ("Pixel format", v.pix_fmt), ("Bit depth", f"{v.bit_depth}-bit" if v.bit_depth else None),
            ("Chroma", v.chroma), ("Range", v.color_range), ("Matrix", v.color_space),
            ("Primaries", v.color_primaries), ("Transfer", v.color_transfer),
            ("Rotation", f"{v.rotation:g}°" if v.rotation else None),
            ("Bitrate", _br(v.bitrate) if v.bitrate else None),
            ("Frames", f"{v.frames:,}" if v.frames else None),
            ("Lossless", "yes" if v.lossless else None),
        ])

    def _audio_rows(self, a: StreamInfo) -> str:
        return _rows([
            ("Codec", a.codec_long or a.codec), ("Profile", a.profile),
            ("Channels", f"{a.channels} ({a.channel_layout})" if a.channel_layout else a.channels),
            ("Sample rate", f"{a.sample_rate:,} Hz" if a.sample_rate else None),
            ("Sample format", a.sample_fmt), ("Bit depth", f"{a.bit_depth}-bit" if a.bit_depth else None),
            ("Bitrate", _br(a.bitrate) if a.bitrate else None), ("Object audio", a.object_audio),
            ("Lossless", "yes" if a.lossless else None), ("Language", a.language),
        ])

    def _rank_card(self, kind: str, r: Ranked, rank: int, rows: str) -> Card:
        s = r.stream
        playing = self.playing.get(kind) == s.index
        star = "<span style='color:#7c5cff'>▶ playing</span> &nbsp;" if playing else ""
        best = " <span style='color:#40dc8c'>★ best</span>" if rank == 0 and (kind != "sub" or r.score > 0) else ""
        title = f"{star}{html.escape(s.label)}{best}"
        why = (f"<div style='color:{MUTED};margin-top:4px'>score {r.score:.1f} — "
               f"{html.escape('; '.join(r.reasons))}</div>")
        c = Card(title, rows + why, active=playing, clickable=True)
        c.clicked.connect(lambda k=kind, i=s.index: self.track_requested.emit(k, i))
        return c

    def _build_streams(self):
        lay, sel = self.pages[1], self.sel
        self._clear(lay)
        for kind, label, ranked, rows in (
                ("video", "Video", sel.video, self._video_rows),
                ("audio", "Audio", sel.audio, self._audio_rows),
                ("sub", "Subtitles", sel.subtitles, lambda s: _rows([
                    ("Codec", s.codec_long or s.codec), ("Type", "bitmap" if s.bitmap else "text"),
                    ("Forced", "yes" if s.forced else None), ("SDH", "yes" if s.hearing_impaired else None)]))):
            if not ranked:
                continue
            self._section(lay, f"{label} · {len(ranked)} ranked")
            for i, r in enumerate(ranked):
                self._add(lay, self._rank_card(kind, r, i, rows(r.stream)))
        att = self.info.of_kind("attachment")
        if att:
            self._section(lay, f"Attachments · {len(att)}")
            self._add(lay, Card("", "<br>".join(html.escape(
                f"{s.tags.get('filename', '?')}  ({s.tags.get('mimetype', s.codec)})") for s in att)))

    # ------------------------------------------------------------- raw ----
    def _build_raw(self):
        self.tree.clear()
        raw = dict(self.info.raw)

        def add(parent, key, val):
            if isinstance(val, dict):
                it = QTreeWidgetItem(parent, [str(key), f"{{{len(val)}}}"])
                for k, v in val.items():
                    add(it, k, v)
            elif isinstance(val, list):
                it = QTreeWidgetItem(parent, [str(key), f"[{len(val)}]"])
                for i, v in enumerate(val):
                    label = i
                    if isinstance(v, dict) and "codec_type" in v:
                        label = f"{i} · {v.get('codec_type')} · {v.get('codec_name', '')}"
                    add(it, label, v)
            else:
                it = QTreeWidgetItem(parent, [str(key), str(val)])
                it.setToolTip(1, str(val))
            return it

        for k, v in raw.items():
            top = add(self.tree, k, v)
            top.setExpanded(k in ("format", "streams"))
        self._filter_raw(self.filter.text())

    def _filter_raw(self, text: str):
        text = text.lower().strip()

        def visit(it: QTreeWidgetItem) -> bool:
            hit = not text or text in it.text(0).lower() or text in it.text(1).lower()
            child_hit = False
            for i in range(it.childCount()):
                child_hit |= visit(it.child(i))
            it.setHidden(not (hit or child_hit))
            if text and child_hit:
                it.setExpanded(True)
            return hit or child_hit

        for i in range(self.tree.topLevelItemCount()):
            visit(self.tree.topLevelItem(i))

    def export_json(self) -> str:
        return json.dumps({"trace": json.loads(self.info.to_json()) if self.info else None}, indent=2)

    # ------------------------------------------------------------- live ---
    def update_live(self, st: dict, present: tuple[float, float, float]):
        if not self.isVisible() or self.stack.currentIndex() != 2:
            return
        avg, p99, jit = present
        dfps = st.get("display-fps") or st.get("estimated-display-fps")
        vfps = st.get("container-fps") or st.get("estimated-vf-fps")
        if dfps:
            # ideal present interval: whole vsyncs per video frame (24p@60Hz
            # alternates 2/3 -> 2.5), or every vsync when interpolating
            per = 1.0 if (st.get("interpolation") or not vfps) else max(1.0, dfps / vfps)
            if abs(per - round(per)) < 0.05:
                per = round(per)
            self.graph.target_ms = per * 1000.0 / dfps
        self.graph_lbl.setText(f"present avg {avg:5.2f} ms ({1000 / avg if avg else 0:5.1f} fps) · "
                               f"p99 {p99:5.2f} ms · jitter {jit:4.2f} ms")
        vp = st.get("video-params") or {}
        op = st.get("video-out-params") or {}
        load = (st["render-ms"] / st["budget-ms"]) if st.get("render-ms") and st.get("budget-ms") else None
        lc = theme.GOOD if (load or 0) < .6 else theme.WARN if (load or 0) < .85 else theme.BAD

        def f(x, n=2, suf=""):
            return "—" if x is None else (f"{x:.{n}f}{suf}" if isinstance(x, (int, float)) else str(x))
        rows = [
            ("Quality tier", f"{st.get('tier-name')} ({'auto' if st.get('auto-quality') else 'locked'}) · {st.get('tier-reason')}"),
            ("GPU render", f"<span style='color:{lc.name()}'>{f(st.get('render-ms'))} ms"
                           f"{f' · {load:.0%} of budget' if load is not None else ''}</span>"),
            ("Decoder", f"{st.get('video-codec') or '—'}"),
            ("HW decode", st.get("hwdec-current") or "no (software)"),
            ("Video fps", f"{f(st.get('container-fps'), 3)} container · {f(st.get('estimated-vf-fps'), 3)} measured"),
            ("Display", f"{f(dfps, 3)} Hz · sync {st.get('video-sync') or '—'}"
                        f"{' · interpolating' if st.get('interpolation') else ''}"),
            ("Dropped", f"{st.get('frame-drop-count') or 0} vo · {st.get('decoder-frame-drop-count') or 0} decoder"),
            ("Delayed / mistimed", f"{st.get('vo-delayed-frame-count') or 0} / {st.get('mistimed-frame-count') or 0}"),
            ("Vsync jitter", f(st.get("vsync-jitter"), 4)),
            ("A/V sync", f"{f((st.get('avsync') or 0) * 1000, 1)} ms"),
            ("Source", f"{vp.get('w', '—')}×{vp.get('h', '—')} {vp.get('pixelformat', '')} "
                       f"{vp.get('primaries', '')}/{vp.get('gamma', '')}"),
            ("Output", f"{op.get('w', '—')}×{op.get('h', '—')} {op.get('pixelformat', '')} "
                       f"{op.get('primaries', '')}/{op.get('gamma', '')} peak {op.get('sig-peak', '—')}"),
            ("Bitrate now", f"V {_br(st.get('video-bitrate'))} · A {_br(st.get('audio-bitrate'))}"),
            ("Cache", f"{f(st.get('demuxer-cache-duration'), 1)} s ahead"),
            ("Renderer", st.get("current-vo") or "—"),
        ]
        self.live_lbl.setText("<table cellspacing=0>" + "".join(
            f"<tr><td style='color:{MUTED};padding:2px 12px 2px 0'>{k}</td><td>{v}</td></tr>" for k, v in rows)
            + "</table>")
