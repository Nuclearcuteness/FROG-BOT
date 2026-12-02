"""Embedded discovery is byte-exact and has no false positives (desktop)."""
from __future__ import annotations

import os
import sys

import pytest

HERE = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, os.path.join(HERE, ".."))
sys.path.insert(0, HERE)
from lumen.embedded import scan  # noqa: E402

S = os.path.join(HERE, "samples")


@pytest.fixture(scope="module", autouse=True)
def fixtures():
    from make_embedded import build as be
    from make_samples import build as bs
    bs(S)
    return be(os.path.join(S, "embedded"))


def _bytes(e):
    with open(e.path, "rb") as f:
        f.seek(e.offset)
        return f.read(e.length if e.length is not None else -1)


def test_blob_slices_are_byte_identical():
    originals = []
    for n in ("h264_aac.mp4", "av1_svt.mkv", "mpeg4_mp3.avi", "flv1.flv", "mpeg2_ac3.ts", "theora.ogv",
              "wmv2.wmv", "mpeg2.mpg", "prores_hq.mov"):
        with open(os.path.join(S, n), "rb") as f:
            originals.append(f.read())
    found = scan(os.path.join(S, "embedded", "blob.bin"), validate=False)   # structure alone must be right
    assert sorted(e.container for e in found) == ["asf", "avi", "flv", "matroska", "mp4", "mp4", "mpegps", "mpegts", "ogg"]
    for e in found:
        assert _bytes(e) in originals, f"{e.label} is not byte-identical to its original"


@pytest.mark.parametrize("name", sorted(f for f in os.listdir(S) if os.path.isfile(os.path.join(S, f))
                                        and not f.startswith("_")) if os.path.isdir(S) else [])
def test_no_false_positives_without_probe_validation(name):
    assert scan(os.path.join(S, name), validate=False) == []
