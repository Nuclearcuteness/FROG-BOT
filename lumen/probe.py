"""Deep media tracer.

Walks a media file (or URL) down to its raw metadata using ffprobe: container,
every stream, codec profile/level, bit depth, chroma subsampling, colour
pipeline, HDR signalling (HDR10, HDR10+, HLG, Dolby Vision), frame-level side
data, chapters, programs, attachments and tags.  Nothing here touches Qt, so it
can be used headless (``python -m lumen --probe file``).
"""
from __future__ import annotations

import json
import re
import shutil
import subprocess
from concurrent.futures import ThreadPoolExecutor
from dataclasses import asdict, dataclass, field
from fractions import Fraction
from typing import Any

FFPROBE = shutil.which("ffprobe") or "ffprobe"

# Pixel formats whose bit depth can't be read from the name alone.
_PIX_DEPTH_SPECIAL = {
    "p010le": 10, "p010be": 10, "p012le": 12, "p016le": 16, "p210le": 10, "p410le": 10,
    "nv12": 8, "nv21": 8, "nv16": 8, "nv24": 8, "rgb24": 8, "bgr24": 8, "rgba": 8,
    "bgra": 8, "argb": 8, "abgr": 8, "rgb0": 8, "bgr0": 8, "0rgb": 8, "0bgr": 8, "pal8": 8,
    "gray": 8, "ya8": 8, "rgb48le": 16, "rgb48be": 16, "rgba64le": 16, "rgba64be": 16,
    "x2rgb10le": 10, "x2bgr10le": 10, "y210le": 10, "xv30le": 10, "v210": 10,
    "monow": 1, "monob": 1, "rgb565le": 6, "rgb555le": 5, "uyvy422": 8, "yuyv422": 8,
}

_LOSSLESS_AUDIO = {"flac", "alac", "truehd", "mlp", "wavpack", "ape", "tta", "pcm_s16le",
                   "pcm_s24le", "pcm_s32le", "pcm_f32le", "pcm_s16be", "pcm_s24be", "pcm_f64le"}
_LOSSLESS_VIDEO = {"ffv1", "huffyuv", "ffvhuff", "utvideo", "magicyuv", "rawvideo", "png",
                   "qtrle", "lagarith", "r210", "v210"}
_BITMAP_SUBS = {"hdmv_pgs_subtitle", "dvd_subtitle", "dvb_subtitle", "xsub"}


class ProbeError(RuntimeError):
    pass


def _f(v: Any) -> float | None:
    """Parse ffprobe numbers / rationals ("30000/1001", "N/A") into floats."""
    if v in (None, "", "N/A", "0/0"):
        return None
    try:
        if isinstance(v, str) and "/" in v:
            fr = Fraction(v)
            return float(fr) if fr.denominator else None
        return float(v)
    except (ValueError, ZeroDivisionError):
        return None


def _i(v: Any) -> int | None:
    x = _f(v)
    return int(x) if x is not None else None


def pix_fmt_depth(pix_fmt: str | None) -> int | None:
    if not pix_fmt:
        return None
    if pix_fmt in _PIX_DEPTH_SPECIAL:
        return _PIX_DEPTH_SPECIAL[pix_fmt]
    m = re.search(r"p(\d{1,2})(?:le|be)?$", pix_fmt)
    if m:
        return int(m.group(1))
    if re.match(r"^(yuvj?|yuva|gbra?p|gray|ya)\d*p?$", pix_fmt) or pix_fmt.endswith("p"):
        return 8
    m = re.search(r"(\d{2})(?:le|be)$", pix_fmt)  # gray10le, gray16be
    if m:
        return int(m.group(1))
    return None


def chroma_subsampling(pix_fmt: str | None) -> str | None:
    if not pix_fmt:
        return None
    for tag in ("444", "422", "420", "411", "410", "440"):
        if tag in pix_fmt:
            return f"4:{tag[1]}:{tag[2]}"
    if pix_fmt.startswith(("nv12", "nv21", "p010", "p012", "p016")):
        return "4:2:0"
    if pix_fmt.startswith(("nv16", "p210", "y210", "uyvy", "yuyv", "v210")):
        return "4:2:2"
    if pix_fmt.startswith(("rgb", "bgr", "gbr", "argb", "abgr", "x2", "nv24", "p410", "xv30")):
        return "4:4:4"
    if pix_fmt.startswith(("gray", "ya", "mono")):
        return "mono"
    return None


@dataclass
class HDRInfo:
    format: str = "SDR"                    # SDR | HDR10 | HDR10+ | HLG | Dolby Vision ...
    dolby_vision_profile: int | None = None
    dolby_vision_level: int | None = None
    dolby_vision_compat: int | None = None
    max_cll: int | None = None             # nits
    max_fall: int | None = None            # nits
    mastering_max_lum: float | None = None
    mastering_min_lum: float | None = None
    mastering_primaries: dict | None = None
    layers: list[str] = field(default_factory=list)


@dataclass
class StreamInfo:
    index: int
    kind: str                              # video | audio | subtitle | attachment | data
    codec: str
    codec_long: str = ""
    profile: str | None = None
    language: str | None = None
    title: str | None = None
    default: bool = False
    forced: bool = False
    bitrate: int | None = None
    duration: float | None = None
    frames: int | None = None
    tags: dict = field(default_factory=dict)
    disposition: dict = field(default_factory=dict)
    raw: dict = field(default_factory=dict)
    # video
    width: int | None = None
    height: int | None = None
    coded_width: int | None = None
    coded_height: int | None = None
    sar: str | None = None
    dar: str | None = None
    fps: float | None = None
    fps_avg: float | None = None
    vfr: bool = False
    interlaced: str | None = None
    pix_fmt: str | None = None
    bit_depth: int | None = None
    chroma: str | None = None
    level: str | None = None
    color_range: str | None = None
    color_space: str | None = None
    color_primaries: str | None = None
    color_transfer: str | None = None
    rotation: float | None = None
    hdr: HDRInfo | None = None
    attached_pic: bool = False
    lossless: bool = False
    # audio
    sample_rate: int | None = None
    channels: int | None = None
    channel_layout: str | None = None
    sample_fmt: str | None = None
    object_audio: str | None = None        # Atmos / DTS:X hints
    # subtitle
    bitmap: bool = False
    hearing_impaired: bool = False

    @property
    def label(self) -> str:
        bits = [f"#{self.index}", self.codec.upper()]
        if self.kind == "video" and self.width:
            bits.append(f"{self.width}×{self.height}")
            if self.fps:
                bits.append(f"{self.fps:.3g}fps")
            if self.hdr and self.hdr.format != "SDR":
                bits.append(self.hdr.format)
        elif self.kind == "audio":
            if self.channel_layout or self.channels:
                bits.append(self.channel_layout or f"{self.channels}ch")
            if self.sample_rate:
                bits.append(f"{self.sample_rate / 1000:g}kHz")
        if self.language and self.language != "und":
            bits.append(self.language)
        if self.title:
            bits.append(f"“{self.title}”")
        return " · ".join(bits)


@dataclass
class Chapter:
    start: float
    end: float
    title: str


@dataclass
class MediaInfo:
    path: str
    container: str
    container_long: str
    duration: float | None
    size: int | None
    bitrate: int | None
    start_time: float | None
    tags: dict
    streams: list[StreamInfo]
    chapters: list[Chapter]
    programs: list[dict]
    raw: dict

    def of_kind(self, kind: str) -> list[StreamInfo]:
        return [s for s in self.streams if s.kind == kind]

    @property
    def video(self) -> list[StreamInfo]:
        return [s for s in self.of_kind("video") if not s.attached_pic]

    @property
    def audio(self) -> list[StreamInfo]:
        return self.of_kind("audio")

    @property
    def subtitles(self) -> list[StreamInfo]:
        return self.of_kind("subtitle")

    def to_json(self) -> str:
        return json.dumps(asdict(self), indent=2, default=str)


def _run_ffprobe(args: list[str], timeout: float) -> dict:
    try:
        p = subprocess.run([FFPROBE, "-v", "error", "-of", "json", *args],
                           capture_output=True, timeout=timeout, check=False)
    except FileNotFoundError as e:
        raise ProbeError("ffprobe not found – install FFmpeg") from e
    except subprocess.TimeoutExpired as e:
        raise ProbeError("ffprobe timed out") from e
    if p.returncode != 0:
        raise ProbeError(p.stderr.decode(errors="replace").strip() or "ffprobe failed")
    return json.loads(p.stdout or b"{}")


def _hdr_from(stream: dict, frame: dict | None) -> HDRInfo:
    info = HDRInfo()
    side = list(stream.get("side_data_list") or [])
    if frame:
        side += frame.get("side_data_list") or []
    for sd in side:
        t = sd.get("side_data_type", "")
        if "DOVI" in t or "Dolby Vision" in t:
            info.dolby_vision_profile = _i(sd.get("dv_profile"))
            info.dolby_vision_level = _i(sd.get("dv_level"))
            info.dolby_vision_compat = _i(sd.get("dv_bl_signal_compatibility_id"))
            if sd.get("el_present_flag"):
                info.layers.append("EL")
            if sd.get("rpu_present_flag"):
                info.layers.append("RPU")
        elif "Mastering display" in t:
            info.mastering_max_lum = _f(sd.get("max_luminance"))
            info.mastering_min_lum = _f(sd.get("min_luminance"))
            info.mastering_primaries = {k: _f(sd.get(k)) for k in (
                "red_x", "red_y", "green_x", "green_y", "blue_x", "blue_y",
                "white_point_x", "white_point_y") if sd.get(k) is not None}
        elif "Content light level" in t:
            info.max_cll = _i(sd.get("max_content"))
            info.max_fall = _i(sd.get("max_average"))
        elif "2094-40" in t or "HDR10+" in t:
            info.layers.append("HDR10+")

    trc = stream.get("color_transfer")
    dv = info.dolby_vision_profile is not None
    if dv:
        base = {1: "HDR10", 2: "SDR", 4: "HLG", 6: "HDR10"}.get(info.dolby_vision_compat or -1)
        info.format = f"Dolby Vision P{info.dolby_vision_profile}" + (f" ({base})" if base else "")
    elif "HDR10+" in info.layers:
        info.format = "HDR10+"
    elif trc == "smpte2084":
        info.format = "HDR10" if (info.mastering_max_lum or info.max_cll) else "PQ"
    elif trc == "arib-std-b67":
        info.format = "HLG"
    return info


def _rotation(stream: dict) -> float | None:
    for sd in stream.get("side_data_list") or []:
        if "rotation" in sd:
            return _f(sd["rotation"])
    r = (stream.get("tags") or {}).get("rotate")
    return _f(r)


def _object_audio(s: dict) -> str | None:
    prof = (s.get("profile") or "").lower()
    codec = s.get("codec_name", "")
    if "atmos" in prof or (codec == "eac3" and "joc" in prof):
        return "Dolby Atmos"
    if codec == "truehd" and "atmos" in prof:
        return "Dolby Atmos"
    if "dts:x" in prof or "dts-x" in prof:
        return "DTS:X"
    return None


_MPEG2_LEVELS = {4: "High", 6: "High 1440", 8: "Main", 10: "Low"}


def _level(codec: str, lvl: Any) -> str | None:
    if not isinstance(lvl, int) or lvl < 0:
        return None
    if codec == "hevc":
        return f"{lvl / 30:.1f}".removesuffix(".0") if lvl else None
    if codec == "h264":
        return f"{lvl / 10:g}" if lvl else None
    if codec == "av1":  # seq_level_idx -> X.Y
        return f"{2 + (lvl >> 2)}.{lvl & 3}"
    if codec == "mpeg2video":
        return _MPEG2_LEVELS.get(lvl, str(lvl))
    return str(lvl) if lvl else None


def _timing(pts: list[float]) -> tuple[float | None, bool]:
    """Measured fps (from the median frame interval) and a VFR verdict."""
    pts = sorted(p for p in pts if p is not None)
    deltas = [b - a for a, b in zip(pts, pts[1:]) if b - a > 1e-6]
    if len(deltas) < 8:
        return None, False
    deltas.sort()
    med = deltas[len(deltas) // 2]
    lo, hi = deltas[len(deltas) // 20], deltas[-1 - len(deltas) // 20]  # trim 5% outliers
    return 1 / med, (hi - lo) / med > 0.15


def _stream(s: dict, frame: dict | None, pts: list[float] | None = None) -> StreamInfo:
    tags = {k.lower(): v for k, v in (s.get("tags") or {}).items()}
    disp = s.get("disposition") or {}
    kind = s.get("codec_type", "data")
    codec = s.get("codec_name") or tags.get("mimetype") or "unknown"
    br = _i(s.get("bit_rate")) or _i(tags.get("bps")) or _i(tags.get("bps-eng"))
    frames = _i(s.get("nb_frames")) or _i(tags.get("number_of_frames")) or _i(tags.get("number_of_frames-eng"))
    dur = _f(s.get("duration"))
    if dur is None and tags.get("duration"):
        m = re.match(r"(\d+):(\d+):([\d.]+)", tags["duration"])
        if m:
            dur = int(m[1]) * 3600 + int(m[2]) * 60 + float(m[3])
    level = _level(codec, s.get("level"))
    st = StreamInfo(
        index=s.get("index", 0), kind=kind, codec=codec,
        codec_long=s.get("codec_long_name", ""), profile=s.get("profile"),
        language=tags.get("language"), title=tags.get("title"),
        default=bool(disp.get("default")), forced=bool(disp.get("forced")),
        bitrate=br, duration=dur, frames=frames, tags=tags, disposition=disp, raw=s,
    )
    if kind == "video":
        pf = s.get("pix_fmt")
        r_fps, a_fps = _f(s.get("r_frame_rate")), _f(s.get("avg_frame_rate"))
        st.width, st.height = s.get("width"), s.get("height")
        st.coded_width, st.coded_height = s.get("coded_width"), s.get("coded_height")
        st.sar, st.dar = s.get("sample_aspect_ratio"), s.get("display_aspect_ratio")
        st.fps_avg = a_fps
        st.fps = a_fps or r_fps
        if r_fps and a_fps and abs(r_fps - a_fps) / max(r_fps, a_fps) > 0.01 and r_fps < 1000:
            st.vfr = True
        measured, vfr = _timing(pts or [])
        if vfr:
            st.vfr = True
        if measured and (not st.fps or st.fps > 1000 or (st.vfr and not a_fps)):
            st.fps = measured
        st.interlaced = s.get("field_order") if s.get("field_order") not in (None, "progressive", "unknown") else None
        st.pix_fmt, st.bit_depth, st.chroma = pf, (_i(s.get("bits_per_raw_sample")) or pix_fmt_depth(pf)), chroma_subsampling(pf)
        st.level = level
        st.color_range, st.color_space = s.get("color_range"), s.get("color_space")
        st.color_primaries, st.color_transfer = s.get("color_primaries"), s.get("color_transfer")
        st.rotation = _rotation(s)
        st.hdr = _hdr_from(s, frame)
        st.attached_pic = bool(disp.get("attached_pic")) or (codec in ("mjpeg", "png") and (st.frames or 0) == 1 and not st.duration)
        st.lossless = codec in _LOSSLESS_VIDEO or (codec in ("h264", "hevc") and "lossless" in (st.profile or "").lower())
    elif kind == "audio":
        st.sample_rate = _i(s.get("sample_rate"))
        st.channels = s.get("channels")
        st.channel_layout = s.get("channel_layout")
        st.sample_fmt = s.get("sample_fmt")
        st.bit_depth = _i(s.get("bits_per_raw_sample")) or _i(s.get("bits_per_sample")) or None
        st.lossless = codec in _LOSSLESS_AUDIO or (codec == "dts" and "MA" in (st.profile or ""))
        st.object_audio = _object_audio(s)
    elif kind == "subtitle":
        st.bitmap = codec in _BITMAP_SUBS
        st.hearing_impaired = bool(disp.get("hearing_impaired"))
    return st


def probe(path: str, deep: bool = True, timeout: float = 30.0, headers: str | None = None) -> MediaInfo:
    """Trace ``path`` to its raw metadata.

    ``deep`` additionally decodes the first frame of the first video stream to
    pick up frame-level side data (HDR10+ dynamic metadata, DV RPU, mastering
    display info that some muxers only carry per-frame).
    """
    pre = ["-headers", headers] if headers else []
    data = _run_ffprobe([*pre, "-show_format", "-show_streams", "-show_chapters",
                         "-show_programs", "-show_error", path], timeout)
    if not data.get("streams"):
        raise ProbeError(data.get("error", {}).get("string") or "no playable streams found")

    frame, pts = None, None
    first_video = next((s for s in data["streams"] if s.get("codec_type") == "video"
                        and not (s.get("disposition") or {}).get("attached_pic")), None)
    if deep and first_video is not None:
        sel = [*pre, "-select_streams", str(first_video["index"])]
        t = min(timeout, 10.0)

        def first_frame():
            fr = _run_ffprobe([*sel, "-read_intervals", "%+#1", "-show_frames", "-show_entries",
                               "frame=side_data_list,pict_type,key_frame,color_transfer,"
                               "color_primaries,color_space", path], t).get("frames") or []
            return fr[0] if fr else None

        def packet_times():  # demux only (no decode) – cheap even for 8K
            pk = _run_ffprobe([*sel, "-read_intervals", "%+#300", "-show_entries",
                               "packet=pts_time", path], t).get("packets") or []
            return [_f(p.get("pts_time")) for p in pk]

        with ThreadPoolExecutor(2) as ex:
            ff, pt = ex.submit(first_frame), ex.submit(packet_times)
            try:
                frame = ff.result()
                data["first_frame"] = frame
            except ProbeError:
                pass
            try:
                pts = pt.result()
            except ProbeError:
                pass

    fmt = data.get("format") or {}
    streams = [_stream(s, frame, pts) if s is first_video else _stream(s, None)
               for s in data["streams"]]
    chapters = [Chapter(_f(c.get("start_time")) or 0.0, _f(c.get("end_time")) or 0.0,
                        (c.get("tags") or {}).get("title", f"Chapter {i + 1}"))
                for i, c in enumerate(data.get("chapters") or [])]
    return MediaInfo(
        path=path,
        container=fmt.get("format_name", "?"),
        container_long=fmt.get("format_long_name", ""),
        duration=_f(fmt.get("duration")),
        size=_i(fmt.get("size")),
        bitrate=_i(fmt.get("bit_rate")),
        start_time=_f(fmt.get("start_time")),
        tags={k.lower(): v for k, v in (fmt.get("tags") or {}).items()},
        streams=streams,
        chapters=chapters,
        programs=data.get("programs") or [],
        raw=data,
    )
