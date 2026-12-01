"""Turn any URL (a page with an embedded player, a share link, a manifest)
into direct media URLs at the best available quality.

  1. direct media / manifests are used as-is (content sniffed, not guessed)
  2. yt-dlp, when installed, for the 1800+ sites it knows (best video+audio)
  3. Lumen's own page scraper for everything else: <video>/<source>,
     OpenGraph/Twitter player tags, JSON-LD VideoObject, <iframe> embeds
     (followed one level), and media URLs inside scripts

Ad/tracker URLs are dropped at every step, and candidates are ranked by
actually probing them.
"""
from __future__ import annotations

import html
import json
import re
import urllib.parse
import urllib.request
from concurrent.futures import ThreadPoolExecutor
from dataclasses import dataclass, field
from html.parser import HTMLParser

from .adblock import UA, AdBlock
from .probe import MediaInfo, ProbeError, probe

MEDIA_RE = re.compile(r"""https?:[^\s"'<>()\\]+?\.(?:m3u8|mpd|mp4|m4v|webm|mov|mkv|ts|ogv|flv)(?:\?[^\s"'<>\\]*)?""", re.I)
MEDIA_TYPES = ("video/", "audio/", "application/vnd.apple.mpegurl", "application/x-mpegurl",
               "application/dash+xml", "application/octet-stream")


@dataclass
class Source:
    url: str
    via: str                                 # direct | yt-dlp | <video> | og:video | iframe | script …
    headers: dict = field(default_factory=dict)
    audio_url: str | None = None             # separate audio (adaptive formats)
    title: str = ""
    page: str = ""
    info: MediaInfo | None = None
    note: str = ""

    @property
    def where(self) -> str:
        return self.via

    def mpv_options(self) -> list[tuple[str, str]]:
        """Per-file mpv options: sidecar audio + the headers the host requires."""
        out = []
        if self.audio_url:
            out.append(("audio-files-append", self.audio_url))
        for k, v in self.headers.items():
            lk = k.lower()
            if lk == "user-agent":
                out.append(("user-agent", v))
            elif lk == "referer":
                out.append(("referrer", v))
            else:
                out.append(("http-header-fields-append", f"{k}: {v}"))
        return out

    @property
    def is_hls(self) -> bool:
        return ".m3u8" in self.url.lower() or "mpegurl" in self.note

    @property
    def label(self) -> str:
        v = self.info.video[0] if self.info and self.info.video else None
        q = f"{v.width}×{v.height} {v.codec}" if v else (self.note or "")
        host = urllib.parse.urlsplit(self.url).hostname or ""
        return " · ".join(b for b in (self.title or None, self.via, q, host) if b)


def is_url(s: str) -> bool:
    return bool(re.match(r"^[a-z][a-z0-9+.\-]*://", s or "", re.I)) and not s.startswith("file://")


def _get(url: str, headers=None, timeout=12.0, limit=4 << 20) -> tuple[str, str, bytes]:
    """(final url, content-type, body ≤ limit)."""
    req = urllib.request.Request(url, headers={"User-Agent": UA, "Accept": "*/*", **(headers or {})})
    with urllib.request.urlopen(req, timeout=timeout) as r:
        return r.geturl(), (r.headers.get("Content-Type") or "").lower(), r.read(limit)


class _Scraper(HTMLParser):
    def __init__(self, base: str):
        super().__init__(convert_charrefs=True)
        self.base = base
        self.found: list[tuple[str, str]] = []       # (url, via)
        self.iframes: list[str] = []
        self.title = ""
        self._in_title = False
        self._scripts: list[str] = []
        self._in_script = False

    def _add(self, u, via):
        if u:
            self.found.append((urllib.parse.urljoin(self.base, html.unescape(u.strip())), via))

    def handle_starttag(self, tag, attrs):
        a = dict(attrs)
        if tag in ("video", "audio") and a.get("src"):
            self._add(a["src"], f"<{tag}>")
        elif tag == "source" and a.get("src"):
            self._add(a["src"], "<source>")
        elif tag == "meta":
            prop = (a.get("property") or a.get("name") or "").lower()
            if prop in ("og:video", "og:video:url", "og:video:secure_url", "twitter:player:stream",
                        "twitter:player:stream:url"):
                self._add(a.get("content"), prop)
            elif prop == "og:title" and not self.title:
                self.title = a.get("content") or ""
        elif tag == "link" and (a.get("rel") or "").lower() == "video_src":
            self._add(a.get("href"), "video_src")
        elif tag in ("iframe", "embed") and a.get("src"):
            self.iframes.append(urllib.parse.urljoin(self.base, html.unescape(a["src"])))
        elif tag == "title":
            self._in_title = True
        elif tag == "script":
            self._in_script = True
            self._scripts.append("")

    def handle_endtag(self, tag):
        if tag == "title":
            self._in_title = False
        elif tag == "script":
            self._in_script = False

    def handle_data(self, data):
        if self._in_title and not self.title:
            self.title = data.strip()
        if self._in_script:
            self._scripts[-1] += data

    def finish(self):
        for js in self._scripts:
            try:                                          # JSON-LD VideoObject
                blobs = json.loads(js)
                for b in (blobs if isinstance(blobs, list) else [blobs]):
                    if not isinstance(b, dict):
                        continue
                    if isinstance(b.get("contentUrl"), str):
                        self._add(b["contentUrl"], "json-ld")
                    if isinstance(b.get("embedUrl"), str):
                        self.iframes.append(urllib.parse.urljoin(self.base, b["embedUrl"]))
            except (ValueError, TypeError):
                pass
            for m in MEDIA_RE.finditer(js.replace("\\/", "/")):
                self.found.append((m.group(0), "script"))


def scrape(url: str, ab: AdBlock, depth: int = 1) -> list[Source]:
    final, ctype, body = _get(url)
    p = _Scraper(final)
    p.feed(body.decode("utf-8", "replace"))
    p.finish()
    out, seen = [], set()
    for u, via in p.found:
        if u in seen or ab.is_ad(u):
            continue
        seen.add(u)
        out.append(Source(u, via, title=p.title, page=final, headers={"Referer": final}))
    if depth > 0:
        for fr in p.iframes:
            if ab.is_ad(fr) or fr in seen:
                continue
            seen.add(fr)
            try:
                for s in resolve(fr, ab, depth=depth - 1, rank=False):
                    s.via = f"iframe ▸ {s.via}"
                    s.title = s.title or p.title
                    out.append(s)
            except Exception:
                continue
    return out


def _ytdlp(url: str, ab: AdBlock) -> list[Source]:
    try:
        import yt_dlp
    except ImportError:
        return []
    class _Quiet:                         # "unsupported URL" is an expected fallback, not an error
        def debug(self, msg): pass
        def info(self, msg): pass
        def warning(self, msg): pass
        def error(self, msg): pass

    opts = {"quiet": True, "no_warnings": True, "skip_download": True, "noplaylist": True, "logger": _Quiet(),
            "format": "bestvideo*+bestaudio/best", "playlistend": 25, "socket_timeout": 15,
            "format_sort": ["res", "fps", "hdr:12", "vcodec:av01", "br"]}
    with yt_dlp.YoutubeDL(opts) as y:
        info = y.extract_info(url, download=False)
    entries = info.get("entries") if info.get("_type") == "playlist" else [info]
    out = []
    for e in entries or []:
        if not e:
            continue
        hdr = e.get("http_headers") or {}
        title = e.get("title") or ""
        if e.get("requested_formats"):
            fs = e["requested_formats"]
            v = next((f for f in fs if f.get("vcodec") not in (None, "none")), fs[0])
            a = next((f for f in fs if f.get("vcodec") in (None, "none") and f is not v), None)
            src = Source(v["url"], f"yt-dlp:{e.get('extractor_key', '')}", hdr, a["url"] if a else None, title, url,
                         note=f"{v.get('format_id')}+{a.get('format_id') if a else ''}")
        elif e.get("url"):
            src = Source(e["url"], f"yt-dlp:{e.get('extractor_key', '')}", hdr, None, title, url,
                         note=e.get("protocol") or "")
        else:
            continue
        if not ab.is_ad(src.url):
            out.append(src)
    return out


def resolve(url: str, ab: AdBlock, depth: int = 1, rank: bool = True) -> list[Source]:
    """Direct media URLs for ``url``, best first."""
    if ab.is_ad(url):
        return []
    cands: list[Source] = []
    try:
        final, ctype, head = _get(url, limit=2048)
    except Exception:
        final, ctype, head = url, "", b""
    if ctype.startswith(MEDIA_TYPES) or head.lstrip().startswith(b"#EXTM3U") or b"<MPD" in head[:512]:
        cands.append(Source(final, "direct", note=ctype))
    else:
        try:
            cands = _ytdlp(url, ab)
        except Exception:
            cands = []
        if not cands and ("html" in ctype or head.lstrip()[:1] == b"<"):
            cands = scrape(url, ab, depth)
    if not rank:
        return cands
    return rank_sources(cands)


def rank_sources(cands: list[Source], limit: int = 8) -> list[Source]:
    """Probe candidates in parallel; keep those that really have video, best first."""
    from .quality import select

    def pr(s: Source):
        try:
            hdr = "".join(f"{k}: {v}\r\n" for k, v in s.headers.items())
            s.info = probe(s.url, deep=False, timeout=15, headers=hdr or None)
        except ProbeError:
            s.info = None
        return s

    with ThreadPoolExecutor(4) as ex:
        probed = list(ex.map(pr, cands[:limit]))
    good = [s for s in probed if s.info and s.info.video]
    good.sort(key=lambda s: -select(s.info).video[0].score)
    return good or [s for s in probed if s.via.startswith("yt-dlp")]   # yt-dlp URLs may refuse plain probes
