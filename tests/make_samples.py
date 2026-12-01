"""Generate a zoo of short test clips in many containers / codecs with FFmpeg.

    python tests/make_samples.py [outdir]

Clips are tiny (2 s) so the whole set builds in well under a minute.
"""
from __future__ import annotations

import os
import shutil
import subprocess
import sys
from concurrent.futures import ThreadPoolExecutor

FF = shutil.which("ffmpeg") or "ffmpeg"
DUR = "2"

def V(size="640x360", rate=30):
    return ["-f", "lavfi", "-i", f"testsrc2=size={size}:rate={rate}:duration={DUR}"]

A = ["-f", "lavfi", "-i", f"sine=frequency=440:sample_rate=48000:duration={DUR}"]
A51 = ["-f", "lavfi", "-i",
       f"sine=f=220:sample_rate=48000:duration={DUR},aformat=channel_layouts=5.1"]

HDR10 = ("hdr-opt=1:repeat-headers=1:colorprim=bt2020:transfer=smpte2084:colormatrix=bt2020nc:"
         "master-display=G(13250,34500)B(7500,3000)R(34000,16000)WP(15635,16450)L(10000000,1):"
         "max-cll=1000,400:log-level=error")

SAMPLES: dict[str, list[str]] = {
    "h264_aac.mp4": V() + A + ["-c:v", "libx264", "-preset", "ultrafast", "-c:a", "aac"],
    "h264_1080p60.mp4": V("1920x1080", 60) + A + ["-c:v", "libx264", "-preset", "ultrafast",
                                                  "-c:a", "aac", "-b:a", "192k"],
    "hevc_hdr10_4k.mkv": V("3840x2160", 24) + A51 + [
        "-c:v", "libx265", "-preset", "ultrafast", "-pix_fmt", "yuv420p10le",
        "-x265-params", HDR10, "-color_primaries", "bt2020", "-color_trc", "smpte2084",
        "-colorspace", "bt2020nc", "-c:a", "eac3", "-b:a", "640k"],
    "hlg_hevc.mov": V("1280x720", 50) + A + [
        "-c:v", "libx265", "-preset", "ultrafast", "-pix_fmt", "yuv420p10le",
        "-x265-params", "colorprim=bt2020:transfer=arib-std-b67:colormatrix=bt2020nc:log-level=error",
        "-color_primaries", "bt2020", "-color_trc", "arib-std-b67", "-colorspace", "bt2020nc",
        "-tag:v", "hvc1", "-c:a", "aac"],
    "vp9_opus.webm": V() + A + ["-c:v", "libvpx-vp9", "-deadline", "realtime", "-cpu-used", "8",
                                "-b:v", "1M", "-c:a", "libopus"],
    "vp8_vorbis.webm": V() + A + ["-c:v", "libvpx", "-deadline", "realtime", "-cpu-used", "16",
                                  "-b:v", "1M", "-c:a", "libvorbis"],
    "av1_svt.mkv": V() + A + ["-c:v", "libsvtav1", "-preset", "12", "-c:a", "libopus"],
    "av1_aom.mp4": V("320x180") + A + ["-c:v", "libaom-av1", "-cpu-used", "8", "-row-mt", "1",
                                       "-crf", "40", "-c:a", "aac"],
    "mpeg2_ac3.ts": V("720x576", 25) + A51 + ["-c:v", "mpeg2video", "-b:v", "4M",
                                              "-flags", "+ilme+ildct", "-top", "1",
                                              "-c:a", "ac3"],
    "mpeg2.mpg": V("720x480", 30) + A + ["-c:v", "mpeg2video", "-c:a", "mp2"],
    "mpeg4_mp3.avi": V() + A + ["-c:v", "mpeg4", "-q:v", "4", "-c:a", "libmp3lame"],
    "mjpeg_pcm.avi": V() + A + ["-c:v", "mjpeg", "-q:v", "3", "-c:a", "pcm_s16le"],
    "prores_hq.mov": V("1920x1080", 24) + A + ["-c:v", "prores_ks", "-profile:v", "3",
                                               "-c:a", "pcm_s24le"],
    "dnxhd.mxf": V("1920x1080", 25) + A + ["-c:v", "dnxhd", "-b:v", "120M",
                                           "-pix_fmt", "yuv422p", "-c:a", "pcm_s16le"],
    "ffv1_flac.mkv": V() + A + ["-c:v", "ffv1", "-level", "3", "-c:a", "flac"],
    "huffyuv.avi": V("320x240") + A + ["-c:v", "huffyuv", "-c:a", "pcm_s16le"],
    "theora.ogv": V() + A + ["-c:v", "libtheora", "-q:v", "6", "-c:a", "libvorbis"],
    "flv1.flv": V("320x240", 25) + A + ["-c:v", "flv", "-ar", "44100", "-c:a", "libmp3lame"],
    "wmv2.wmv": V() + A + ["-c:v", "wmv2", "-c:a", "wmav2"],
    "h263.3gp": V("352x288", 15) + ["-f", "lavfi", "-i", f"sine=sample_rate=8000:duration={DUR}"]
               + ["-c:v", "h263", "-c:a", "aac", "-ar", "8000", "-ac", "1"],
    "anim.gif": V("320x180", 15) + ["-an"],
    "h264_vfr.mkv": ["-f", "lavfi", "-i", f"testsrc2=size=640x360:rate=60:duration={DUR},"
                     "select='not(mod(n\\,3))+lt(n\\,30)',setpts=N/FRAME_RATE/TB*1.3"]
                    + ["-c:v", "libx264", "-preset", "ultrafast", "-fps_mode", "vfr"],
}


def make_multitrack(out: str) -> list[str]:
    """MKV with 2 video, 4 audio, 3 subtitle tracks, chapters and tags."""
    srt = os.path.join(out, "_sub.srt")
    with open(srt, "w") as f:
        f.write("1\n00:00:00,000 --> 00:00:01,500\nHello from Lumen\n")
    chap = os.path.join(out, "_chapters.txt")
    with open(chap, "w") as f:
        f.write(";FFMETADATA1\ntitle=Multitrack Test\nartist=Lumen\n"
                "[CHAPTER]\nTIMEBASE=1/1000\nSTART=0\nEND=1000\ntitle=Intro\n"
                "[CHAPTER]\nTIMEBASE=1/1000\nSTART=1000\nEND=2000\ntitle=Finale\n")
    return [
        *V("1280x720", 30), *V("1920x1080", 60), *A, *A51, *A, *A51,
        "-i", srt, "-i", srt, "-i", srt, "-i", chap,
        "-map", "0:v", "-map", "1:v", "-map", "2:a", "-map", "3:a", "-map", "4:a", "-map", "5:a",
        "-map", "6:s", "-map", "7:s", "-map", "8:s", "-map_metadata", "9", "-map_chapters", "9",
        "-c:v", "libx264", "-preset", "ultrafast",
        "-c:a:0", "aac", "-b:a:0", "128k", "-c:a:1", "ac3", "-b:a:1", "448k",
        "-c:a:2", "libopus", "-c:a:3", "flac",
        "-c:s:0", "srt", "-c:s:1", "ass", "-c:s:2", "srt",
        "-metadata:s:a:0", "language=eng", "-metadata:s:a:0", "title=Stereo",
        "-metadata:s:a:1", "language=eng", "-metadata:s:a:1", "title=Surround",
        "-metadata:s:a:2", "language=eng", "-metadata:s:a:2", "title=Director Commentary",
        "-disposition:a:2", "comment",
        "-metadata:s:a:3", "language=jpn", "-metadata:s:a:3", "title=Japanese Lossless",
        "-metadata:s:s:0", "language=eng", "-metadata:s:s:1", "language=eng",
        "-disposition:s:1", "forced", "-metadata:s:s:1", "title=Forced",
        "-metadata:s:s:2", "language=spa",
        "-disposition:a:0", "default",
    ]


def build(outdir: str) -> list[str]:
    os.makedirs(outdir, exist_ok=True)
    jobs = dict(SAMPLES)
    jobs["multitrack.mkv"] = make_multitrack(outdir)

    def run(item):
        name, args = item
        dst = os.path.join(outdir, name)
        if os.path.exists(dst) and os.path.getsize(dst) > 0:
            return name, True, ""
        p = subprocess.run([FF, "-y", "-hide_banner", "-loglevel", "error", *args, "-t", DUR, dst],
                           capture_output=True, text=True)
        return name, p.returncode == 0, p.stderr.strip()[-400:]

    built = []
    with ThreadPoolExecutor(max_workers=os.cpu_count() or 4) as ex:
        for name, ok, err in ex.map(run, jobs.items()):
            print(("ok   " if ok else "FAIL ") + name + ("" if ok else f"\n     {err}"))
            if ok:
                built.append(os.path.join(outdir, name))
    return built


if __name__ == "__main__":
    build(sys.argv[1] if len(sys.argv) > 1 else os.path.join(os.path.dirname(__file__), "samples"))
