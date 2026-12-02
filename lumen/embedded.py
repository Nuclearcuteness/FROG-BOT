"""Find videos embedded inside other files.

Layers, cheapest first:
  1. archive documents  – DOCX/PPTX/XLSX, ODF, EPUB, ZIP, APK… members
  2. PDF                – every stream is inflated (FlateDecode) and sniffed,
                          /EmbeddedFile attachments included
  3. signature carving  – any binary is scanned for container signatures and
                          each hit is measured by walking that container's own
                          structure (MP4 boxes, EBML segment, RIFF/AVIX, FLV
                          tags, ASF objects, Ogg pages, TS/M2TS sync, PS packs)

Every candidate is validated by actually probing it (ffprobe on the exact
byte range via the ``subfile`` protocol), so false positives are discarded.
"""
from __future__ import annotations

import hashlib
import mmap
import os
import re
import struct
import tempfile
import zipfile
import zlib
from dataclasses import dataclass

from .probe import MediaInfo, ProbeError, probe

ASF_GUID = bytes.fromhex("3026B2758E66CF11A6D900AA0062CE6C")
ASF_DATA = bytes.fromhex("3626B2758E66CF11A6D900AA0062CE6C")
MXF_KEY = bytes.fromhex("060E2B34020501010D0102010102")   # header partition pack: a real MXF starts here
ASF_TRAILERS = [bytes.fromhex(g) for g in ("90080033B1E5CF1189F400A0C90349CB", "D329E2D6DA35D111903400A0C90349BE",
                                            "F803B1FEAD12644C840F2A1D2F7AD48C", "D03FB73C4A0C0348953DEDF7B6228F0C")]
IMAGE_BRANDS = {b"heic", b"heix", b"mif1", b"msf1", b"avif", b"avis", b"jpx ", b"crx "}
VIDEO_EXT = {".mp4", ".m4v", ".mov", ".mkv", ".webm", ".avi", ".wmv", ".asf", ".flv", ".mpg", ".mpeg",
             ".ts", ".m2ts", ".mts", ".vob", ".ogv", ".3gp", ".3g2", ".mxf", ".dv", ".swf", ".gif"}

# signature -> (offset of signature within the container, container name)
SIGNATURES = [
    (b"ftyp", 4, "mp4"), (b"\x1aE\xdf\xa3", 0, "matroska"), (b"RIFF", 0, "avi"),
    (b"FLV\x01", 0, "flv"), (ASF_GUID, 0, "asf"), (b"OggS", 0, "ogg"),
    (b"\x00\x00\x01\xba", 0, "mpegps"), (MXF_KEY, 0, "mxf"), (b".RMF", 0, "rm"),
]
CACHE = os.path.join(tempfile.gettempdir(), "lumen-embedded")
# self-synchronising formats: every pack/page boundary is a valid start
STREAMLIKE = {"mpegps", "mpegts", "m2ts", "ogg", "mxf"}


@dataclass
class Embedded:
    source: str            # the outer file
    where: str             # human description of the location
    container: str
    path: str              # file holding the bytes (source itself, or an extracted temp file)
    offset: int = 0
    length: int | None = None
    info: MediaInfo | None = None

    @property
    def url(self) -> str:
        """ffmpeg/ffprobe-readable URL of exactly these bytes."""
        if self.offset == 0 and (self.length is None or self.length == os.path.getsize(self.path)):
            return self.path
        end = self.offset + (self.length or (os.path.getsize(self.path) - self.offset))
        return f"subfile,,start,{self.offset},end,{end},,:{self.path}"

    @property
    def label(self) -> str:
        v = self.info.video[0] if self.info and self.info.video else None
        size = self.length or (os.path.getsize(self.path) - self.offset)
        bits = [self.where, self.container.upper(), f"{size / 1e6:.1f} MB"]
        if v:
            bits.insert(2, f"{v.codec} {v.width}×{v.height}")
        return " · ".join(bits)


# ------------------------------------------------------------------ sniff --
def sniff(b: bytes) -> str | None:
    if len(b) >= 12 and b[4:8] == b"ftyp" and b[8:12] not in IMAGE_BRANDS:
        return "mp4"
    if b[:4] == b"\x1aE\xdf\xa3":
        return "matroska"
    if b[:4] == b"RIFF" and b[8:12] in (b"AVI ", b"AVIX"):
        return "avi"
    if b[:4] == b"FLV\x01":
        return "flv"
    if b[:16] == ASF_GUID:
        return "asf"
    if b[:4] == b"OggS" and (b"theora" in b[:80] or b"OVP80" in b[:80] or b"\x80kate" in b[:80]):
        return "ogg"
    if len(b) > 376 and b[0] == 0x47 and b[188] == 0x47 and b[376] == 0x47:
        return "mpegts"
    if len(b) > 388 and b[4] == 0x47 and b[196] == 0x47 and b[388] == 0x47:
        return "m2ts"
    if b[:4] == b"\x00\x00\x01\xba":
        return "mpegps"
    if b[:14] == MXF_KEY:
        return "mxf"
    if b[:4] == b".RMF":
        return "rm"
    if b[:3] in (b"FWS", b"CWS", b"ZWS"):
        return "swf"
    return None


# ------------------------------------------------------- structure walkers --
def _be32(m, p):
    return struct.unpack_from(">I", m, p)[0]


def _vint(m, p) -> tuple[int, int]:
    """EBML variable-length integer -> (value, length); value -1 = unknown size."""
    first = m[p]
    ln = 1
    mask = 0x80
    while ln <= 8 and not first & mask:
        mask >>= 1
        ln += 1
    if ln > 8:
        raise ValueError("bad vint")
    val = first & (mask - 1)
    for i in range(1, ln):
        val = (val << 8) | m[p + i]
    if val == (1 << (7 * ln)) - 1:
        val = -1
    return val, ln


def measure(m, off: int, kind: str, end: int) -> int | None:
    """Length in bytes of the container starting at ``off`` (None = not valid)."""
    try:
        if kind == "mp4":
            p, seen = off, set()
            while p + 8 <= end:
                size, typ = _be32(m, p), bytes(m[p + 4:p + 8])
                if not re.fullmatch(rb"[a-zA-Z0-9 \xa9]{4}", typ):
                    break
                if size == 1:
                    size = struct.unpack_from(">Q", m, p + 8)[0]
                elif size == 0:
                    size = end - p
                if size < 8 or p + size > end:
                    if typ == b"mdat":          # truncated mdat: take what exists
                        p = end
                        seen.add(typ)
                    break
                seen.add(typ)
                p += size
            return p - off if b"ftyp" in seen and ({b"moov", b"moof"} & seen) else None
        if kind == "matroska":
            hsize, hl = _vint(m, off + 4)
            p = off + 4 + hl + hsize
            if bytes(m[p:p + 4]) != b"\x18\x53\x80\x67":   # Segment
                return None
            ssize, sl = _vint(m, p + 4)
            return (end - off) if ssize < 0 else min(end, p + 4 + sl + ssize) - off
        if kind == "avi":
            p = off
            while p + 12 <= end and bytes(m[p:p + 4]) == b"RIFF" and bytes(m[p + 8:p + 12]) in (b"AVI ", b"AVIX"):
                p += 8 + struct.unpack_from("<I", m, p + 4)[0]
            return min(p, end) - off if p > off else None
        if kind == "flv":
            p = off + struct.unpack_from(">I", m, off + 5)[0] + 4
            tags = 0
            while p + 11 <= end and m[p] in (8, 9, 18):
                size = int.from_bytes(m[p + 1:p + 4], "big")
                nxt = p + 11 + size + 4
                if nxt > end or struct.unpack_from(">I", m, nxt - 4)[0] != size + 11:
                    break
                p, tags = nxt, tags + 1
            return p - off if tags else None
        if kind == "asf":
            hsize = struct.unpack_from("<Q", m, off + 16)[0]
            p = off + hsize
            if bytes(m[p:p + 16]) != ASF_DATA:
                return None
            q = min(end, p + struct.unpack_from("<Q", m, p + 16)[0])
            while q + 24 <= end and bytes(m[q:q + 16]) in ASF_TRAILERS:   # index objects after the data
                sz = struct.unpack_from("<Q", m, q + 16)[0]
                if sz < 24 or q + sz > end:
                    break
                q += sz
            return q - off
        if kind == "ogg":
            p, video = off, False
            while p + 27 <= end and bytes(m[p:p + 4]) == b"OggS":
                nseg = m[p + 26]
                body = sum(m[p + 27:p + 27 + nseg])
                if not video and (b"theora" in m[p:p + 120] or b"OVP80" in m[p:p + 120]):
                    video = True
                p += 27 + nseg + body
            return p - off if video else None
        if kind in ("mpegts", "m2ts"):
            pkt, sync = (188, 0) if kind == "mpegts" else (192, 4)
            p, n = off, 0
            while p + pkt <= end and m[p + sync] == 0x47:
                p, n = p + pkt, n + 1
            return p - off if n >= 64 else None
        if kind == "mpegps":
            # walk pack headers and PES packets; stop at end code or non-start-code
            p, packs = off, 0
            while p + 6 <= end and bytes(m[p:p + 3]) == b"\x00\x00\x01":
                sid = m[p + 3]
                if sid == 0xB9:                         # program end code
                    p += 4
                    break
                if sid == 0xBA:                         # pack header (MPEG-2 or MPEG-1)
                    p += (14 + (m[p + 13] & 7)) if (m[p + 4] & 0xC0) == 0x40 else 12
                    packs += 1
                elif sid >= 0xBB:                       # system header / PES with length
                    p += 6 + struct.unpack_from(">H", m, p + 4)[0]
                else:
                    break
            return min(p, end) - off if packs >= 2 else None
        if kind in ("mxf", "rm", "swf"):
            return end - off
    except (struct.error, ValueError, IndexError):
        return None
    return None


def _ts_candidates(m, end: int, limit: int):
    """MPEG-TS has no magic: find 0x47 sync runs at 188-byte stride."""
    p, out = 0, []
    while len(out) < limit:
        p = m.find(b"\x47", p, end)
        if p < 0 or p + 188 * 8 > end:
            break
        if all(m[p + 188 * k] == 0x47 for k in range(1, 8)):
            out.append((p, "mpegts"))
            p += 188 * 64
            # skip the rest of this run
            while p < end and m[p] == 0x47:
                p += 188
        else:
            p += 1
    return out


def carve(path: str, limit: int = 64, data: bytes | None = None) -> list[tuple[int, int, str]]:
    """[(offset, length, container)] of every structurally-valid container.
    A container spanning the whole input (the file itself) doesn't hide
    containers nested inside it, e.g. a WebM attached to an MKV."""
    hits: list[tuple[int, int, str]] = []
    f = None
    if data is None:
        size = os.path.getsize(path)
        if size < 64:
            return []
        f = open(path, "rb")
        m = mmap.mmap(f.fileno(), 0, access=mmap.ACCESS_READ)
    else:
        m, size = data, len(data)
    try:
        cands = []
        for sig, delta, kind in SIGNATURES:
            p = 0
            while len(cands) < limit * 8:
                i = m.find(sig, p)
                if i < 0:
                    break
                p = i + 1
                if i - delta >= 0:
                    cands.append((i - delta, kind))
        cands += _ts_candidates(m, size, limit)
        covered: list[tuple[int, int]] = []
        whole_kind = None                      # kind of a container spanning the whole input
        for off, kind in sorted(cands):
            if any(a <= off < b for a, b in covered):
                continue                       # inside a container we already have
            if whole_kind == kind and kind in STREAMLIKE:
                continue                       # any pack/page boundary of a PS/TS/Ogg looks like a new stream
            if kind != "mpegts" and sniff(bytes(m[off:off + 400])) not in (kind, "m2ts" if kind == "mpegts" else kind):
                continue
            ln = measure(m, off, kind, size)
            if ln and ln > 1024:
                hits.append((off, ln, kind))
                if off == 0 and ln >= size - 16:
                    whole_kind = kind
                else:
                    covered.append((off, off + ln))
            if len(hits) >= limit:
                break
    finally:
        if f:
            m.close()
            f.close()
    return hits


# --------------------------------------------------------------- formats --
def _materialize(data: bytes, tag: str) -> str:
    os.makedirs(CACHE, exist_ok=True)
    out = os.path.join(CACHE, hashlib.sha1(data[:1 << 20] + str(len(data)).encode()).hexdigest()[:16]
                       + "_" + re.sub(r"[^\w.]+", "_", tag)[-60:])
    if not os.path.exists(out):
        with open(out, "wb") as f:
            f.write(data)
    return out


def _from_zip(path: str) -> list[Embedded]:
    out = []
    with zipfile.ZipFile(path) as z:
        for zi in z.infolist():
            if zi.is_dir() or zi.file_size < 1024:
                continue
            ext = os.path.splitext(zi.filename)[1].lower()
            with z.open(zi) as fh:
                head = fh.read(512)
            kind = sniff(head)
            if not kind and ext not in VIDEO_EXT:
                if head[:4] == b"PK\x03\x04" and zi.file_size < 2 << 30:     # nested archive
                    inner = _materialize(z.read(zi), os.path.basename(zi.filename))
                    out += [Embedded(path, f"{zi.filename} ▸ {e.where}", e.container, e.path, e.offset, e.length)
                            for e in _from_zip(inner)]
                continue
            stored = zi.compress_type == zipfile.ZIP_STORED
            if stored:                 # play in place: no copy needed
                with open(path, "rb") as fh:
                    fh.seek(zi.header_offset + 26)
                    n, x = struct.unpack("<HH", fh.read(4))
                data_off = zi.header_offset + 30 + n + x
                out.append(Embedded(path, zi.filename, kind or ext[1:], path, data_off, zi.file_size))
            else:
                out.append(Embedded(path, zi.filename, kind or ext[1:],
                                    _materialize(z.read(zi), os.path.basename(zi.filename))))
    return out


_PDF_STREAM = re.compile(rb"(\d+)\s+(\d+)\s+obj\s*<<(.*?)>>\s*stream\r?\n", re.S)


def _from_pdf(path: str) -> list[Embedded]:
    out = []
    with open(path, "rb") as f:
        data = f.read()
    for m in _PDF_STREAM.finditer(data):
        obj, d = m.group(1).decode(), m.group(3)
        start = m.end()
        ln = re.search(rb"/Length\s+(\d+)(?!\s+\d+\s+R)", d)
        stop = start + int(ln.group(1)) if ln else data.find(b"endstream", start)
        raw = data[start:stop]
        if b"/FlateDecode" in d:
            try:
                raw = zlib.decompressobj().decompress(raw)
            except zlib.error:
                continue
        elif re.search(rb"/Filter", d):
            continue                       # DCT/JBIG2/etc: images, not video
        kind = sniff(raw[:512])
        is_file = b"/EmbeddedFile" in d
        if kind or (is_file and len(raw) > 4096):
            out.append(Embedded(path, f"PDF object {obj}" + (" (attached file)" if is_file else ""),
                                kind or "file", _materialize(raw, f"pdf_obj{obj}")))
        elif len(raw) > 1 << 16:
            for off, n, k in carve("", 8, data=raw):
                out.append(Embedded(path, f"PDF object {obj} @ {off:#x}", k,
                                    _materialize(raw[off:off + n], f"pdf_obj{obj}_{off:x}")))
    return out


def weak_guess(path: str, info: MediaInfo) -> bool:
    """True when lavf only *guessed* the format (low probe score) and the
    file doesn't start with any container signature, e.g. a document or
    blob that happens to contain MPEG start codes somewhere."""
    score = (info.raw.get("format") or {}).get("probe_score", 100)
    if score >= 75:
        return False
    with open(path, "rb") as f:
        return sniff(f.read(1024)) is None


def scan(path: str, validate: bool = True) -> list[Embedded]:
    """Every playable video found inside ``path``, best first."""
    found: list[Embedded] = []
    with open(path, "rb") as f:
        head = f.read(1024)
    own = sniff(head)
    if zipfile.is_zipfile(path):
        try:
            found += _from_zip(path)
        except (zipfile.BadZipFile, OSError):
            pass
    if head.startswith(b"%PDF"):
        found += _from_pdf(path)
    known = {(e.path, e.offset) for e in found}
    for off, ln, kind in carve(path):
        if off == 0 and own == kind:
            continue                            # that's the file itself, not something embedded
        if any(e.path == path and e.offset <= off < e.offset + (e.length or 0) for e in found):
            continue
        if (path, off) not in known:
            found.append(Embedded(path, f"offset {off:#x}", kind, path, off, ln))
    # the same bytes can surface twice (e.g. an uncompressed PDF stream is
    # also found by carving): keep the first, most descriptive, sighting
    seen, unique = set(), []
    for e in found:
        with open(e.path, "rb") as fh:
            fh.seek(e.offset)
            head = fh.read(1 << 16)
        key = (hashlib.sha1(head).digest(), e.length or os.path.getsize(e.path) - e.offset)
        if key not in seen:
            seen.add(key)
            unique.append(e)
    found = unique
    if not validate:
        return found
    good = []
    for e in found:
        try:
            e.info = probe(e.url, deep=False, timeout=15)
        except ProbeError:
            continue
        if e.info.video:
            good.append(e)
    from .quality import select
    good.sort(key=lambda e: -(select(e.info).video[0].score if e.info.video else 0))
    return good
