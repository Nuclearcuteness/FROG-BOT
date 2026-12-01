"""Fixtures with videos hidden inside other files (for embedded discovery).

    python tests/make_embedded.py [outdir]
"""
from __future__ import annotations

import io
import os
import subprocess
import sys
import zipfile
import zlib

HERE = os.path.dirname(os.path.abspath(__file__))
SAMPLES = os.path.join(HERE, "samples")


def _read(name):
    with open(os.path.join(SAMPLES, name), "rb") as f:
        return f.read()


def _pdf(objects: list[tuple[bytes, bytes]]) -> bytes:
    """Minimal valid PDF whose objects are (dict, stream) pairs."""
    out = io.BytesIO()
    out.write(b"%PDF-1.7\n%\xe2\xe3\xcf\xd3\n")
    offs = []
    body = [(b"<< /Type /Catalog /Pages 2 0 R >>", None), (b"<< /Type /Pages /Kids [] /Count 0 >>", None)]
    body += objects
    for i, (d, stream) in enumerate(body, 1):
        offs.append(out.tell())
        if stream is None:
            out.write(b"%d 0 obj\n%s\nendobj\n" % (i, d))
        else:
            out.write(b"%d 0 obj\n<< %s /Length %d >>\nstream\n" % (i, d, len(stream)))
            out.write(stream + b"\nendstream\nendobj\n")
    x = out.tell()
    out.write(b"xref\n0 %d\n0000000000 65535 f \n" % (len(body) + 1))
    for o in offs:
        out.write(b"%010d 00000 n \n" % o)
    out.write(b"trailer\n<< /Size %d /Root 1 0 R >>\nstartxref\n%d\n%%%%EOF\n" % (len(body) + 1, x))
    return out.getvalue()


def build(out: str) -> dict[str, list[str]]:
    """Returns {fixture file: [expected containers]}."""
    os.makedirs(out, exist_ok=True)
    rnd = lambda n: os.urandom(n)  # noqa: E731
    mp4, mkv, webm = _read("h264_aac.mp4"), _read("av1_svt.mkv"), _read("vp9_opus.webm")
    expect: dict[str, list[str]] = {}

    p = os.path.join(out, "slides.pptx")      # stored member: playable in place
    with zipfile.ZipFile(p, "w") as z:
        z.writestr("[Content_Types].xml", "<Types/>")
        z.writestr("ppt/slides/slide1.xml", "<sld/>" * 400)
        z.writestr(zipfile.ZipInfo("ppt/media/media1.mp4"), mp4, compress_type=zipfile.ZIP_STORED)
    expect[p] = ["mp4"]

    p = os.path.join(out, "report.docx")      # deflated member: extracted to cache
    with zipfile.ZipFile(p, "w", zipfile.ZIP_DEFLATED) as z:
        z.writestr("word/document.xml", "<doc/>" * 400)
        z.writestr("word/media/clip.mkv", mkv)
    expect[p] = ["matroska"]

    p = os.path.join(out, "bundle.zip")       # zip inside a zip
    inner = io.BytesIO()
    with zipfile.ZipFile(inner, "w", zipfile.ZIP_DEFLATED) as z:
        z.writestr("deep/video.webm", webm)
    with zipfile.ZipFile(p, "w") as z:
        z.writestr("inner.zip", inner.getvalue())
    expect[p] = ["matroska"]

    p = os.path.join(out, "brochure.pdf")
    with open(p, "wb") as f:
        f.write(_pdf([
            (b"/Type /EmbeddedFile /Subtype /video#2Fwebm /Filter /FlateDecode", zlib.compress(webm)),
            (b"/Type /XObject", mp4),                              # raw, uncompressed stream
        ]))
    expect[p] = ["matroska", "mp4"]

    p = os.path.join(out, "with_attachment.mkv")
    subprocess.run(["ffmpeg", "-y", "-v", "error", "-i", os.path.join(SAMPLES, "h264_aac.mp4"),
                    "-attach", os.path.join(SAMPLES, "vp8_vorbis.webm"),
                    "-metadata:s:t", "mimetype=video/webm", "-c", "copy", p], check=True)
    expect[p] = ["matroska"]                    # the attached webm (the outer mkv is the file itself)

    p = os.path.join(out, "blob.bin")           # everything buried in noise
    parts, kinds = [], []
    for name, kind in (("h264_aac.mp4", "mp4"), ("av1_svt.mkv", "matroska"), ("mpeg4_mp3.avi", "avi"),
                       ("flv1.flv", "flv"), ("mpeg2_ac3.ts", "mpegts"), ("theora.ogv", "ogg"),
                       ("wmv2.wmv", "asf"), ("mpeg2.mpg", "mpegps"), ("prores_hq.mov", "mp4")):
        parts += [rnd(3001 + len(parts) * 17), _read(name)]
        kinds.append(kind)
    with open(p, "wb") as f:
        f.write(b"".join(parts) + rnd(5000))
    expect[p] = kinds
    return expect


if __name__ == "__main__":
    for k, v in build(sys.argv[1] if len(sys.argv) > 1 else os.path.join(SAMPLES, "embedded")).items():
        print(k, v)
