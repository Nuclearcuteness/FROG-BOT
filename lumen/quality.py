"""Stream ranking: pick the best-quality video / audio / subtitle tracks.

Every candidate gets a numeric score plus the human-readable reasons behind it,
so the inspector can show *why* a track won.
"""
from __future__ import annotations

import math
from dataclasses import dataclass, field

from .probe import MediaInfo, StreamInfo

# Relative compression efficiency (quality per bit) – used to normalise bitrate.
CODEC_EFFICIENCY = {
    "av1": 2.0, "vvc": 2.3, "hevc": 1.6, "vp9": 1.5, "h264": 1.0, "vp8": 0.8,
    "mpeg4": 0.65, "msmpeg4v3": 0.55, "wmv3": 0.7, "vc1": 0.8, "wmv2": 0.5, "mpeg2video": 0.5,
    "theora": 0.6, "h263": 0.45, "flv1": 0.45, "mjpeg": 0.25, "prores": 0.3, "dnxhd": 0.3,
    "ffv1": 0.2, "huffyuv": 0.1, "rawvideo": 0.05,
}
AUDIO_EFFICIENCY = {
    "opus": 2.0, "aac": 1.4, "eac3": 1.3, "vorbis": 1.4, "ac3": 1.0, "dts": 1.0,
    "mp3": 1.0, "mp2": 0.7, "wmav2": 0.8,
}
LANG_ALIASES = {"en": "eng", "english": "eng", "ja": "jpn", "es": "spa", "fr": "fra", "de": "deu"}


@dataclass
class Ranked:
    stream: StreamInfo
    score: float
    reasons: list[str] = field(default_factory=list)


@dataclass
class Selection:
    video: list[Ranked]
    audio: list[Ranked]
    subtitles: list[Ranked]
    badges: list[str]

    @property
    def best_video(self) -> StreamInfo | None:
        return self.video[0].stream if self.video else None

    @property
    def best_audio(self) -> StreamInfo | None:
        return self.audio[0].stream if self.audio else None

    @property
    def best_subtitle(self) -> StreamInfo | None:
        return self.subtitles[0].stream if self.subtitles and self.subtitles[0].score > 0 else None


def _norm_lang(lang: str | None) -> str | None:
    if not lang:
        return None
    lang = lang.lower()
    return LANG_ALIASES.get(lang, lang)


def score_video(s: StreamInfo) -> Ranked:
    r = Ranked(s, 0.0)
    px = (s.width or 0) * (s.height or 0)
    if not px:
        r.reasons.append("unknown resolution")
        return r
    # log scale so 4K vs 1080p is meaningful but not overwhelming
    res = math.log2(px / (640 * 360) + 1) * 30
    r.score += res
    r.reasons.append(f"{s.width}×{s.height} (+{res:.0f})")
    fps = min(s.fps or 24.0, 240.0)
    fpsb = math.log2(max(fps, 1) / 24 + 1) * 12
    r.score += fpsb
    r.reasons.append(f"{fps:.3g} fps (+{fpsb:.0f})")
    depth = s.bit_depth or 8
    if depth > 8:
        b = min(depth - 8, 4) * 4
        r.score += b
        r.reasons.append(f"{depth}-bit (+{b})")
    if s.chroma in ("4:2:2", "4:4:4"):
        r.score += 4 if s.chroma == "4:2:2" else 7
        r.reasons.append(f"chroma {s.chroma}")
    if s.hdr and s.hdr.format != "SDR":
        b = 22 if s.hdr.format.startswith("Dolby") else 18 if s.hdr.format in ("HDR10+",) else 15
        r.score += b
        r.reasons.append(f"{s.hdr.format} (+{b})")
    if s.bitrate:
        eff = CODEC_EFFICIENCY.get(s.codec, 0.8)
        bpp = s.bitrate * eff / (px * fps)  # efficiency-weighted bits per pixel
        b = max(min(math.log2(bpp / 0.02 + 1) * 6, 20), 0)
        r.score += b
        r.reasons.append(f"{s.bitrate / 1e6:.1f} Mb/s {s.codec} → {bpp:.3f} eff-bpp (+{b:.0f})")
    if s.lossless:
        r.score += 10
        r.reasons.append("lossless (+10)")
    if s.interlaced:
        r.score -= 6
        r.reasons.append(f"interlaced {s.interlaced} (−6)")
    if s.default:
        r.score += 0.5  # tie-break toward author intent
    return r


def score_audio(s: StreamInfo, prefer_lang: str | None = None, video_lang: str | None = None) -> Ranked:
    r = Ranked(s, 0.0)
    lang = _norm_lang(s.language)
    pl = _norm_lang(prefer_lang)
    if pl and lang == pl:
        r.score += 100
        r.reasons.append(f"preferred language {lang} (+100)")
    elif not pl and s.default:
        r.score += 50
        r.reasons.append("default track (+50)")
    if s.disposition.get("comment") or "comment" in (s.title or "").lower():
        r.score -= 60
        r.reasons.append("commentary (−60)")
    if s.disposition.get("visual_impaired") or "descriptive" in (s.title or "").lower():
        r.score -= 40
        r.reasons.append("audio description (−40)")
    ch = s.channels or 2
    b = min(ch, 16) * 3
    r.score += b
    r.reasons.append(f"{s.channel_layout or f'{ch}ch'} (+{b})")
    if s.object_audio:
        r.score += 12
        r.reasons.append(f"{s.object_audio} (+12)")
    if s.lossless:
        r.score += 15
        r.reasons.append("lossless (+15)")
    elif s.bitrate:
        eff = AUDIO_EFFICIENCY.get(s.codec, 1.0)
        per_ch = s.bitrate * eff / ch
        b = min(per_ch / 16000, 10)
        r.score += b
        r.reasons.append(f"{s.bitrate // 1000} kb/s {s.codec} (+{b:.0f})")
    if s.sample_rate and s.sample_rate > 48000:
        r.score += 2
        r.reasons.append(f"{s.sample_rate / 1000:g} kHz (+2)")
    if s.bit_depth and s.bit_depth > 16:
        r.score += 2
        r.reasons.append(f"{s.bit_depth}-bit (+2)")
    return r


def score_subtitle(s: StreamInfo, audio_lang: str | None, prefer_lang: str | None = None) -> Ranked:
    """Subtitles are only auto-enabled when they're forced, or when the audio
    is in a different language from the one the viewer prefers."""
    r = Ranked(s, 0.0)
    lang, al, pl = _norm_lang(s.language), _norm_lang(audio_lang), _norm_lang(prefer_lang)
    if s.forced and (lang == al or not lang):
        r.score += 50
        r.reasons.append("forced for audio language (+50)")
    if pl and al and al != pl and lang == pl:
        r.score += 40
        r.reasons.append("translates foreign audio (+40)")
    if r.score > 0:
        if not s.bitmap:
            r.score += 3
            r.reasons.append("text (sharp at any size) (+3)")
        if s.hearing_impaired:
            r.score -= 2
            r.reasons.append("SDH (−2)")
    else:
        r.reasons.append("not needed")
    return r


def badges_for(info: MediaInfo, v: StreamInfo | None, a: StreamInfo | None) -> list[str]:
    out: list[str] = []
    if v:
        h = min(v.width or 0, v.height or 0) if (v.rotation or 0) % 180 else (v.height or 0)
        w = max(v.width or 0, v.height or 0) if (v.rotation or 0) % 180 else (v.width or 0)
        if w >= 7680 or h >= 4320:
            out.append("8K")
        elif w >= 3800 or h >= 2100:
            out.append("4K")
        elif w >= 2500 or h >= 1400:
            out.append("1440p")
        elif w >= 1900 or h >= 1000:
            out.append("1080p")
        elif w >= 1270 or h >= 700:
            out.append("720p")
        elif h:
            out.append(f"{h}p")
        if v.fps and v.fps >= 47:
            out.append(f"{round(v.fps)}fps")
        if v.hdr and v.hdr.format != "SDR":
            out.append(v.hdr.format.split(" (")[0])
        if (v.bit_depth or 8) > 8:
            out.append(f"{v.bit_depth}-bit")
        out.append(v.codec.upper())
        if v.lossless:
            out.append("Lossless")
        if v.vfr:
            out.append("VFR")
    if a:
        if a.object_audio:
            out.append(a.object_audio)
        if a.channels and a.channels > 2:
            out.append(a.channel_layout or f"{a.channels}ch")
        if a.lossless:
            out.append(f"{a.codec.upper()} lossless")
    if info.chapters:
        out.append(f"{len(info.chapters)} chapters")
    return out


def select(info: MediaInfo, prefer_lang: str | None = None) -> Selection:
    video = sorted((score_video(s) for s in info.video), key=lambda r: -r.score)
    audio = sorted((score_audio(s, prefer_lang) for s in info.audio), key=lambda r: -r.score)
    a_lang = audio[0].stream.language if audio else None
    subs = sorted((score_subtitle(s, a_lang, prefer_lang) for s in info.subtitles), key=lambda r: -r.score)
    v = video[0].stream if video else None
    a = audio[0].stream if audio else None
    return Selection(video, audio, subs, badges_for(info, v, a))
