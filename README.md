# Lumen

A video player that plays everything, traces each file down to its raw metadata, and automatically picks the best-quality streams. It also adapts rendering quality so playback never drops frames.

![Lumen playing a 4K HDR10 file](docs/player.png)

## What it does

| | |
|---|---|
| **Plays (almost) everything** | Decoding runs on FFmpeg's libraries (through libmpv), the same family of decoders VLC uses: H.264, HEVC, AV1, VP8/9, MPEG-1/2/4, ProRes, DNxHD, FFV1, Theora, WMV, FLV, MJPEG, GIF and hundreds more, in MKV, MP4/MOV, AVI, TS, MXF, WebM, OGG, ASF, 3GP… plus network streams (and YouTube-style pages when `yt-dlp` is installed). GPU decoding is used when available, with automatic software fallback. |
| **Media DNA tracer** | Every file is traced to its raw metadata: codec profile and level, bit depth, chroma subsampling, colour range/matrix/primaries/transfer, **HDR10 / HDR10+ / HLG / Dolby Vision** (mastering display, MaxCLL/MaxFALL, DV profile), true frame rate and **VFR detection from packet timing**, interlacing, rotation, lossless flags, Atmos/DTS:X hints, chapters, attachments, every tag. The complete raw tree is browsable and searchable, and can be exported as JSON. |
| **Best-stream selection** | Every video, audio and subtitle track is scored, and the inspector shows the reason for each score. Lumen plays the winners: highest resolution × frame rate × bit depth × HDR × efficiency-weighted bitrate for picture; preferred language, then channels, lossless and object audio for sound, with commentary and description tracks pushed down. Forced subtitles turn on automatically, or subtitles in your language when the audio is foreign. |
| **Adaptive quality governor** | Renders at the highest scaler/debanding tier the machine can sustain. It measures GPU render time against the display's frame budget every second and steps down before frames drop. It steps back up after 15 s of headroom, and a tier that failed is locked out for 60 s so it never oscillates. You can also pin a tier yourself. |
| **Display-locked playback** | `display-resample` sync uses the monitor's real refresh rate, which follows the window between monitors. Interpolation turns on only for uneven cadences (e.g. 24p on 60 Hz), so integer cadences stay untouched and sharp. HDR passthrough or tone-mapping is automatic. |
| **Frame-pacing telemetry** | The live inspector graphs the interval of every presented frame against the ideal cadence. Alongside it: GPU time vs. budget, drops, delayed/mistimed frames, vsync jitter, A/V sync, decoder and hwdec in use, and source/output colour pipeline. |
| **Scrub preview** | Hover the timeline to see thumbnails and chapter names. Thumbnails are decoded from keyframes only, on a background thread, in coarse-to-fine order, so previews are ready within moments even for long 4K files. |
| **Sleek by default** | Edge-to-edge video, frosted controls that fade away while you watch, vector UI that stays sharp at 4K and fractional scaling. Includes resume-where-you-left-off, folder auto-advance, drag & drop, URLs, and frame-exact seeking and stepping. |

<p>
<img src="docs/inspector-streams.png" width="49%" alt="Ranked streams with reasons">
<img src="docs/inspector-live.png" width="49%" alt="Live frame-pacing telemetry">
</p>
<p>
<img src="docs/inspector-overview.png" width="49%" alt="Media DNA overview">
<img src="docs/scrub-preview.png" width="49%" alt="Scrub preview with chapter name">
</p>

## Install & run

Lumen needs **libmpv** and **ffprobe** (FFmpeg) on the system, plus Python ≥ 3.10.

```bash
# Debian/Ubuntu
sudo apt install libmpv2 ffmpeg            # libmpv1 on older releases
# macOS
brew install mpv ffmpeg
# Windows: put libmpv-2.dll (from the mpv project builds) and ffprobe.exe on PATH

pip install -r requirements.txt
python -m lumen                             # or: python -m lumen movie.mkv
python -m lumen --probe movie.mkv           # print the trace + ranking, no GUI
python -m lumen --probe movie.mkv --json    # full machine-readable trace
```

## Keys

| Key | Action | Key | Action |
|---|---|---|---|
| Space / K | play · pause | F / Enter / double-click | fullscreen |
| ← → | ±5 s (Shift ±1 s, Ctrl ±60 s) | J / L | ±10 s |
| , . | frame step back / forward | 0–9 | jump to 0–90 % |
| ↑ ↓ / wheel | volume | M | mute |
| [ ] / Backspace | speed − / + / reset | Q | cycle quality (Auto → Ultra → … ) |
| A / C / V | cycle audio / subtitles / video | T | track menu |
| I / Tab | Media DNA inspector | N / P | next / previous file in folder |
| O · Ctrl+L | open file · open URL | Ctrl+S | save full-resolution frame |

## Architecture

```
lumen/probe.py     deep tracer (ffprobe: format, streams, first-frame side data, packet timing)
lumen/quality.py   stream scoring, best-track selection, quality badges
lumen/governor.py  adaptive quality tiers (pure logic, unit-tested)
lumen/engine.py    libmpv render API → Qt OpenGL surface, async worker, telemetry
lumen/ui/          window, inspector, hand-painted controls, thumbnail cache
```

**Threading model:** the GUI thread only renders and reads cached state. With libmpv's render API, any synchronous mpv call on the render thread can deadlock, because the core may be waiting on the VO, which is waiting on the render thread. So every command, option change and telemetry read runs on a dedicated worker. Property observers push state back as queued Qt signals. Thumbnails decode on their own thread.

## Tests

```bash
python -m pytest tests/test_core.py          # tracer, ranking, governor (builds a sample zoo)
xvfb-run -s "-screen 0 1920x1080x24" python tests/gui_smoke.py /tmp/shots $(ls tests/samples/*.*)
```

`tests/make_samples.py` generates 23 clips across containers and codecs. They cover HDR10 4K HEVC, HLG, AV1 (two encoders), VP8/9, ProRes, DNxHD, FFV1, HuffYUV, MPEG-2 interlaced TS, MJPEG, Theora, FLV, WMV, H.263/3GP, GIF and VFR. One multitrack MKV has 2 video, 4 audio and 3 subtitle tracks plus chapters. The GUI smoke test opens each clip in the real app and checks:
- playback advances,
- the tracer's chosen tracks are the ones actually playing,
- the mpv log has no errors.

It also screenshots each clip.
