"""Local HLS playlist proxy that strips ad breaks.

Only *playlists* go through the proxy (they're tiny).  Media segments are
rewritten to absolute origin URLs, so video bytes flow straight from the
server to the decoder with zero added latency or CPU.  Live playlists are
re-filtered on every reload.
"""
from __future__ import annotations

import base64
import json
import threading
import urllib.parse
import urllib.request
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer

from .adblock import UA, AdBlock, SeqMap, filter_hls


def _b64(s: str) -> str:
    return base64.urlsafe_b64encode(s.encode()).decode().rstrip("=")


def _unb64(s: str) -> str:
    return base64.urlsafe_b64decode(s + "=" * (-len(s) % 4)).decode()


class HLSProxy:
    def __init__(self, adblock: AdBlock):
        self.ab = adblock
        self.stats = {"removed": 0, "removed_secs": 0.0, "playlists": 0}
        self.on_removed = lambda n, secs: None
        self._seq: dict[str, SeqMap] = {}
        self._seen_removed: set[str] = set()
        proxy = self

        class Handler(BaseHTTPRequestHandler):
            protocol_version = "HTTP/1.1"

            def log_message(self, *a):
                pass

            def do_GET(self):
                q = urllib.parse.parse_qs(urllib.parse.urlsplit(self.path).query)
                try:
                    url = _unb64(q["u"][0])
                    headers = json.loads(_unb64(q["h"][0])) if "h" in q else {}
                    body = proxy.fetch_playlist(url, headers)
                except Exception as e:                    # upstream failure -> 502 for mpv
                    msg = str(e).encode()
                    self.send_response(502)
                    self.send_header("Content-Length", str(len(msg)))
                    self.end_headers()
                    self.wfile.write(msg)
                    return
                data = body.encode()
                self.send_response(200)
                self.send_header("Content-Type", "application/vnd.apple.mpegurl")
                self.send_header("Cache-Control", "no-cache")
                self.send_header("Content-Length", str(len(data)))
                self.end_headers()
                self.wfile.write(data)

        self.server = ThreadingHTTPServer(("127.0.0.1", 0), Handler)
        self.server.daemon_threads = True
        self.port = self.server.server_address[1]
        threading.Thread(target=self.server.serve_forever, name="lumen-hls-proxy", daemon=True).start()

    def wrap(self, url: str, headers: dict | None = None) -> str:
        q = f"u={_b64(url)}" + (f"&h={_b64(json.dumps(headers))}" if headers else "")
        return f"http://127.0.0.1:{self.port}/p.m3u8?{q}"

    def fetch_playlist(self, url: str, headers: dict) -> str:
        req = urllib.request.Request(url, headers={"User-Agent": UA, **headers})
        with urllib.request.urlopen(req, timeout=15) as r:
            final = r.geturl()
            text = r.read().decode("utf-8", "replace")
        if not text.lstrip().startswith("#EXTM3U"):
            raise ValueError("not an HLS playlist")
        seq = self._seq.setdefault(url, SeqMap())
        res = filter_hls(text, final, self.ab, seq, rewrite_variant=lambda u: self.wrap(u, headers))
        self.stats["playlists"] += 1
        # live playlists repeat segments on every reload: count each ad segment once
        new = [(u, d) for u, d in zip(res.removed_urls, res.removed_durs) if u not in self._seen_removed]
        if new:
            self._seen_removed.update(u for u, _ in new)
            n, secs = len(new), sum(d for _, d in new)
            self.stats["removed"] += n
            self.stats["removed_secs"] += secs
            self.on_removed(n, secs)
        return res.text

    def close(self):
        self.server.shutdown()
        self.server.server_close()
