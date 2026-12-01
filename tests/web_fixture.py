"""Local web + HLS server for resolver / ad-blocking tests.

Serves pages with embedded players (and decoy ads), plus HLS streams with
server-side-inserted ad breaks.  Every request is logged so tests can prove
ad segments were never fetched.
"""
from __future__ import annotations

import os
import shutil
import subprocess
import threading
from http.server import SimpleHTTPRequestHandler, ThreadingHTTPServer

HERE = os.path.dirname(os.path.abspath(__file__))
SAMPLES = os.path.join(HERE, "samples")
FF = shutil.which("ffmpeg") or "ffmpeg"
SEG = 2.0


def _hls_segments(root: str):
    """6 content segments (testsrc2) + 3 ad segments (red), 2 s each, MPEG-TS."""
    os.makedirs(os.path.join(root, "hls"), exist_ok=True)
    for name, src, n in (("content", "testsrc2", 6), ("ad", "color=c=red", 3)):
        if os.path.exists(os.path.join(root, "hls", f"{name}{n - 1}.ts")):
            continue
        subprocess.run([FF, "-y", "-v", "error", "-f", "lavfi", "-i", f"{src}{':' if '=' in src else '='}s=640x360:r=30:d={n * SEG}",
                        "-f", "lavfi", "-i", f"sine=f=440:r=48000:d={n * SEG}",
                        "-c:v", "libx264", "-preset", "ultrafast", "-g", "60", "-keyint_min", "60",
                        "-sc_threshold", "0", "-c:a", "aac", "-f", "segment", "-segment_time", str(SEG),
                        "-segment_format", "mpegts", "-reset_timestamps", "0",
                        os.path.join(root, "hls", f"{name}%d.ts")], check=True)


def build(root: str, port: int) -> None:
    os.makedirs(os.path.join(root, "media"), exist_ok=True)
    for f in ("h264_aac.mp4", "h264_1080p60.mp4", "vp9_opus.webm", "av1_svt.mkv"):
        dst = os.path.join(root, "media", f)
        if not os.path.exists(dst):
            shutil.copy(os.path.join(SAMPLES, f), dst)
    _hls_segments(root)
    base = f"http://127.0.0.1:{port}"
    pages = {
        "page_video.html": """<html><head><title>Plain video page</title></head><body>
            <video controls src="https://pubads.g.doubleclick.net/gampad/ads/preroll.mp4"></video>
            <video controls><source src="/ads/preroll.mp4" type="video/mp4">
                            <source src="media/h264_aac.mp4" type="video/mp4"></video></body></html>""",
        "page_og.html": """<html><head><meta property="og:title" content="OG clip">
            <meta property="og:video" content="media/vp9_opus.webm"></head><body></body></html>""",
        "player.html": f"""<html><head><script type="application/ld+json">
            {{"@type":"VideoObject","name":"Embedded","contentUrl":"/media/h264_1080p60.mp4"}}</script>
            <script>var backup = "{base}/media/av1_svt.mkv"; var ad = "{base}/vast/ad.mp4";</script>
            </head><body></body></html>""",
        "page_iframe.html": """<html><head><title>Article with embedded player</title></head><body>
            <iframe src="https://googleads.g.doubleclick.net/pagead/ads?x=1"></iframe>
            <p>text</p><iframe src="player.html"></iframe></body></html>""",
        "page_multi.html": """<html><body><video src="media/h264_aac.mp4"></video>
            <video src="media/h264_1080p60.mp4"></video></body></html>""",
    }
    for name, body in pages.items():
        with open(os.path.join(root, name), "w") as f:
            f.write(body)
    c = [f"content{i}.ts" for i in range(6)]
    a = [f"ad{i}.ts" for i in range(3)]
    inf = f"#EXTINF:{SEG:.3f},"
    vod = ["#EXTM3U", "#EXT-X-VERSION:3", f"#EXT-X-TARGETDURATION:{int(SEG)}", "#EXT-X-MEDIA-SEQUENCE:0",
           "#EXT-X-PLAYLIST-TYPE:VOD",
           inf, c[0], inf, c[1],
           "#EXT-X-CUE-OUT:DURATION=2.0", "#EXT-X-DISCONTINUITY", inf, a[0], "#EXT-X-CUE-IN",
           "#EXT-X-DISCONTINUITY", inf, c[2], inf, c[3],
           '#EXT-X-DATERANGE:ID="ad2",CLASS="com.example.ad",START-DATE="2026-01-01T00:00:00Z"',
           "#EXT-X-DISCONTINUITY", inf, a[1],
           '#EXT-X-DATERANGE:ID="ad2",END-DATE="2026-01-01T00:00:02Z"',
           "#EXT-X-DISCONTINUITY", inf, c[4],
           "#EXT-X-DISCONTINUITY", inf, "https://ads.doubleclick.net/stitch/ad2.ts",
           "#EXT-X-DISCONTINUITY", inf, c[5], "#EXT-X-ENDLIST"]
    with open(os.path.join(root, "hls", "vod.m3u8"), "w") as f:
        f.write("\n".join(vod) + "\n")
    with open(os.path.join(root, "hls", "master.m3u8"), "w") as f:
        f.write("#EXTM3U\n#EXT-X-STREAM-INF:BANDWIDTH=900000,RESOLUTION=640x360\nvod.m3u8\n")


class Fixture:
    """Threaded server; ``log`` lists request paths; ``/hls/live.m3u8``
    slides a 3-segment window forward on each request, with an ad break."""

    def __init__(self):
        self.root = os.path.join(SAMPLES, "web")
        self.log: list[str] = []
        self.live_calls = 0
        fx = self
        live = [("content0.ts", False), ("content1.ts", False), ("ad0.ts", True), ("ad1.ts", True),
                ("content2.ts", False), ("content3.ts", False), ("content4.ts", False), ("content5.ts", False)]

        class H(SimpleHTTPRequestHandler):
            def __init__(self, *a, **k):
                super().__init__(*a, directory=fx.root, **k)

            def log_message(self, *a):
                pass

            def do_GET(self):
                fx.log.append(self.path)
                if self.path.startswith("/hls/live.m3u8"):
                    i = min(fx.live_calls, len(live) - 3)
                    fx.live_calls += 1
                    lines = ["#EXTM3U", "#EXT-X-VERSION:3", f"#EXT-X-TARGETDURATION:{int(SEG)}",
                             f"#EXT-X-MEDIA-SEQUENCE:{i}"]
                    in_ad = False
                    for name, ad in live[i:i + 3]:
                        if ad and not in_ad:
                            lines += ["#EXT-X-CUE-OUT:DURATION=4.0", "#EXT-X-DISCONTINUITY"]
                        if in_ad and not ad:
                            lines += ["#EXT-X-CUE-IN", "#EXT-X-DISCONTINUITY"]
                        in_ad = ad
                        lines += [f"#EXTINF:{SEG:.3f},", name]
                    body = ("\n".join(lines) + "\n").encode()
                    self.send_response(200)
                    self.send_header("Content-Type", "application/vnd.apple.mpegurl")
                    self.send_header("Content-Length", str(len(body)))
                    self.end_headers()
                    self.wfile.write(body)
                    return
                self._ranged_file()

            def _ranged_file(self):
                """Static files with HTTP Range support, like any real web server."""
                path = self.translate_path(self.path)
                if not os.path.isfile(path):
                    return super().do_GET()
                size = os.path.getsize(path)
                rng = self.headers.get("Range")
                start, end = 0, size - 1
                if rng and rng.startswith("bytes="):
                    a, _, b = rng[6:].partition("-")
                    start = int(a) if a else size - int(b)
                    end = int(b) if a and b else size - 1
                    self.send_response(206)
                    self.send_header("Content-Range", f"bytes {start}-{end}/{size}")
                else:
                    self.send_response(200)
                self.send_header("Accept-Ranges", "bytes")
                self.send_header("Content-Type", self.guess_type(path))
                self.send_header("Content-Length", str(end - start + 1))
                self.end_headers()
                with open(path, "rb") as f:
                    f.seek(start)
                    left = end - start + 1
                    while left > 0:
                        chunk = f.read(min(left, 1 << 16))
                        if not chunk:
                            break
                        try:
                            self.wfile.write(chunk)
                        except (BrokenPipeError, ConnectionResetError):
                            return
                        left -= len(chunk)

        self.httpd = ThreadingHTTPServer(("127.0.0.1", 0), H)
        self.port = self.httpd.server_address[1]
        build(self.root, self.port)
        threading.Thread(target=self.httpd.serve_forever, daemon=True).start()

    def url(self, path: str) -> str:
        return f"http://127.0.0.1:{self.port}/{path.lstrip('/')}"

    def close(self):
        self.httpd.shutdown()
        self.httpd.server_close()
