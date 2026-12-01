"""Built-in ad blocking for video.

  1. URL filter      – ad/tracker hosts (built-in list, updatable from EasyList)
                       plus ad-server path patterns (VAST/VMAP/IMA/pre-roll…).
                       Used by the page resolver and the HLS proxy.
  2. HLS ad strip    – server-side-inserted ad breaks are removed from HLS
                       playlists: CUE-OUT/CUE-IN spans, SCTE-35 markers,
                       DATERANGE ad classes, segments served from ad hosts.
                       Live playlists keep coherent media-sequence numbers.
  3. SponsorBlock    – community-marked sponsor/self-promo/interaction
                       segments in YouTube videos are skipped.  Lookups use
                       the 4-character hash-prefix API so the video id itself
                       is never sent.
  4. Recordings      – comskip .edl / .txt sidecars and ad-titled chapters.
"""
from __future__ import annotations

import hashlib
import json
import os
import re
import threading
import urllib.parse
import urllib.request
from dataclasses import dataclass

UA = "Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0 Safari/537.36"

AD_HOSTS = frozenset("""
doubleclick.net googlesyndication.com googleadservices.com googletagservices.com adservice.google.com
pagead2.googlesyndication.com imasdk.googleapis.com securepubads.g.doubleclick.net pubads.g.doubleclick.net
2mdn.net admob.com adnxs.com adnxs-simple.com adsrvr.org advertising.com amazon-adsystem.com aax.amazon-adsystem.com
moatads.com moatpixel.com scorecardresearch.com taboola.com outbrain.com criteo.com criteo.net pubmatic.com
rubiconproject.com openx.net openx.com spotxchange.com spotx.tv springserve.com fwmrm.net freewheel.tv
innovid.com tremorhub.com tremorvideo.com teads.tv adform.net smartadserver.com yieldmo.com serving-sys.com
flashtalking.com sizmek.com casalemedia.com indexww.com contextweb.com sharethrough.com triplelift.com
33across.com gumgum.com media.net lijit.com sovrn.com adcolony.com applovin.com unityads.unity3d.com
vungle.com chartboost.com inmobi.com mopub.com ads.yahoo.com adtech.de yieldlab.net stickyadstv.com
smaato.net bidswitch.net adsafeprotected.com doubleverify.com iasds01.com quantserve.com quantcount.com
zedo.com adition.com adhese.com improvedigital.com district-m.net emxdgt.com sonobi.com undertone.com
connatix.com aniview.com vidazoo.com primis.tech minutemedia-prebid.com videoamp.com jwpltx.com
ad.doubleclick.net ads.twitter.com ads-twitter.com ads.linkedin.com analytics.tiktok.com ads.tiktok.com
adsystem.com adserver.com adtechus.com advertserve.com adbrite.com adzerk.net kargo.com nativo.com
revcontent.com mgid.com zergnet.com adblade.com ad-delivery.net adsmoloco.com unrulymedia.com
ads.pubmatic.com ib.adnxs.com cdn.adnxs.com vast.adsrvr.org ads.stickyadstv.com mediavine.com
ezoic.net adthrive.com adsterra.com propellerads.com popads.net popcash.net exoclick.com
juicyads.com trafficjunky.net trafficjunky.com adskeeper.com yllix.com hilltopads.net
""".split())

AD_PATH = re.compile(
    r"(?:^|[/_.\-?&=])(?:ads?|adserver|adservice|adsystem|advert(?:s|isement)?|vast|vmap|ima3|"
    r"preroll|pre-roll|midroll|mid-roll|postroll|adbreak|ad_break|adunit|ad-unit|sponsored)"
    r"(?:$|[/_.\-?&=])", re.I)
CONFIG = os.path.join(os.path.expanduser("~"), ".config", "lumen")
FILTER_FILE = os.path.join(CONFIG, "adblock-hosts.txt")
FILTER_SOURCES = [
    "https://easylist.to/easylist/easylist.txt",
    "https://pgl.yoyo.org/adservers/serverlist.php?hostformat=nohtml&showintro=0&mimetype=plaintext",
]


class AdBlock:
    def __init__(self, enabled: bool = True):
        self.enabled = enabled
        self.hosts: set[str] = set(AD_HOSTS)
        self.blocked = 0
        self._lock = threading.Lock()
        self.load()

    def load(self) -> int:
        try:
            with open(FILTER_FILE) as f:
                extra = {ln.strip() for ln in f if ln.strip() and not ln.startswith("#")}
        except OSError:
            extra = set()
        self.hosts = set(AD_HOSTS) | extra
        return len(self.hosts)

    def host_blocked(self, host: str) -> bool:
        host = (host or "").lower().rstrip(".")
        parts = host.split(".")
        return any(".".join(parts[i:]) in self.hosts for i in range(len(parts) - 1))

    def is_ad(self, url: str) -> bool:
        if not self.enabled or not url:
            return False
        u = urllib.parse.urlsplit(url)
        hit = self.host_blocked(u.hostname or "") or bool(AD_PATH.search(u.path + ("?" + u.query if u.query else "")))
        if hit:
            with self._lock:
                self.blocked += 1
        return hit

    @staticmethod
    def parse_filter_list(text: str) -> set[str]:
        """Domains from EasyList (``||domain^`` rules without paths) or plain host lists."""
        out = set()
        for ln in text.splitlines():
            ln = ln.strip()
            if not ln or ln[0] in "!#[":
                continue
            m = re.match(r"^\|\|([a-z0-9.\-]+\.[a-z]{2,})\^(?:\$(?:third-party|script|image|subdocument|media|xmlhttprequest|~?[a-z\-]+)(?:,[~a-z\-=|.]+)*)?$", ln, re.I)
            if m:
                out.add(m.group(1).lower())
                continue
            m = re.match(r"^(?:0\.0\.0\.0|127\.0\.0\.1)?\s*([a-z0-9.\-]+\.[a-z]{2,})$", ln, re.I)
            if m and "/" not in ln:
                out.add(m.group(1).lower())
        return out

    def update(self, sources=FILTER_SOURCES, timeout: float = 20.0) -> int:
        """Download filter lists → ~/.config/lumen/adblock-hosts.txt.  Returns domain count."""
        hosts: set[str] = set()
        for src in sources:
            req = urllib.request.Request(src, headers={"User-Agent": "lumen-adblock"})
            with urllib.request.urlopen(req, timeout=timeout) as r:
                hosts |= self.parse_filter_list(r.read().decode("utf-8", "replace"))
        if not hosts:
            raise RuntimeError("filter lists were empty")
        os.makedirs(CONFIG, exist_ok=True)
        tmp = FILTER_FILE + ".tmp"
        with open(tmp, "w") as f:
            f.write("# generated by Lumen from: " + " ".join(sources) + "\n" + "\n".join(sorted(hosts)))
        os.replace(tmp, FILTER_FILE)
        return self.load()


# ------------------------------------------------------------------ HLS ----
_ATTR_URI = re.compile(r'URI="([^"]+)"')
_AD_DATERANGE = re.compile(r'CLASS="[^"]*(?:ad|interstitial|stitched)[^"]*"|SCTE35-OUT|X-AD-', re.I)


@dataclass
class HLSResult:
    text: str
    removed: int = 0
    removed_secs: float = 0.0
    master: bool = False
    removed_urls: tuple = ()
    removed_durs: tuple = ()


class SeqMap:
    """Stable output sequence numbers for content segments across live
    playlist reloads, so removing ad segments never confuses the client."""

    def __init__(self):
        self.seq: dict[str, int] = {}
        self.next = 0

    def number(self, key: str) -> int:
        if key not in self.seq:
            self.seq[key] = self.next
            self.next += 1
            if len(self.seq) > 20000:          # long-running live stream: forget old ones
                for k in list(self.seq)[:10000]:
                    del self.seq[k]
        return self.seq[key]


HEADER_TAGS = ("#EXTM3U", "#EXT-X-VERSION", "#EXT-X-TARGETDURATION", "#EXT-X-PLAYLIST-TYPE",
               "#EXT-X-INDEPENDENT-SEGMENTS", "#EXT-X-START", "#EXT-X-ALLOW-CACHE",
               "#EXT-X-SERVER-CONTROL", "#EXT-X-PART-INF")
AD_START = ("#EXT-X-CUE-OUT", "#EXT-X-SCTE35", "#EXT-OATCLS-SCTE35", "#EXT-X-SPLICEPOINT-SCTE35")


def filter_hls(text: str, base: str, ab: AdBlock, seqmap: SeqMap | None = None,
               rewrite_variant=lambda u: u) -> HLSResult:
    """Strip ad breaks from a media playlist (absolutising every URI), or
    route a master playlist's variants through ``rewrite_variant``."""
    lines = [ln.strip() for ln in text.splitlines()]
    absu = lambda u: urllib.parse.urljoin(base, u)  # noqa: E731
    attr_abs = lambda ln, f=absu: _ATTR_URI.sub(lambda m: f'URI="{f(m.group(1))}"', ln)  # noqa: E731

    if any(ln.startswith("#EXT-X-STREAM-INF") for ln in lines):       # ---- master playlist
        out, variant_next = [], False
        for ln in lines:
            if ln.startswith("#EXT-X-STREAM-INF"):
                variant_next = True
                out.append(ln)
            elif ln.startswith(("#EXT-X-MEDIA", "#EXT-X-I-FRAME-STREAM-INF")):
                out.append(attr_abs(ln, lambda u: rewrite_variant(absu(u))))
            elif ln and not ln.startswith("#") and variant_next:
                out.append(rewrite_variant(absu(ln)))
                variant_next = False
            else:
                out.append(ln)
        return HLSResult("\n".join(out) + "\n", master=True)

    # ---- media playlist: parse into segments with their effective state
    header, segs = [], []
    seq0, in_ad = 0, False
    ad_left: float | None = None        # seconds remaining in an ad break of declared length
    ad_ids: set[str] = set()            # DATERANGE ids that opened an ad break
    key = mp = None                     # sticky #EXT-X-KEY / #EXT-X-MAP in effect
    pending: list[str] = []             # per-segment tags (EXTINF, BYTERANGE, PDT, DISCONTINUITY…)
    for ln in lines:
        if not ln:
            continue
        if ln.startswith("#EXT-X-MEDIA-SEQUENCE:"):
            seq0 = int(ln.split(":", 1)[1] or 0)
        elif ln.startswith(("#EXT-X-DISCONTINUITY-SEQUENCE", "#EXT-X-ENDLIST")):
            pass                                            # re-derived on output
        elif ln.startswith(HEADER_TAGS):
            header.append(ln)
        elif ln.startswith(AD_START) and "CONT" not in ln:
            in_ad = True
            d = re.search(r"(?:DURATION=|CUE-OUT:)([\d.]+)", ln)
            ad_left = float(d.group(1)) if d else None
        elif ln.startswith("#EXT-X-CUE-IN"):
            in_ad, ad_left = False, None
        elif ln.startswith("#EXT-X-CUE"):                   # CUE-OUT-CONT etc.
            pass
        elif ln.startswith("#EXT-X-DATERANGE"):
            did = (re.search(r'ID="([^"]*)"', ln) or [None, None])[1]
            if did in ad_ids and ("END-DATE" in ln or "SCTE35-IN" in ln):
                in_ad, ad_left = False, None              # the ad break this id opened is over
            elif _AD_DATERANGE.search(ln) and "SCTE35-IN" not in ln:
                in_ad = True
                ad_ids.add(did)
                d = re.search(r"(?<![-\w])DURATION=([\d.]+)", ln)
                ad_left = float(d.group(1)) if d else ad_left
        elif ln.startswith("#EXT-X-KEY"):
            key = attr_abs(ln)
        elif ln.startswith("#EXT-X-MAP"):
            mp = attr_abs(ln)
        elif ln.startswith("#"):
            pending.append(ln)
        else:
            url = absu(ln)
            title_ad = any(t.startswith("#EXTINF") and re.search(r",\s*(?:ad|advert|amazon|preroll)\b", t, re.I)
                           for t in pending)
            dur = next((float(m.group(1)) for t in pending if (m := re.match(r"#EXTINF:([\d.]+)", t))), 0.0)
            segs.append(dict(url=url, tags=pending, key=key, map=mp, dur=dur, seq=seq0 + len(segs),
                             ad=in_ad or title_ad or ab.is_ad(url)))
            pending = []
            if in_ad and ad_left is not None:             # declared-length break: count it down
                ad_left -= dur
                if ad_left <= 0.05:
                    in_ad, ad_left = False, None

    out = list(header)
    kept = [sg for sg in segs if not (sg["ad"] and ab.enabled)]
    removed = len(segs) - len(kept)
    removed_secs = sum(sg["dur"] for sg in segs if sg["ad"] and ab.enabled)
    if seqmap is not None and kept:
        numbers = [seqmap.number(urllib.parse.urlsplit(sg["url"]).path or sg["url"]) for sg in kept]
        first = numbers[0]
    else:
        first = kept[0]["seq"] if kept else seq0
    out.append(f"#EXT-X-MEDIA-SEQUENCE:{first}")
    last_key = last_map = None
    prev = None
    for sg in kept:
        tags = [t for t in sg["tags"] if t != "#EXT-X-DISCONTINUITY"]
        cut = prev is not None and sg["seq"] != prev["seq"] + 1          # ad removed between
        if "#EXT-X-DISCONTINUITY" in sg["tags"] or cut:
            out.append("#EXT-X-DISCONTINUITY")                            # decoder must reset here
        if sg["key"] != last_key and sg["key"]:
            out.append(sg["key"])
        if sg["map"] != last_map and sg["map"]:
            out.append(sg["map"])
        last_key, last_map = sg["key"], sg["map"]
        out += tags
        out.append(sg["url"])
        prev = sg
    if "#EXT-X-ENDLIST" in text:
        out.append("#EXT-X-ENDLIST")
    ads = [sg for sg in segs if sg["ad"] and ab.enabled]
    return HLSResult("\n".join(out) + "\n", removed, removed_secs,
                     removed_urls=tuple(sg["url"] for sg in ads), removed_durs=tuple(sg["dur"] for sg in ads))


# ----------------------------------------------------------- SponsorBlock ---
SB_API = "https://sponsor.ajay.app/api/skipSegments/"
SB_CATEGORIES = ("sponsor", "selfpromo", "interaction")
_YT_ID = re.compile(r"(?:youtube(?:-nocookie)?\.com/(?:watch\?(?:.*&)?v=|embed/|shorts/|live/|v/)|youtu\.be/)"
                    r"([A-Za-z0-9_-]{11})")


def youtube_id(url: str) -> str | None:
    m = _YT_ID.search(url or "")
    return m.group(1) if m else None


def sponsor_segments(video_id: str, categories=SB_CATEGORIES, timeout: float = 6.0,
                     fetch=None) -> list[tuple[float, float, str]]:
    """[(start, end, category)].  Sends only sha256(id)[:4]; matching is local."""
    prefix = hashlib.sha256(video_id.encode()).hexdigest()[:4]
    url = SB_API + prefix + "?" + urllib.parse.urlencode({"categories": json.dumps(list(categories))})
    if fetch is None:
        def fetch(u):
            req = urllib.request.Request(u, headers={"User-Agent": "lumen-player"})
            try:
                with urllib.request.urlopen(req, timeout=timeout) as r:
                    return r.read().decode()
            except urllib.error.HTTPError as e:
                if e.code == 404:          # no segments for any id with this prefix
                    return "[]"
                raise
    data = json.loads(fetch(url) or "[]")
    for entry in data:
        if entry.get("videoID") == video_id:
            return sorted((float(s["segment"][0]), float(s["segment"][1]), s.get("category", "sponsor"))
                          for s in entry.get("segments", []) if s.get("actionType", "skip") == "skip")
    return []


# -------------------------------------------------------------- recordings ---
_AD_CHAPTER = re.compile(r"\b(ad|ads|advert|advertisement|commercials?|sponsor(?:ed)?|promo)\b", re.I)


def recording_ad_ranges(path: str, chapters=(), fps: float | None = None) -> list[tuple[float, float, str]]:
    """Commercial breaks from comskip sidecars (.edl / .txt) or chapter titles."""
    out = []
    stem = os.path.splitext(path)[0]
    try:
        with open(stem + ".edl") as f:
            for ln in f:
                p = ln.split()
                if len(p) >= 2:
                    kind = int(float(p[2])) if len(p) > 2 else 0
                    if kind in (0, 3):             # 0 = cut, 3 = commercial break
                        out.append((float(p[0]), float(p[1]), "commercial"))
    except (OSError, ValueError):
        pass
    if not out:
        try:
            with open(stem + ".txt") as f:
                txt = f.read()
            if "FILE PROCESSING COMPLETE" in txt:   # comskip frame-number format
                m = re.search(r"at\s+(\d+)\s+frames", txt)
                rate = fps or 29.97
                for a, b in re.findall(r"^(\d+)\s+(\d+)\s*$", txt, re.M):
                    if not m or int(b) > int(a):
                        out.append((int(a) / rate, int(b) / rate, "commercial"))
        except OSError:
            pass
    for c in chapters:
        if _AD_CHAPTER.search(c.title or "") and c.end > c.start:
            out.append((c.start, c.end, "ad chapter"))
    return sorted(out)
