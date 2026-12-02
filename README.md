# Lumen

A video player that plays everything and traces each file down to its raw metadata. It finds video wherever it's hidden: inside documents, archives, binaries and web pages. It can pull out the original bitstreams untouched, plays DVDs with full interactive menus, and blocks ads.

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
| **Direct raw extraction** | Pull the original bitstreams out of anything, **bit-for-bit**. Every stream comes out as its native elementary stream (H.264/HEVC → Annex-B, AV1 → OBU, VP8/9 → IVF, MPEG-2 → .m2v, AAC → ADTS, AC-3, DTS, TrueHD, FLAC, Opus, PCM → WAV, PGS → .sup, …), with nothing decoded or re-encoded. Also available: a lossless remux of all tracks, chapters and attachments into MKV; decoded raw frames (Y4M with the original bit depth and chroma, plus PCM); attachment dumps; and DVD titles as raw VOBs straight from the disc structure. It works on local files, embedded videos and web sources alike. |
| **Embedded video discovery** | Finds videos **inside other files**: DOCX/PPTX/XLSX/ODF/EPUB/ZIP (nested too), PDFs (every stream is inflated, attached files included), MKV attachments, and arbitrary binaries. Binaries are scanned by **signature carving**, and each hit is measured by walking its container's own structure (MP4 boxes, EBML segment, RIFF/OpenDML, FLV tag chain, ASF objects, Ogg pages, TS/M2TS sync, MPEG-PS packs). Candidates are verified by actually probing them, then **played in place** from the byte range, with no copying. A file that isn't itself playable opens its best embedded video automatically, or press Ctrl+E. |
| **Web-embedded video** | Paste any page URL. Lumen resolves the embedded player to direct media at the best quality: it uses yt-dlp for the 1,800+ sites it knows, and its own scraper for `<video>`/`<source>`, OpenGraph/Twitter players, JSON-LD, iframe embeds and media URLs inside scripts. Candidates are ranked by probing their real resolution and bitrate, and every source found on the page is listed. |
| **Built-in ad blocking** | ① About 150 built-in ad/tracker domains plus ad-server path rules, updatable from EasyList. ② **Server-side-inserted ads are stripped from HLS** by a local playlist proxy, which handles CUE-OUT/IN, SCTE-35, DATERANGE ad classes and ad-CDN segments. Ad segments are never even downloaded, live streams keep coherent sequence numbers, and encryption/init state is preserved. Media bytes still flow directly from the origin. ③ **SponsorBlock** skips sponsor, self-promo and interaction segments using the privacy-preserving hash-prefix API, so the video ID is never sent. ④ Commercial breaks in recordings are skipped via comskip `.edl`/`.txt` sidecars and ad-titled chapters. Skippable ranges are shown in amber on the timeline, and a deliberate seek into one is respected. |
| **DVD with interactive menus** | Plays DVD folders, ISO images and drives through libdvdnav's virtual machine: menus, button commands, still frames, chapters and titles, exactly as the disc author intended. Button highlights are drawn by Lumen and stay sharp at any size, and work with arrow keys + Enter or the mouse. The timeline shows the title clock and chapter marks, and the inspector lists every title so you can jump straight to one. |
| **Sleek by default** | Edge-to-edge video, frosted controls that fade away while you watch, vector UI that stays sharp at 4K and fractional scaling. Includes resume-where-you-left-off, folder auto-advance, drag & drop, URLs, and frame-exact seeking and stepping. |

<p>
<img src="docs/inspector-streams.png" width="49%" alt="Ranked streams with reasons">
<img src="docs/inspector-live.png" width="49%" alt="Live frame-pacing telemetry">
</p>
<p>
<img src="docs/inspector-overview.png" width="49%" alt="Media DNA overview">
<img src="docs/scrub-preview.png" width="49%" alt="Scrub preview with chapter name">
</p>
<p>
<img src="docs/dvd-menu.png" width="49%" alt="DVD menu with button highlight">
<img src="docs/embedded.png" width="49%" alt="Nine videos carved out of a binary blob">
</p>
<p>
<img src="docs/web-sources.png" width="49%" alt="Best source resolved from an embedded player">
<img src="docs/ad-skip.png" width="49%" alt="Commercial breaks marked on the timeline">
</p>

## Install & run

Lumen needs **libmpv** and **ffprobe** (FFmpeg) on the system, plus Python ≥ 3.10. Optional extras are **libdvdnav** for DVD menus (it ships with mpv/VLC builds) and **yt-dlp** for site-specific web extraction.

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
| O · Ctrl+L | open file · open URL / page | Ctrl+S | save full-resolution frame |
| Ctrl+D | open DVD folder / ISO | Ctrl+E | find embedded videos |
| Ctrl+M / Home | DVD root menu | PgUp / PgDn | DVD chapter − / + |
| right-click | extract raw · ad blocking · open… | ← → ↑ ↓ Enter | navigate DVD menus |

## Architecture

```
lumen/probe.py     deep tracer (ffprobe: format, streams, first-frame side data, packet timing)
lumen/quality.py   stream scoring, best-track selection, quality badges
lumen/governor.py  adaptive quality tiers (pure logic, unit-tested)
lumen/engine.py    libmpv render API → Qt OpenGL surface, async worker, telemetry
lumen/extract.py   bit-exact stream extraction, lossless remux, raw frames, DVD VOBs
lumen/embedded.py  embedded discovery: archives, PDFs, signature carving + structure walkers
lumen/resolve.py   page/URL → direct media (yt-dlp + scraper), ranked by probing
lumen/adblock.py   URL filter, HLS ad stripping, SponsorBlock, comskip/chapters
lumen/hlsproxy.py  local playlist proxy (segments go direct to origin)
lumen/dvd.py       libdvdnav VM via ctypes → segmented MPEG-PS stream into mpv
lumen/ui/          window, inspector, DVD overlay, hand-painted controls, thumbnails
```

**Threading model:** the GUI thread only renders and reads cached state. With libmpv's render API, any synchronous mpv call on the render thread can deadlock, because the core may be waiting on the VO, which is waiting on the render thread. So every command, option change and telemetry read runs on a dedicated worker. Property observers push state back as queued Qt signals. Thumbnails decode on their own thread.

**DVD segments:** libdvdnav emits MPEG-PS sectors. Discontinuities end the current stream *segment*, and the player reopens `lumendvd://<generation>` at the VM's new position. Discontinuities are channel hops after a button press, still frames, and PTS resets detected from NAV packets (`vobu_s_ptm` vs the previous `vobu_e_ptm`). Generation numbers guarantee a stale demuxer can never steal sectors.

## Tests

```bash
python -m pytest tests/                       # 91 tests: tracer, ranking, governor, extraction losslessness,
                                              # embedded discovery, resolver, HLS ad stripping, SponsorBlock
X="xvfb-run -s '-screen 0 1920x1080x24'"
$X python tests/gui_smoke.py /tmp/s $(ls tests/samples/*.*) tests/samples/embedded/*   # 29 files in the real app
$X python tests/gui_dvd.py /tmp/d                 # DVD menus: keys, mouse, titles, chapters, seek, root menu
$X python tests/gui_web.py /tmp/w                 # page embeds, ad-free HLS, ad skipping, extraction, menus
```

`tests/make_samples.py` generates 23 clips across containers and codecs. They cover HDR10 4K HEVC, HLG, AV1 (two encoders), VP8/9, ProRes, DNxHD, FFV1, HuffYUV, MPEG-2 interlaced TS, MJPEG, Theora, FLV, WMV, H.263/3GP, GIF and VFR. One multitrack MKV has 2 video, 4 audio and 3 subtitle tracks plus chapters. The GUI smoke test opens each clip in the real app and checks:
- playback advances,
- the tracer's chosen tracks are the ones actually playing,
- the mpv log has no errors.

It also screenshots each clip.

Other fixtures:
- **Extraction tests** decode every extracted raw stream and compare it with the original, sample-exact.
- `tests/make_dvd.py` authors a **real DVD with an interactive menu** (dvdauthor + spumux buttons).
- `tests/make_embedded.py` hides videos in a PPTX, DOCX, nested ZIP, PDF, MKV attachment, and a blob containing 9 containers.
- `tests/web_fixture.py` serves pages with embedded players and decoy ads, plus VOD and **live** HLS with stitched ad breaks. It logs every request, so the tests can prove that no ad segment was ever fetched.

**Testing note:** the GUI suites run in a container with no GPU (Mesa llvmpipe software GL). There, mpv's own GPU renderer occasionally presents a black or half-field frame at high resolutions. Plain mpv, with none of Lumen's code, does the same on that machine (0 of 8 runs correct). It isn't present on real GPUs.

## Android (`android/`)

A native Kotlin port of Lumen, built on libmpv (mpv 0.41 / FFmpeg 8.1).

- MediaCodec hardware decoding with a zero-copy `mediacodec_embed` tier (also used for HDR), `Surface.setFrameRate` refresh-rate matching and an adaptive quality governor.
- Embedded-video carving (MP4, MKV/WebM, AVI, FLV, ASF, Ogg, TS, MPEG-PS, MXF), ZIP and PDF members, raw elementary-stream extraction.
- Ad blocking: host/path filter, HLS ad-break stripping proxy, SponsorBlock, comskip EDL.
- DVD menus: libdvdread 6.1.3 + libdvdnav 6.1.1 compiled with the NDK into `liblumendvd.so` (`dvd-native/build.sh`), streamed to mpv as MPEG-PS segments over an OS pipe. ISOs opened through the system picker work without a storage permission.
- Gestures, inspector, picture-in-picture, Android TV / D-pad, per-ABI APKs (16 KB page aligned).

Look and feel: Liquid Glass made of slime. Every control is clear, lit-through goo, and nothing has weight or falls.
- Goo surfaces are simulated with surface tension: they dent exactly where your finger lands, ripples run round the edge, and they settle like thick liquid.
- The seek bar is a clear tube filling with green goo. The playhead bead smears along the tube when you drag fast.
- Loading and buffering show a floating, slowly morphing goo blob. Toasts swell in as drops of dark goo.
- System "animations off" stills everything. Screenshots are in `docs/slime/`.

Build:

```sh
cd android
dvd-native/build.sh            # optional: rebuilds the JNI libraries (needs NDK r28)
./gradlew :core:test :app:testDebugUnitTest lint assembleRelease
```

Release signing reads `LUMEN_STORE_FILE`, `LUMEN_STORE_PASSWORD`, `LUMEN_KEY_ALIAS`, `LUMEN_KEY_PASSWORD`.

Tested with JVM tests (core, including real libdvdnav on an authored ISO) and Robolectric (app). It has not been run on a physical device or emulator.

## FrogMode Goo (`android/frog/`)

A from-scratch rebuild of FrogMode on the Lumen player and the goo design system. It keeps FrogMode's frogs, colour worlds and layout: header, genre chips, swipeable feature cards, shelves, and a dock with Home, Search, Downloads, Library and Settings.

| Mode | Catalogue | Plays / opens |
|---|---|---|
| Anime, Manga | AniList (adult titles excluded) | official streaming / reading services, YouTube trailers |
| Movies | Apple's top-movie charts, your upcoming-titles seed | official trailers in Lumen, Apple TV / JustWatch |
| TV | TVmaze: today, schedules, seasons | network sites, IMDb, JustWatch |
| Live TV | iptv-org public channel index (no adult/closed channels) + your M3U playlists | in Lumen, with each stream's headers |
| Music | artists' Bandcamp pages (bundled directory), Live Music Archive, netlabels | in Lumen as playlists; playlists of your own |
| Audiobooks | LibriVox (public domain) via the Internet Archive | in Lumen, chapters as a playlist, downloadable |
| Vault (black frog) | empty: only sources you add (M3U/M3U8 playlists, RSS/podcast-style feeds, direct links, web pages) | in Lumen; optional PIN; kept out of other worlds' Library/Continue and Lumen's recents |

Each mode re-tints the goo, the pond background and the dock live. A colour wheel in Settings → Look re-tints a mode your way. There's an offline seed for first launch, and an on-disk cache so anything you've opened works offline. It installs next to Lumen (`com.frogmode.goo`).

Build: `./gradlew :frog:assembleRelease`. To run the screenshot tour against the live services: `./gradlew :frog:testDebugUnitTest --tests com.frogmode.goo.FrogShots -Pfrog.net=1`. Screenshots are in `docs/frogmode/`.
