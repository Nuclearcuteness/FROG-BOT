"""DVD-Video with full interactive menus.

libdvdnav runs the DVD virtual machine: menus, button commands, still
frames, chapter/title jumps, region/parental state.  Lumen reads the MPEG-PS
sectors it emits and streams them to mpv through a custom ``lumendvd://``
protocol.  Button highlights are drawn by Lumen (keyboard + mouse), so menus
stay sharp at any window size.

Discontinuities (channel hops after a button press, still frames, menu
calls) end the current stream *segment*; the session then asks the player
to reopen ``lumendvd://<generation>``, which carries on from wherever the VM
now is.  Each segment is tagged with a generation number so a stale demuxer
can never steal sectors from the new one.
"""
from __future__ import annotations

import ctypes
import ctypes.util
import os
import sys
import threading
import time
from dataclasses import dataclass, field
from typing import Callable

BLOCK = 2048
DVDNAV_STATUS_OK = 1
EV_BLOCK_OK, EV_NOP, EV_STILL, EV_SPU, EV_AUDIO, EV_VTS, EV_CELL, EV_NAV, EV_STOP, EV_HIGHLIGHT, \
    EV_CLUT, _EV11, EV_HOP, EV_WAIT = range(14)
MENU_ESCAPE, MENU_TITLE, MENU_ROOT, MENU_SUBPICTURE, MENU_AUDIO, MENU_ANGLE, MENU_PART = 0, 2, 3, 4, 5, 6, 7


class DVDError(RuntimeError):
    pass


class _Highlight(ctypes.Structure):
    _fields_ = [("palette", ctypes.c_uint32), ("sx", ctypes.c_uint16), ("sy", ctypes.c_uint16),
                ("ex", ctypes.c_uint16), ("ey", ctypes.c_uint16), ("pts", ctypes.c_uint32),
                ("buttonN", ctypes.c_uint32)]


class _HighlightEvent(ctypes.Structure):
    _fields_ = [("display", ctypes.c_int), ("palette", ctypes.c_uint32), ("sx", ctypes.c_uint16),
                ("sy", ctypes.c_uint16), ("ex", ctypes.c_uint16), ("ey", ctypes.c_uint16),
                ("pts", ctypes.c_uint32), ("buttonN", ctypes.c_uint32)]


class _SpuEvent(ctypes.Structure):
    _fields_ = [("physical_wide", ctypes.c_int), ("physical_letterbox", ctypes.c_int),
                ("physical_pan_scan", ctypes.c_int), ("logical", ctypes.c_int)]


class _AudioEvent(ctypes.Structure):
    _fields_ = [("physical", ctypes.c_int), ("logical", ctypes.c_int)]


class _CellEvent(ctypes.Structure):
    _fields_ = [("cellN", ctypes.c_int), ("pgN", ctypes.c_int), ("cell_length", ctypes.c_int64),
                ("pg_length", ctypes.c_int64), ("pgc_length", ctypes.c_int64),
                ("cell_start", ctypes.c_int64), ("pg_start", ctypes.c_int64)]


_LIB = None
_LIBC = None


def _free(ptr):
    """Release memory libdvdnav malloc'd for us (chapter time tables)."""
    global _LIBC
    if not ptr:
        return
    if _LIBC is None:
        _LIBC = ctypes.cdll.msvcrt if sys.platform == "win32" else ctypes.CDLL(ctypes.util.find_library("c"))
        _LIBC.free.argtypes = [ctypes.c_void_p]
    _LIBC.free(ctypes.cast(ptr, ctypes.c_void_p))


def _lib():
    global _LIB
    if _LIB is not None:
        return _LIB
    names = [ctypes.util.find_library("dvdnav")]
    if sys.platform == "win32":
        names += ["libdvdnav-4.dll", "dvdnav.dll"]
    elif sys.platform == "darwin":
        names += ["libdvdnav.4.dylib", "/opt/homebrew/lib/libdvdnav.dylib", "/usr/local/lib/libdvdnav.dylib"]
    else:
        names += ["libdvdnav.so.4", "libdvdnav.so"]
    for n in filter(None, names):
        try:
            lib = ctypes.CDLL(n)
            break
        except OSError:
            continue
    else:
        raise DVDError("libdvdnav not found – install libdvdnav (it ships with mpv/VLC)")
    P, I32, U32 = ctypes.c_void_p, ctypes.c_int32, ctypes.c_uint32
    pI32, pU32 = ctypes.POINTER(I32), ctypes.POINTER(U32)
    sig = {
        "dvdnav_open": ([ctypes.POINTER(P), ctypes.c_char_p], I32),
        "dvdnav_close": ([P], I32),
        "dvdnav_err_to_string": ([P], ctypes.c_char_p),
        "dvdnav_set_readahead_flag": ([P, I32], I32),
        "dvdnav_set_PGC_positioning_flag": ([P, I32], I32),
        "dvdnav_menu_language_select": ([P, ctypes.c_char_p], I32),
        "dvdnav_audio_language_select": ([P, ctypes.c_char_p], I32),
        "dvdnav_spu_language_select": ([P, ctypes.c_char_p], I32),
        "dvdnav_get_next_block": ([P, ctypes.c_char_p, pI32, pI32], I32),
        "dvdnav_still_skip": ([P], I32),
        "dvdnav_wait_skip": ([P], I32),
        "dvdnav_get_number_of_titles": ([P, pI32], I32),
        "dvdnav_get_number_of_parts": ([P, I32, pI32], I32),
        "dvdnav_title_play": ([P, I32], I32),
        "dvdnav_part_play": ([P, I32, I32], I32),
        "dvdnav_menu_call": ([P, I32], I32),
        "dvdnav_current_title_info": ([P, pI32, pI32], I32),
        "dvdnav_get_current_time": ([P], ctypes.c_int64),
        "dvdnav_describe_title_chapters": ([P, I32, ctypes.POINTER(ctypes.POINTER(ctypes.c_uint64)),
                                            ctypes.POINTER(ctypes.c_uint64)], U32),
        "dvdnav_time_search": ([P, ctypes.c_uint64], I32),
        "dvdnav_next_pg_search": ([P], I32),
        "dvdnav_prev_pg_search": ([P], I32),
        "dvdnav_go_up": ([P], I32),
        "dvdnav_get_current_nav_pci": ([P], P),
        "dvdnav_get_current_highlight": ([P, pI32], I32),
        "dvdnav_get_highlight_area": ([P, I32, I32, ctypes.POINTER(_Highlight)], I32),
        "dvdnav_upper_button_select": ([P, P], I32),
        "dvdnav_lower_button_select": ([P, P], I32),
        "dvdnav_left_button_select": ([P, P], I32),
        "dvdnav_right_button_select": ([P, P], I32),
        "dvdnav_button_activate": ([P, P], I32),
        "dvdnav_button_select": ([P, P, I32], I32),
        "dvdnav_mouse_select": ([P, P, I32, I32], I32),
        "dvdnav_mouse_activate": ([P, P, I32, I32], I32),
        "dvdnav_get_title_string": ([P, ctypes.POINTER(ctypes.c_char_p)], I32),
        "dvdnav_get_video_aspect": ([P], ctypes.c_uint8),
        "dvdnav_get_video_resolution": ([P, pU32, pU32], I32),
        "dvdnav_is_domain_vts": ([P], ctypes.c_int8),
        "dvdnav_is_domain_vmgm": ([P], ctypes.c_int8),
        "dvdnav_is_domain_vtsm": ([P], ctypes.c_int8),
        "dvdnav_audio_stream_to_lang": ([P, ctypes.c_uint8], ctypes.c_uint16),
        "dvdnav_spu_stream_to_lang": ([P, ctypes.c_uint8], ctypes.c_uint16),
        "dvdnav_get_audio_logical_stream": ([P, ctypes.c_uint8], ctypes.c_int8),
        "dvdnav_get_spu_logical_stream": ([P, ctypes.c_uint8], ctypes.c_int8),
    }
    for name, (args, res) in sig.items():
        fn = getattr(lib, name, None)
        if fn is None:
            continue  # very old libdvdnav: the feature using it degrades gracefully
        fn.argtypes, fn.restype = args, res
    _LIB = lib
    return lib


def available() -> bool:
    try:
        _lib()
        return True
    except DVDError:
        return False


def is_dvd_path(path: str) -> bool:
    """VIDEO_TS folder (or its parent / an IFO inside it), .iso image or optical device."""
    p = path.rstrip("/\\")
    low = p.lower()
    if low.endswith((".iso", ".img")) and os.path.isfile(p):
        return True
    if low.endswith(".ifo") and os.path.basename(os.path.dirname(p)).upper() == "VIDEO_TS":
        return True
    if os.path.isdir(p):
        return (os.path.basename(p).upper() == "VIDEO_TS" and
                any(f.upper() == "VIDEO_TS.IFO" for f in os.listdir(p))) or \
            any(f.upper() == "VIDEO_TS" for f in os.listdir(p))
    return low.startswith("/dev/") or (len(p) == 2 and p[1] == ":")  # /dev/sr0, D:


def _lang(code: int) -> str:
    return (chr(code >> 8) + chr(code & 0xFF)).strip("\x00 ") if code and code != 0xFFFF else ""


@dataclass
class Button:
    n: int
    x0: int
    y0: int
    x1: int
    y1: int


@dataclass
class MenuState:
    in_menu: bool = False
    buttons: list[Button] = field(default_factory=list)
    selected: int = 0
    width: int = 720
    height: int = 480
    aspect: float = 4 / 3


@dataclass
class TitleState:
    title: int = 0
    chapter: int = 0
    titles: int = 0
    chapters: int = 0
    duration: float = 0.0
    chapter_starts: list[float] = field(default_factory=list)


class DVDSession:
    """One opened disc.  Thread-safe: mpv's demuxer thread calls
    ``read`` while the GUI calls navigation methods."""

    def __init__(self, path: str, lang: str = "en"):
        lib = _lib()
        self.path = path
        if path.lower().endswith(".ifo"):
            path = os.path.dirname(os.path.dirname(path))
        elif os.path.basename(path.rstrip("/\\")).upper() == "VIDEO_TS":
            path = os.path.dirname(path.rstrip("/\\"))
        self._h = ctypes.c_void_p()
        if lib.dvdnav_open(ctypes.byref(self._h), os.fsencode(path)) != DVDNAV_STATUS_OK:
            raise DVDError(f"could not open DVD at {path}")
        self.lib = lib
        self.lock = threading.RLock()
        lib.dvdnav_set_readahead_flag(self._h, 1)
        lib.dvdnav_set_PGC_positioning_flag(self._h, 1)
        for fn in ("dvdnav_menu_language_select", "dvdnav_audio_language_select", "dvdnav_spu_language_select"):
            getattr(lib, fn)(self._h, lang.encode())
        self.gen = 0
        self.menu = MenuState()
        self.title = TitleState()
        self.still: float | None = None      # seconds (inf) while sitting on a still frame
        self.segment_start: tuple[int, float] = (0, 0.0)   # (generation, title time at its first sector)
        self.stopped = False
        self.closed = False
        self._buf = ctypes.create_string_buffer(BLOCK)
        self._last_e_ptm: int | None = None
        self._last_buttons_key = None
        self._still_timer: threading.Timer | None = None
        # callbacks (set by the player); all may be called from the demuxer thread
        self.on_restart: Callable[[int], None] = lambda gen: None
        self.on_menu: Callable[[MenuState], None] = lambda m: None
        self.on_title: Callable[[TitleState], None] = lambda t: None
        self.on_audio: Callable[[int], None] = lambda physical: None
        self.on_spu: Callable[[int], None] = lambda physical: None
        self.on_stop: Callable[[], None] = lambda: None
        n = ctypes.c_int32()
        lib.dvdnav_get_number_of_titles(self._h, ctypes.byref(n))
        self.title.titles = n.value
        t = ctypes.c_char_p()
        self.disc_title = (t.value.decode(errors="replace").strip()
                           if lib.dvdnav_get_title_string(self._h, ctypes.byref(t)) == DVDNAV_STATUS_OK and t.value
                           else os.path.basename(path.rstrip("/\\")) or "DVD")

    # ------------------------------------------------------------ streams --
    def url(self) -> str:
        return f"lumendvd://{self.gen}"

    def new_segment(self) -> "DVDStream":
        with self.lock:
            self.gen += 1
            return DVDStream(self, self.gen)

    def _restart(self):
        """End the running segment and have the player reopen at the VM's position."""
        with self.lock:
            self.gen += 1
            g = self.gen
        self.on_restart(g)

    def _read_into(self, gen: int, size: int) -> bytes:
        """Pull sectors until we have data, or the segment must end."""
        out = bytearray()
        lib, h, buf = self.lib, self._h, self._buf
        ev, ln = ctypes.c_int32(), ctypes.c_int32()
        while len(out) + BLOCK <= max(size, BLOCK):
            with self.lock:
                if self.closed or gen != self.gen or self.stopped:
                    break
                if lib.dvdnav_get_next_block(h, buf, ctypes.byref(ev), ctypes.byref(ln)) != DVDNAV_STATUS_OK:
                    self.stopped = True
                    break
                e = ev.value
                if e == EV_BLOCK_OK:
                    out += buf.raw[:BLOCK]
                    continue
                if e == EV_NAV:
                    self._update_menu()
                    # PTS continuity check (pci_gi_t: vobu_s_ptm @12, vobu_e_ptm @16, big-endian
                    # on disc but libdvdread byte-swaps into host order)
                    pci = lib.dvdnav_get_current_nav_pci(h)
                    if pci:
                        s_ptm = ctypes.c_uint32.from_address(pci + 12).value
                        e_ptm = ctypes.c_uint32.from_address(pci + 16).value
                        prev, self._last_e_ptm = self._last_e_ptm, e_ptm
                        if out and prev is not None and abs(int(s_ptm) - int(prev)) > 9000:  # >0.1 s jump
                            self.gen += 1          # timestamps restart: cut here, reopen cleanly
                            threading.Thread(target=self.on_restart, args=(self.gen,), daemon=True).start()
                            break
                elif e == EV_HIGHLIGHT:
                    he = _HighlightEvent.from_buffer_copy(buf.raw[:ctypes.sizeof(_HighlightEvent)])
                    if he.display and he.buttonN != self.menu.selected:
                        self.menu.selected = he.buttonN
                        self.on_menu(self.menu)
                elif e == EV_SPU:
                    se = _SpuEvent.from_buffer_copy(buf.raw[:ctypes.sizeof(_SpuEvent)])
                    self.on_spu(se.physical_wide if se.physical_wide >= 0 else se.logical)
                elif e == EV_AUDIO:
                    ae = _AudioEvent.from_buffer_copy(buf.raw[:ctypes.sizeof(_AudioEvent)])
                    self.on_audio(ae.physical)
                elif e in (EV_VTS, EV_CELL):
                    self._update_title()
                elif e == EV_WAIT:
                    lib.dvdnav_wait_skip(h)
                elif e == EV_HOP:
                    if out:              # discontinuity: finish this segment cleanly
                        self.gen += 1
                        threading.Thread(target=self.on_restart, args=(self.gen,), daemon=True).start()
                        break
                elif e == EV_STILL:
                    length = ctypes.c_int.from_buffer_copy(buf.raw[:4]).value
                    self._enter_still(length)
                    break                # end segment: mpv drains and holds the last frame
                elif e == EV_STOP:
                    self.stopped = True
                    self.on_stop()
                    break
        return bytes(out)

    def _enter_still(self, length: int):
        self.still = float("inf") if length == 0xFF else float(length)
        self._update_menu(force=True)
        if self._still_timer:
            self._still_timer.cancel()
        if length != 0xFF:
            self._still_timer = threading.Timer(max(0.0, length), self._finish_still)
            self._still_timer.daemon = True
            self._still_timer.start()

    def _finish_still(self):
        with self.lock:
            if self.still is None or self.closed:
                return
            self.still = None
            self.lib.dvdnav_still_skip(self._h)
        self._restart()

    # -------------------------------------------------------------- state --
    def _in_menu(self) -> bool:
        return bool(self.lib.dvdnav_is_domain_vmgm(self._h) or self.lib.dvdnav_is_domain_vtsm(self._h))

    def _update_menu(self, force=False):
        in_menu = self._in_menu()
        pci = self.lib.dvdnav_get_current_nav_pci(self._h)
        buttons = []
        if pci:
            hl = _Highlight()
            for b in range(1, 37):
                if self.lib.dvdnav_get_highlight_area(pci, b, 0, ctypes.byref(hl)) != DVDNAV_STATUS_OK:
                    break
                if hl.ex > hl.sx and hl.ey > hl.sy:
                    buttons.append(Button(b, hl.sx, hl.sy, hl.ex, hl.ey))
        cur = ctypes.c_int32()
        self.lib.dvdnav_get_current_highlight(self._h, ctypes.byref(cur))
        w, hh = ctypes.c_uint32(720), ctypes.c_uint32(480)
        self.lib.dvdnav_get_video_resolution(self._h, ctypes.byref(w), ctypes.byref(hh))
        aspect = 16 / 9 if self.lib.dvdnav_get_video_aspect(self._h) == 3 else 4 / 3
        key = (in_menu, tuple((b.n, b.x0, b.y0, b.x1, b.y1) for b in buttons), cur.value, w.value, hh.value)
        if force or key != self._last_buttons_key:
            self._last_buttons_key = key
            self.menu = MenuState(in_menu=in_menu or bool(buttons), buttons=buttons, selected=cur.value,
                                  width=w.value or 720, height=hh.value or 480, aspect=aspect)
            self.on_menu(self.menu)

    def _update_title(self):
        t, p = ctypes.c_int32(), ctypes.c_int32()
        self.lib.dvdnav_current_title_info(self._h, ctypes.byref(t), ctypes.byref(p))
        st = self.title
        if t.value != st.title:
            st.title = t.value
            st.chapter_starts, st.duration, st.chapters = [], 0.0, 0
            if t.value > 0:
                times = ctypes.POINTER(ctypes.c_uint64)()
                dur = ctypes.c_uint64()
                n = self.lib.dvdnav_describe_title_chapters(self._h, t.value, ctypes.byref(times), ctypes.byref(dur))
                st.duration = dur.value / 90000.0
                # chapter table holds each chapter's *end*; starts are 0 + previous ends
                ends = [times[i] / 90000.0 for i in range(n)] if n and times else []
                _free(times)
                st.chapter_starts = [0.0] + ends[:-1] if ends else []
                st.chapters = n
        st.chapter = p.value if t.value > 0 else 0
        self.on_title(st)

    def position(self) -> float:
        with self.lock:
            if self.title.title <= 0:
                return 0.0
            return max(0.0, self.lib.dvdnav_get_current_time(self._h) / 90000.0)

    def titles_info(self) -> list[tuple[int, float, int]]:
        """[(title, duration seconds, chapters)] for every title on the disc."""
        out = []
        with self.lock:
            for t in range(1, self.title.titles + 1):
                times = ctypes.POINTER(ctypes.c_uint64)()
                dur = ctypes.c_uint64()
                n = self.lib.dvdnav_describe_title_chapters(self._h, t, ctypes.byref(times), ctypes.byref(dur))
                _free(times)
                out.append((t, dur.value / 90000.0, int(n)))
        return out

    def audio_langs(self) -> dict[int, str]:
        """physical stream number -> language for the current title."""
        out = {}
        with self.lock:
            for i in range(8):
                ph = self.lib.dvdnav_get_audio_logical_stream(self._h, i)
                if ph >= 0:
                    out[ph] = _lang(self.lib.dvdnav_audio_stream_to_lang(self._h, i))
        return out

    # ----------------------------------------------------------- controls --
    def _act(self, fn_name: str, *args, restart=True) -> bool:
        with self.lock:
            if self.closed:
                return False
            pci = self.lib.dvdnav_get_current_nav_pci(self._h)
            fn = getattr(self.lib, fn_name)
            ok = (fn(self._h, pci, *args) if fn_name.startswith(("dvdnav_upper", "dvdnav_lower", "dvdnav_left",
                                                                   "dvdnav_right", "dvdnav_button", "dvdnav_mouse"))
                  else fn(self._h, *args)) == DVDNAV_STATUS_OK
            was_still = self.still is not None
            if restart and ok:
                if self._still_timer:
                    self._still_timer.cancel()
                self.still = None
                if was_still:
                    self.lib.dvdnav_still_skip(self._h)
            self._update_menu()
        if restart and ok:
            self._restart()
        return ok

    def select(self, direction: str) -> bool:
        return self._act(f"dvdnav_{ {'up': 'upper', 'down': 'lower'}.get(direction, direction)}_button_select",
                         restart=False)

    def select_button(self, n: int) -> bool:
        return self._act("dvdnav_button_select", n, restart=False)

    def activate(self) -> bool:
        return self._act("dvdnav_button_activate")

    def mouse_move(self, x: int, y: int) -> bool:
        return self._act("dvdnav_mouse_select", x, y, restart=False)

    def mouse_click(self, x: int, y: int) -> bool:
        return self._act("dvdnav_mouse_activate", x, y)

    def menu_call(self, which: int = MENU_ROOT) -> bool:
        return self._act("dvdnav_menu_call", which) or self._act("dvdnav_menu_call", MENU_TITLE)

    def go_up(self) -> bool:
        return self._act("dvdnav_go_up")

    def next_chapter(self) -> bool:
        return self._act("dvdnav_next_pg_search")

    def prev_chapter(self) -> bool:
        return self._act("dvdnav_prev_pg_search")

    def play_title(self, title: int, chapter: int = 1) -> bool:
        return self._act("dvdnav_part_play", title, chapter)

    def seek(self, seconds: float) -> bool:
        if self.title.title <= 0:
            return False
        return self._act("dvdnav_time_search", ctypes.c_uint64(int(max(0.0, seconds) * 90000)))

    def close(self):
        with self.lock:
            if self.closed:
                return
            self.closed = True
            self.gen += 1
            if self._still_timer:
                self._still_timer.cancel()
            self.lib.dvdnav_close(self._h)


# Per-segment mpv options: MPEG-PS, small probe and read-ahead so the VM (menus,
# highlights, title clock) stays within a fraction of a second of what's on screen.
SEGMENT_OPTIONS = ("demuxer-lavf-format=mpeg,demuxer-lavf-probesize=262144,"
                   "demuxer-lavf-analyzeduration=0.4,cache=no,demuxer-readahead-secs=0.5,"
                   "demuxer-max-bytes=8MiB")


class DVDStream:
    """mpv stream object for one segment (see python-mpv stream protocol)."""

    def __init__(self, session: DVDSession, gen: int):
        self.s, self.gen = session, gen
        self.size = None
        self.start_time: float | None = None

    def read(self, size: int) -> bytes:
        if self.gen != self.s.gen or self.s.closed:
            return b""
        if self.start_time is None:
            self.start_time = self.s.position()
            self.s.segment_start = (self.gen, self.start_time)
        return self.s._read_into(self.gen, min(size, 16 * BLOCK))

    def close(self):
        pass

    def cancel(self):
        pass


def wait_until(pred, timeout: float, step: float = 0.01) -> bool:
    end = time.monotonic() + timeout
    while time.monotonic() < end:
        if pred():
            return True
        time.sleep(step)
    return pred()
