"""Resolver (embedded web video) + ad blocking tests, against a local server."""
from __future__ import annotations

import os
import sys
import time

import pytest

HERE = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, os.path.join(HERE, ".."))
sys.path.insert(0, HERE)
from lumen.adblock import (AdBlock, SeqMap, filter_hls, recording_ad_ranges,  # noqa: E402
                           sponsor_segments, youtube_id)
from lumen.hlsproxy import HLSProxy  # noqa: E402
from lumen.probe import Chapter  # noqa: E402
from lumen.resolve import resolve  # noqa: E402


@pytest.fixture(scope="module")
def web():
    from make_samples import build
    build(os.path.join(HERE, "samples"))
    from web_fixture import Fixture
    fx = Fixture()
    yield fx
    fx.close()


@pytest.fixture
def ab():
    return AdBlock(enabled=True)


# ----------------------------------------------------------- URL filter ---
@pytest.mark.parametrize("url,ad", [
    ("https://pubads.g.doubleclick.net/gampad/ads?sz=640x480", True),
    ("https://imasdk.googleapis.com/js/sdkloader/ima3.js", True),
    ("https://cdn.example.com/vast/preroll.xml", True),
    ("https://example.com/ads/clip.mp4", True),
    ("https://video.example.com/uploads/movie.mp4", False),     # "uploads" is not "ads"
    ("https://example.com/headset-review.mp4", False),
    ("https://cdn.example.com/hls/content3.ts", False),
])
def test_url_filter(ab, url, ad):
    assert ab.is_ad(url) is ad


def test_filter_list_parsing():
    txt = "! comment\n||ads.example.com^\n||track.example.net^$third-party\n||example.org/path^\n" \
          "0.0.0.0 bad.example.io\nexample.com##.banner\n"
    assert AdBlock.parse_filter_list(txt) == {"ads.example.com", "track.example.net", "bad.example.io"}


# ------------------------------------------------------------- resolver ---
def test_resolve_video_tag_skips_ads(web, ab):
    srcs = resolve(web.url("page_video.html"), ab)
    assert srcs and srcs[0].url.endswith("media/h264_aac.mp4")
    assert all("doubleclick" not in s.url and "/ads/" not in s.url for s in srcs)
    assert not any("/ads/" in p for p in web.log), "ad URL was fetched"


def test_resolve_opengraph(web, ab):
    srcs = resolve(web.url("page_og.html"), ab)
    assert srcs[0].url.endswith("vp9_opus.webm") and srcs[0].info.video[0].codec == "vp9"


def test_resolve_iframe_jsonld_and_script(web, ab):
    srcs = resolve(web.url("page_iframe.html"), ab)
    urls = [s.url for s in srcs]
    assert urls[0].endswith("h264_1080p60.mp4"), urls       # best quality first
    assert any(u.endswith("av1_svt.mkv") for u in urls)      # URL found inside <script>
    assert not any("vast" in u or "doubleclick" in u for u in urls)
    assert srcs[0].via.startswith("iframe")


def test_resolve_ranks_by_quality(web, ab):
    srcs = resolve(web.url("page_multi.html"), ab)
    assert [s.info.video[0].height for s in srcs] == [1080, 360]


def test_resolve_direct_and_manifest(web, ab):
    assert resolve(web.url("media/vp9_opus.webm"), ab)[0].via == "direct"
    assert resolve(web.url("hls/vod.m3u8"), ab)[0].via == "direct"


# ---------------------------------------------------------- HLS strip -----
def test_filter_vod_removes_all_three_ad_kinds(web, ab):
    with open(os.path.join(web.root, "hls", "vod.m3u8")) as f:
        res = filter_hls(f.read(), web.url("hls/vod.m3u8"), ab)
    segs = [ln for ln in res.text.splitlines() if ln and not ln.startswith("#")]
    assert [s.rsplit("/", 1)[1] for s in segs] == [f"content{i}.ts" for i in range(6)]
    assert res.removed == 3 and abs(res.removed_secs - 6.0) < 1e-6
    assert all(s.startswith("http://127.0.0.1") for s in segs)            # absolute, direct to origin
    assert res.text.count("#EXT-X-DISCONTINUITY") >= 3 and "#EXT-X-ENDLIST" in res.text


def test_filter_keeps_sticky_key_and_map(ab):
    pl = "\n".join(["#EXTM3U", "#EXT-X-TARGETDURATION:2", "#EXT-X-MEDIA-SEQUENCE:7",
                    '#EXT-X-MAP:URI="init.mp4"', '#EXT-X-KEY:METHOD=AES-128,URI="k1"', "#EXTINF:2,", "c1.m4s",
                    "#EXT-X-CUE-OUT:2", '#EXT-X-KEY:METHOD=AES-128,URI="adkey"', "#EXTINF:2,", "ad.m4s",
                    "#EXT-X-CUE-IN", '#EXT-X-KEY:METHOD=AES-128,URI="k2"', "#EXTINF:2,", "c2.m4s", "#EXT-X-ENDLIST"])
    out = filter_hls(pl, "https://h/x/p.m3u8", ab).text
    assert "adkey" not in out and "ad.m4s" not in out
    assert 'URI="https://h/x/k2"' in out.split("c1.m4s")[1]                # k2 applies to c2
    assert out.index("init.mp4") < out.index("c1.m4s")
    assert "#EXT-X-MEDIA-SEQUENCE:7" in out


def test_live_sequence_numbers_stay_coherent(web, ab):
    seq, seen = SeqMap(), {}
    for _ in range(6):
        import urllib.request
        text = urllib.request.urlopen(web.url("hls/live.m3u8")).read().decode()
        out = filter_hls(text, web.url("hls/live.m3u8"), ab, seq).text
        first = int(next(ln for ln in out.splitlines() if ln.startswith("#EXT-X-MEDIA-SEQUENCE")).split(":")[1])
        segs = [ln.rsplit("/", 1)[1] for ln in out.splitlines() if ln and not ln.startswith("#")]
        assert not any(s.startswith("ad") for s in segs)
        for k, s in enumerate(segs):                    # a segment keeps one number forever
            assert seen.setdefault(s, first + k) == first + k, (s, seen)
    assert sorted(seen.values()) == list(range(len(seen)))   # dense, no gaps where ads were


def test_mpv_plays_stripped_stream_without_fetching_ads(web, ab):
    import mpv
    proxy = HLSProxy(ab)
    m = mpv.MPV(vo="null", ao="null", keep_open="yes")
    try:
        web.log.clear()
        m.play(proxy.wrap(web.url("hls/master.m3u8")))
        end = time.monotonic() + 20
        while time.monotonic() < end and not m.duration:
            time.sleep(0.05)
        assert m.duration and abs(m.duration - 12.0) < 0.5, m.duration       # 6 × 2 s, ads gone
        m.wait_until_playing(timeout=10)
        m.speed = 8
        end = time.monotonic() + 20
        while time.monotonic() < end and not m.eof_reached:
            time.sleep(0.05)
        fetched = [p for p in web.log if p.endswith(".ts")]
        assert fetched and not any("/ad" in p for p in fetched), fetched
        assert proxy.stats["removed"] == 3
    finally:
        m.terminate()
        proxy.close()


# --------------------------------------------------------- SponsorBlock ---
def test_youtube_ids():
    for u in ("https://www.youtube.com/watch?v=dQw4w9WgXcQ&t=1", "https://youtu.be/dQw4w9WgXcQ",
              "https://www.youtube.com/shorts/dQw4w9WgXcQ", "https://www.youtube-nocookie.com/embed/dQw4w9WgXcQ"):
        assert youtube_id(u) == "dQw4w9WgXcQ"
    assert youtube_id("https://vimeo.com/123") is None


def test_sponsorblock_privacy_and_matching():
    import hashlib
    import json
    asked = []
    vid = "abcdefghijk"

    def fake(url):
        asked.append(url)
        return json.dumps([
            {"videoID": "zzzzzzzzzzz", "segments": [{"segment": [1, 2], "category": "sponsor"}]},
            {"videoID": vid, "segments": [{"segment": [30.5, 61.0], "category": "sponsor", "actionType": "skip"},
                                          {"segment": [5, 9], "category": "selfpromo", "actionType": "skip"},
                                          {"segment": [70, 70], "category": "poi_highlight", "actionType": "poi"}]}])
    segs = sponsor_segments(vid, fetch=fake)
    assert segs == [(5.0, 9.0, "selfpromo"), (30.5, 61.0, "sponsor")]
    assert vid not in asked[0] and hashlib.sha256(vid.encode()).hexdigest()[:4] in asked[0]


def test_sponsorblock_live_api():
    """Real request (skipped when offline)."""
    try:
        segs = sponsor_segments("dQw4w9WgXcQ", timeout=8)
    except Exception as e:
        pytest.skip(f"SponsorBlock unreachable: {e}")
    assert isinstance(segs, list)


# ----------------------------------------------------------- recordings ---
def test_comskip_edl_and_chapters(tmp_path):
    rec = tmp_path / "show.ts"
    rec.write_bytes(b"")
    (tmp_path / "show.edl").write_text("0.00\t95.50\t3\n1200.0\t1380.0\t3\n1500.0\t1510.0\t1\n")
    r = recording_ad_ranges(str(rec), [Chapter(400, 460, "Commercial Break"), Chapter(0, 400, "Act 1")])
    assert r == [(0.0, 95.5, "commercial"), (400, 460, "ad chapter"), (1200.0, 1380.0, "commercial")]


def test_ad_break_without_cue_in_ends_by_declared_duration(ab):
    pl = "\n".join(["#EXTM3U", "#EXT-X-TARGETDURATION:2", "#EXTINF:2,", "c0.ts",
                    "#EXT-X-CUE-OUT:DURATION=4", "#EXTINF:2,", "a0.ts", "#EXTINF:2,", "a1.ts",
                    "#EXTINF:2,", "c1.ts", "#EXTINF:2,", "c2.ts", "#EXT-X-ENDLIST"])
    segs = [ln for ln in filter_hls(pl, "https://h/p.m3u8", ab).text.splitlines() if ln and not ln[0] == "#"]
    assert [s.rsplit("/", 1)[1] for s in segs] == ["c0.ts", "c1.ts", "c2.ts"]


def test_disabled_adblock_keeps_everything(web):
    off = AdBlock(enabled=False)
    with open(os.path.join(web.root, "hls", "vod.m3u8")) as f:
        res = filter_hls(f.read(), web.url("hls/vod.m3u8"), off)
    assert res.removed == 0 and res.text.count(".ts") == 9
