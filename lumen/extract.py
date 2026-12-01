"""Direct raw extraction: get the original bitstreams out of anything.

Modes
  streams   every stream as its own raw elementary stream, bit-for-bit
            (stream copy; H.264/HEVC → Annex-B, AV1 → OBU, VP8/9 → IVF,
            AAC → ADTS …).  Nothing is decoded or re-encoded.
  remux     all streams + chapters + metadata + attachments into one MKV,
            losslessly.
  frames    decoded, uncompressed picture/sound (Y4M video, WAV/W64 audio)
            for frame-exact analysis.
  attach    container attachments (fonts, cover art, embedded files).
  dvd       a DVD title as its raw MPEG-PS VOB, straight from the disc
            structure (no demux/remux at all).
"""
from __future__ import annotations

import os
import re
import shutil
import subprocess
import threading
from dataclasses import dataclass, field
from typing import Callable

from .probe import MediaInfo, StreamInfo

FF = shutil.which("ffmpeg") or "ffmpeg"

# codec -> (extension, muxer).  Bitstream filters (mp4→annexb etc.) are
# inserted automatically by these muxers.
RAW_VIDEO = {
    "h264": ("h264", "h264"), "hevc": ("hevc", "hevc"), "vvc": ("vvc", "vvc"), "av1": ("obu", "obu"),
    "vp8": ("ivf", "ivf"), "vp9": ("ivf", "ivf"), "mpeg1video": ("m1v", "mpeg2video"),
    "mpeg2video": ("m2v", "mpeg2video"), "mpeg4": ("m4v", "m4v"), "mjpeg": ("mjpeg", "mjpeg"),
    "h263": ("h263", "h263"), "vc1": ("vc1", "vc1"), "theora": ("ogv", "ogg"), "gif": ("gif", "gif"),
    "apng": ("apng", "apng"),
}
RAW_AUDIO = {
    "aac": ("aac", "adts"), "ac3": ("ac3", "ac3"), "eac3": ("eac3", "eac3"), "truehd": ("thd", "truehd"),
    "mlp": ("mlp", "mlp"), "dts": ("dts", "dts"), "mp3": ("mp3", "mp3"), "mp2": ("mp2", "mp2"),
    "flac": ("flac", "flac"), "opus": ("opus", "opus"), "vorbis": ("ogg", "ogg"), "alac": ("m4a", "ipod"),
}
RAW_SUBS = {
    "subrip": ("srt", "srt"), "ass": ("ass", "ass"), "ssa": ("ass", "ass"), "webvtt": ("vtt", "webvtt"),
    "hdmv_pgs_subtitle": ("sup", "sup"),
}


@dataclass
class Job:
    mode: str
    outputs: list[str] = field(default_factory=list)
    done: bool = False
    ok: bool = False
    error: str = ""
    progress: float = 0.0          # 0..1
    cancel: threading.Event = field(default_factory=threading.Event)


def _safe(name: str) -> str:
    return re.sub(r"[^\w.\-]+", "_", name).strip("_") or "media"


def raw_target(s: StreamInfo) -> tuple[str, str]:
    """(extension, muxer) giving the most direct raw form of a stream."""
    if s.kind == "video":
        return RAW_VIDEO.get(s.codec, ("mkv", "matroska"))
    if s.kind == "audio":
        if s.codec.startswith("pcm_"):
            return ("wav", "wav") if (s.channels or 2) <= 8 else ("w64", "w64")
        return RAW_AUDIO.get(s.codec, ("mka", "matroska"))
    if s.kind == "subtitle":
        return RAW_SUBS.get(s.codec, ("mks", "matroska"))
    return ("bin", "data")


def plan_streams(info: MediaInfo, outdir: str) -> list[tuple[StreamInfo, str, list[str]]]:
    """[(stream, output path, ffmpeg output args)] for 'streams' mode."""
    base = _safe(os.path.splitext(os.path.basename(info.path.split("?")[0]))[0])
    plan = []
    for s in info.streams:
        if s.kind not in ("video", "audio", "subtitle") or (s.kind == "video" and s.attached_pic):
            continue
        ext, mux = raw_target(s)
        lang = f".{s.language}" if s.language and s.language != "und" else ""
        out = os.path.join(outdir, f"{base}.{s.index:02d}.{s.kind}.{s.codec}{lang}.{ext}")
        args = ["-map", f"0:{s.index}", "-c", "copy", "-f", mux]
        if s.codec == "mov_text":          # tx3g has no raw form: lossless text conversion
            args = ["-map", f"0:{s.index}", "-c", "srt", "-f", "srt"]
            out = out.rsplit(".", 1)[0] + ".srt"
        plan.append((s, out, args))
    return plan


def _run_ffmpeg(args: list[str], duration: float | None, job: Job, on_progress) -> tuple[bool, str]:
    cmd = [FF, "-hide_banner", "-nostdin", "-y", "-loglevel", "error", "-progress", "pipe:1", *args]
    p = subprocess.Popen(cmd, stdout=subprocess.PIPE, stderr=subprocess.PIPE, text=True)
    err: list[str] = []
    t = threading.Thread(target=lambda: err.extend(p.stderr), daemon=True)
    t.start()
    for line in p.stdout:
        if job.cancel.is_set():
            p.kill()
            break
        if line.startswith("out_time_us=") and duration:
            try:
                job.progress = min(1.0, int(line.split("=", 1)[1]) / 1e6 / duration)
                on_progress(job)
            except ValueError:
                pass
    p.wait()
    t.join(1)
    return p.returncode == 0 and not job.cancel.is_set(), "".join(err).strip()[-800:]


def extract(info: MediaInfo, mode: str, outdir: str, on_progress: Callable[[Job], None] = lambda j: None,
            source: str | None = None) -> Job:
    """Run an extraction in a background thread; returns the live Job."""
    job = Job(mode)
    src = source or info.path
    os.makedirs(outdir, exist_ok=True)
    base = _safe(os.path.splitext(os.path.basename(src.split("?")[0]))[0])

    def work():
        try:
            if mode == "streams":
                plan = plan_streams(info, outdir)
                args = ["-i", src]
                for _s, out, a in plan:
                    args += [*a, out]
                ok, err = _run_ffmpeg(args, info.duration, job, on_progress)
                job.outputs = [o for _s, o, _a in plan if os.path.exists(o) and os.path.getsize(o) > 0]
                if not ok and job.outputs and not job.cancel.is_set():
                    # one odd stream must not sink the rest: retry the failed ones singly
                    for _s, out, a in plan:
                        if out not in job.outputs:
                            ok1, _ = _run_ffmpeg(["-i", src, *a, out], None, job, on_progress)
                            if ok1:
                                job.outputs.append(out)
                    ok = len(job.outputs) == len(plan)
            elif mode == "remux":
                out = os.path.join(outdir, f"{base}.lossless.mkv")
                ok, err = _run_ffmpeg(["-i", src, "-map", "0", "-map", "-0:d?", "-c", "copy",
                                       "-map_metadata", "0", "-map_chapters", "0", out],
                                      info.duration, job, on_progress)
                job.outputs = [out] if ok else []
            elif mode == "frames":
                args = ["-i", src]
                outs = []
                v = next((s for s in info.video), None)
                if v:
                    o = os.path.join(outdir, f"{base}.{v.width}x{v.height}.y4m")
                    args += ["-map", f"0:{v.index}", "-f", "yuv4mpegpipe", "-strict", "-1", o]
                    outs.append(o)
                for a in info.audio[:1]:
                    o = os.path.join(outdir, f"{base}.pcm.w64")
                    args += ["-map", f"0:{a.index}", "-c:a", "pcm_f32le" if (a.bit_depth or 16) > 24 else
                             "pcm_s24le" if (a.bit_depth or 16) > 16 else "pcm_s16le", "-f", "w64", o]
                    outs.append(o)
                ok, err = _run_ffmpeg(args, info.duration, job, on_progress)
                job.outputs = [o for o in outs if os.path.exists(o)]
            elif mode == "attach":
                before = set(os.listdir(outdir))
                p = subprocess.run([FF, "-hide_banner", "-nostdin", "-y", "-loglevel", "error",
                                    "-dump_attachment:t", "", "-i", src], cwd=outdir,
                                   capture_output=True, text=True)
                job.outputs = [os.path.join(outdir, f) for f in sorted(set(os.listdir(outdir)) - before)]
                ok, err = bool(job.outputs), p.stderr.strip()[-800:] or "no attachments"
            else:
                raise ValueError(f"unknown mode {mode}")
            job.ok, job.error = ok, ("" if ok else err)
        except Exception as e:  # report, never crash the UI thread
            job.ok, job.error = False, repr(e)
        finally:
            job.progress = 1.0 if job.ok else job.progress
            job.done = True
            on_progress(job)

    threading.Thread(target=work, name=f"lumen-extract-{mode}", daemon=True).start()
    return job


def extract_dvd_title(path: str, title: int, outdir: str,
                      on_progress: Callable[[Job], None] = lambda j: None) -> Job:
    """Copy a DVD title's sectors as a raw MPEG-PS .vob, straight from the VM
    (angles and cell order resolved exactly as a player would)."""
    from .dvd import BLOCK, DVDNAV_STATUS_OK, EV_BLOCK_OK, EV_STILL, EV_STOP, EV_WAIT, DVDSession
    import ctypes

    job = Job("dvd")
    os.makedirs(outdir, exist_ok=True)

    def work():
        sess = None
        try:
            sess = DVDSession(path)
            info = dict((t, (d, n)) for t, d, n in sess.titles_info())
            if title not in info:
                raise ValueError(f"no title {title}")
            lib, h = sess.lib, sess._h
            if lib.dvdnav_title_play(h, title) != DVDNAV_STATUS_OK:
                raise RuntimeError("title_play failed")
            out = os.path.join(outdir, f"{_safe(sess.disc_title)}.title{title:02d}.vob")
            buf = ctypes.create_string_buffer(BLOCK)
            ev, ln = ctypes.c_int32(), ctypes.c_int32()
            cur_t, cur_p = ctypes.c_int32(), ctypes.c_int32()
            dur = info[title][0] or 1.0
            n = 0
            with open(out, "wb") as f:
                while not job.cancel.is_set():
                    if lib.dvdnav_get_next_block(h, buf, ctypes.byref(ev), ctypes.byref(ln)) != DVDNAV_STATUS_OK:
                        break
                    e = ev.value
                    if e == EV_BLOCK_OK:
                        f.write(buf.raw[:BLOCK])
                        n += 1
                        if n % 512 == 0:
                            job.progress = min(0.99, lib.dvdnav_get_current_time(h) / 90000.0 / dur)
                            on_progress(job)
                    elif e == EV_WAIT:
                        lib.dvdnav_wait_skip(h)
                    elif e == EV_STILL:
                        lib.dvdnav_still_skip(h)
                    elif e == EV_STOP:
                        break
                    lib.dvdnav_current_title_info(h, ctypes.byref(cur_t), ctypes.byref(cur_p))
                    if cur_t.value != title:        # left the title (post command → menu)
                        break
            job.outputs = [out]
            job.ok = n > 0 and not job.cancel.is_set()
            job.error = "" if job.ok else "no data read"
        except Exception as e:
            job.ok, job.error = False, repr(e)
        finally:
            if sess:
                sess.close()
            job.progress = 1.0 if job.ok else job.progress
            job.done = True
            on_progress(job)

    threading.Thread(target=work, name="lumen-extract-dvd", daemon=True).start()
    return job


def extract_embedded(e, outdir: str) -> str:
    """Copy an embedded video's exact bytes out of its host file (no remux)."""
    os.makedirs(outdir, exist_ok=True)
    ext = {"matroska": "mkv", "mpegts": "ts", "m2ts": "m2ts", "mpegps": "mpg", "asf": "wmv",
           "ogg": "ogv"}.get(e.container, e.container)
    if e.info and e.container == "matroska" and any(s.codec in ("vp8", "vp9", "av1") for s in e.info.video):
        ext = "webm" if all(s.codec in ("vp8", "vp9", "av1", "opus", "vorbis") for s in e.info.streams
                            if s.kind in ("video", "audio")) else "mkv"
    host = _safe(os.path.splitext(os.path.basename(e.source))[0])
    out = os.path.join(outdir, f"{host}.{_safe(e.where)}.{ext}")
    length = e.length if e.length is not None else os.path.getsize(e.path) - e.offset
    with open(e.path, "rb") as src, open(out, "wb") as dst:
        src.seek(e.offset)
        left = length
        while left > 0:
            chunk = src.read(min(left, 4 << 20))
            if not chunk:
                break
            dst.write(chunk)
            left -= len(chunk)
    return out
