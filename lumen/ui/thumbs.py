"""Background scrub-preview generator.

Decodes keyframes only (``skip_frame=NONKEY``) in a worker thread and fills
the timeline coarse-to-fine (bisection order), so a usable preview exists
within a few hundred milliseconds even for multi-hour 4K files.
"""
from __future__ import annotations

import bisect
import threading

from PySide6.QtCore import QObject, Signal
from PySide6.QtGui import QImage

try:
    import av  # PyAV – bundles its own FFmpeg
except ImportError:  # previews are optional
    av = None

THUMB_W = 240


def bisect_order(n: int) -> list[int]:
    """0, n-1, mid, quarter points, … – every prefix is evenly spread."""
    if n <= 0:
        return []
    out, seen, spans = [], set(), [(0, n - 1)]
    for i in (0, n - 1):
        if i not in seen:
            out.append(i); seen.add(i)
    while spans:
        nxt = []
        for a, b in spans:
            if b - a < 2:
                continue
            m = (a + b) // 2
            if m not in seen:
                out.append(m); seen.add(m)
            nxt += [(a, m), (m, b)]
        spans = nxt
    out += [i for i in range(n) if i not in seen]
    return out


class ThumbCache(QObject):
    updated = Signal(int)   # number of thumbnails available

    def __init__(self, parent=None):
        super().__init__(parent)
        self._times: list[float] = []
        self._imgs: dict[float, QImage] = {}
        self._lock = threading.Lock()
        self._thread: threading.Thread | None = None
        self._stop = threading.Event()

    def clear(self):
        self.stop()
        with self._lock:
            self._times, self._imgs = [], {}

    def nearest(self, t: float) -> QImage | None:
        with self._lock:
            if not self._times:
                return None
            i = bisect.bisect_left(self._times, t)
            cands = [self._times[j] for j in (i - 1, i) if 0 <= j < len(self._times)]
            best = min(cands, key=lambda x: abs(x - t))
            return self._imgs.get(best)

    def start(self, path: str, duration: float, stream_index: int | None = None):
        self.clear()
        if av is None or not duration or duration <= 0:
            return
        n = int(max(12, min(200, duration / 3)))
        targets = [duration * (i + 0.5) / n for i in range(n)]
        self._stop = stop = threading.Event()

        def work():
            try:
                with av.open(path, options={"probesize": "5000000"}) as c:
                    vs = [s for s in c.streams.video
                          if not (s.disposition & av.stream.Disposition.attached_pic)]
                    if not vs:
                        return
                    st = next((s for s in vs if s.index == stream_index), vs[0])
                    st.codec_context.skip_frame = "NONKEY"
                    st.thread_type = "AUTO"
                    tb = float(st.time_base or 1 / 1000)
                    start = float(st.start_time * tb) if st.start_time else 0.0
                    for k, i in enumerate(bisect_order(n)):
                        if stop.is_set():
                            return
                        t = targets[i]
                        try:
                            c.seek(int((t + start) / tb), stream=st, backward=True, any_frame=False)
                            frame = next(c.decode(st), None)
                        except (av.error.FFmpegError, StopIteration, ValueError):
                            continue
                        if frame is None:
                            continue
                        h = max(2, int(THUMB_W * frame.height / max(1, frame.width)) // 2 * 2)
                        rgb = frame.reformat(width=THUMB_W, height=h, format="rgb24",
                                             interpolation="AREA")
                        arr = rgb.to_ndarray()
                        img = QImage(arr.data, arr.shape[1], arr.shape[0], arr.strides[0],
                                     QImage.Format.Format_RGB888).copy()
                        with self._lock:
                            bisect.insort(self._times, t)
                            self._imgs[t] = img
                        if k < 8 or k % 8 == 0:
                            self.updated.emit(len(self._times))
                    self.updated.emit(len(self._times))
            except Exception:  # corrupt/unsupported file: previews just stay empty
                return

        self._thread = threading.Thread(target=work, name="lumen-thumbs", daemon=True)
        self._thread.start()

    def stop(self):
        self._stop.set()
        if self._thread is not None:
            self._thread.join(2.0)
            self._thread = None
