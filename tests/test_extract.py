"""Raw extraction is lossless: decoded output of every extracted stream must
match the original stream bit-for-bit.

Raw elementary streams legitimately contain *more* than the container shows:
MP4/MKV edit lists and Opus pre-skip hide encoder-priming samples that the
raw ADTS/Ogg stream keeps, while raw MP3 gains a LAME gapless tag that trims
them.  So for audio one side's samples must appear, unchanged and contiguous,
inside the other's.  Raw elementary streams carry no container timestamps,
so frames are compared one-for-one in decode order.
"""
from __future__ import annotations

import glob
import os
import subprocess
import sys
import time

import pytest

HERE = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, os.path.join(HERE, ".."))
sys.path.insert(0, HERE)
from lumen.extract import extract  # noqa: E402
from lumen.probe import probe  # noqa: E402

SAMPLES = os.path.join(HERE, "samples")


@pytest.fixture(scope="session", autouse=True)
def samples():
    from make_samples import build
    build(SAMPLES)


def decoded(path: str, sel: str, kind: str) -> bytes:
    fmt = ["-f", "rawvideo", "-pix_fmt", "rgb48le"] if kind == "video" else ["-f", "f32le", "-ac", "2"]
    # passthrough: one output per decoded frame (raw ES carry no container timing)
    p = subprocess.run(["ffmpeg", "-v", "error", "-i", path, "-map", sel, "-fps_mode", "passthrough", *fmt, "-"],
                       capture_output=True, check=True)
    return p.stdout


def wait(job, secs=120):
    end = time.monotonic() + secs
    while not job.done and time.monotonic() < end:
        time.sleep(0.02)
    assert job.done, "extraction timed out"


MEDIA = sorted(os.path.basename(f) for f in glob.glob(os.path.join(SAMPLES, "*.*"))
               if not os.path.basename(f).startswith("_") and os.path.isfile(f))


@pytest.mark.parametrize("name", MEDIA)
def test_raw_streams_are_lossless(name, tmp_path):
    src = os.path.join(SAMPLES, name)
    info = probe(src)
    job = extract(info, "streams", str(tmp_path))
    wait(job)
    assert job.ok, job.error
    by_index = {_index_of(o): o for o in job.outputs}
    for s in info.streams:
        if s.kind in ("video", "audio") and not s.attached_pic:
            assert s.index in by_index, f"stream {s.index} ({s.codec}) not extracted"
            a = decoded(src, f"0:{s.index}", s.kind)
            b = decoded(by_index[s.index], "0:0", s.kind)
            assert a, "empty decode"
            if s.kind == "video":
                assert a == b, f"{s.codec} video differs"
            else:
                # gapless metadata (edit lists / pre-skip / LAME tags) may trim
                # priming samples on either side; the samples themselves must match
                assert a == b or a in b or b in a, f"{s.codec} audio samples differ"
        elif s.kind == "subtitle":
            assert os.path.getsize(by_index[s.index]) > 0


def _index_of(path: str) -> int:
    # names look like  <base>.<NN>.<kind>.<codec>[.<lang>].<ext>
    for part in os.path.basename(path).split("."):
        if len(part) == 2 and part.isdigit():
            return int(part)
    raise AssertionError(f"no index in {path}")


def test_remux_keeps_everything(tmp_path):
    src = os.path.join(SAMPLES, "multitrack.mkv")
    info = probe(src)
    job = extract(info, "remux", str(tmp_path))
    wait(job)
    assert job.ok, job.error
    out = probe(job.outputs[0])
    assert [s.codec for s in out.streams] == [s.codec for s in info.streams]
    assert [c.title for c in out.chapters] == ["Intro", "Finale"]


def test_raw_frames(tmp_path):
    info = probe(os.path.join(SAMPLES, "prores_hq.mov"))
    job = extract(info, "frames", str(tmp_path))
    wait(job)
    assert job.ok, job.error
    y4m = next(o for o in job.outputs if o.endswith(".y4m"))
    with open(y4m, "rb") as f:
        head = f.readline()
    assert head.startswith(b"YUV4MPEG2 W1920 H1080") and b"C422p10" in head   # 10-bit 4:2:2 kept


def test_dvd_title_vob(tmp_path):
    from make_dvd import build
    from lumen.extract import extract_dvd_title
    d = build(os.path.join(SAMPLES, "dvd"))
    job = extract_dvd_title(os.path.join(d, "menu_test.iso"), 1, str(tmp_path))
    wait(job)
    assert job.ok, job.error
    vob = probe(job.outputs[0])
    assert vob.video[0].codec == "mpeg2video" and abs((vob.duration or 0) - 6.0) < 0.6
