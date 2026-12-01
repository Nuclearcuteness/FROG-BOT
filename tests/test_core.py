"""Headless tests for the tracer, ranking and governor (pytest)."""
from __future__ import annotations

import os
import sys

import pytest

sys.path.insert(0, os.path.join(os.path.dirname(__file__), ".."))
sys.path.insert(0, os.path.dirname(__file__))
from lumen.governor import TIER_NAMES, Governor  # noqa: E402
from lumen.probe import ProbeError, chroma_subsampling, pix_fmt_depth, probe  # noqa: E402
from lumen.quality import select  # noqa: E402

SAMPLES = os.path.join(os.path.dirname(__file__), "samples")


@pytest.fixture(scope="session", autouse=True)
def samples():
    from make_samples import build
    build(SAMPLES)


def P(name):
    return probe(os.path.join(SAMPLES, name))


@pytest.mark.parametrize("fmt,depth,chroma", [
    ("yuv420p", 8, "4:2:0"), ("yuv420p10le", 10, "4:2:0"), ("yuv422p10le", 10, "4:2:2"),
    ("yuv444p12le", 12, "4:4:4"), ("p010le", 10, "4:2:0"), ("nv12", 8, "4:2:0"),
    ("rgb48le", 16, "4:4:4"), ("gbrp", 8, "4:4:4"), ("gray16le", 16, "mono"), ("yuvj420p", 8, "4:2:0"),
])
def test_pix_fmt(fmt, depth, chroma):
    assert pix_fmt_depth(fmt) == depth
    assert chroma_subsampling(fmt) == chroma


def test_hdr10_4k():
    i = P("hevc_hdr10_4k.mkv")
    v = i.video[0]
    assert (v.width, v.height, v.bit_depth, v.codec) == (3840, 2160, 10, "hevc")
    assert v.hdr.format == "HDR10"
    assert (v.hdr.max_cll, v.hdr.max_fall, v.hdr.mastering_max_lum) == (1000, 400, 1000.0)
    assert v.color_primaries == "bt2020" and v.color_transfer == "smpte2084"
    s = select(i)
    assert {"4K", "HDR10", "10-bit"} <= set(s.badges)
    assert s.best_audio.channels == 6


def test_hlg():
    v = P("hlg_hevc.mov").video[0]
    assert v.hdr.format == "HLG" and v.fps == 50


def test_vfr_detected_from_packet_timing():
    assert P("h264_vfr.mkv").video[0].vfr
    assert not P("h264_1080p60.mp4").video[0].vfr


def test_interlaced_and_levels():
    v = P("mpeg2_ac3.ts").video[0]
    assert v.interlaced and v.level == "Main"
    assert P("av1_svt.mkv").video[0].level == "2.1"
    assert P("h264_1080p60.mp4").video[0].level == "4.2"


def test_lossless_flags():
    i = P("ffv1_flac.mkv")
    assert i.video[0].lossless and i.audio[0].lossless


def test_multitrack_selection():
    i = P("multitrack.mkv")
    assert len(i.video) == 2 and len(i.audio) == 4 and len(i.subtitles) == 3
    assert [c.title for c in i.chapters] == ["Intro", "Finale"]
    s = select(i, prefer_lang="eng")
    assert (s.best_video.width, s.best_video.fps) == (1920, 60)       # 1080p60 beats 720p30
    assert s.best_audio.title == "Surround"                         # 5.1 English beats stereo
    assert s.audio[-1].stream.title in ("Director Commentary", "Japanese Lossless")
    assert next(r for r in s.audio if r.stream.title == "Director Commentary").score < s.audio[0].score
    assert s.best_subtitle.forced                                   # forced subs auto-enabled
    s_ja = select(i, prefer_lang="jpn")
    assert s_ja.best_audio.title == "Japanese Lossless"
    assert s_ja.best_subtitle is None or s_ja.best_subtitle.language != "spa"


@pytest.mark.parametrize("name", sorted(f for f in os.listdir(SAMPLES) if not f.startswith("_")
                                        and os.path.isfile(os.path.join(SAMPLES, f)))
                         if os.path.isdir(SAMPLES) else [])
def test_every_sample_traces(name):
    i = P(name)
    assert i.video, name
    s = select(i)
    assert s.best_video is not None and s.badges


def test_bad_file(tmp_path):
    f = tmp_path / "junk.mkv"
    f.write_bytes(os.urandom(4096))
    with pytest.raises(ProbeError):
        probe(str(f))


def test_governor_steps_down_on_drops_and_recovers():
    g = Governor(start_tier=0)
    t = 1000.0
    assert g.step(0, 5.0, 16.7, True, t) is None
    t += 3
    assert g.step(5, 5.0, 16.7, True, t) == 1            # drops -> step down
    assert "dropped" in g.s.reason
    t += 3
    assert g.step(5, 15.5, 16.7, True, t) == 2           # GPU at 93 % of budget -> down again
    for _ in range(20):                                  # calm, but tier 1 burned for 60 s
        t += 1
        r = g.step(5, 3.0, 16.7, True, t)
        assert r is None
    t += 60
    assert g.step(5, 3.0, 16.7, True, t) == 1            # burn expired + headroom -> up


def test_governor_manual_lock():
    g = Governor()
    g.set_manual(3)
    assert g.name == TIER_NAMES[3]
    assert g.step(100, 30.0, 16.7, True, 1e6) is None
