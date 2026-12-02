package app.lumen.core

import org.junit.jupiter.api.Assumptions.assumeTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import java.io.File
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

/** Fixtures come from the desktop suite: tests/make_samples.py, make_embedded.py, web_fixture.py. */
private val SAMPLES = File(System.getProperty("lumen.samples") ?: "../../tests/samples")
private fun sample(p: String) = File(SAMPLES, p).also { assumeTrue(it.exists(), "fixture $p missing – run the desktop test suite once") }

class CarverTest {
    @TempDir lateinit var cache: File

    private fun bytesOf(e: Embedded) = Carver.Bytes.of(e.path).use { it.slice(e.offset, e.length.toInt()) }

    @Test fun blobHasNineContainersByteExact() {
        val found = Carver.scan(sample("embedded/blob.bin").path, cache)
        assertEquals(listOf("asf", "avi", "flv", "matroska", "mp4", "mp4", "mpegps", "mpegts", "ogg"), found.map { it.container }.sorted())
        val originals = listOf("h264_aac.mp4", "av1_svt.mkv", "mpeg4_mp3.avi", "flv1.flv", "mpeg2_ac3.ts", "theora.ogv",
            "wmv2.wmv", "mpeg2.mpg", "prores_hq.mov").map { sample(it).readBytes() }
        for (e in found) assertTrue(originals.any { it.contentEquals(bytesOf(e)) }, "slice ${e.label} is not byte-identical to its original")
    }

    @ParameterizedTest
    @CsvSource("embedded/slides.pptx,mp4,h264_aac.mp4", "embedded/report.docx,matroska,av1_svt.mkv",
        "embedded/bundle.zip,matroska,vp9_opus.webm", "embedded/with_attachment.mkv,matroska,vp8_vorbis.webm")
    fun containersInDocuments(fixture: String, kind: String, original: String) {
        val found = Carver.scan(sample(fixture).path, cache)
        assertEquals(listOf(kind), found.map { it.container })
        assertTrue(sample(original).readBytes().contentEquals(bytesOf(found[0])))
    }

    @Test fun storedZipMemberPlaysInPlace() {
        val e = Carver.scan(sample("embedded/slides.pptx").path, cache).single()
        assertEquals(sample("embedded/slides.pptx").path, e.path)          // zero-copy: points into the pptx
        assertTrue(e.mpvUrl().startsWith("lavf://subfile,,start,${e.offset},end,${e.offset + e.length},,:"))
    }

    @Test fun pdfStreamsAndAttachments() {
        val found = Carver.scan(sample("embedded/brochure.pdf").path, cache)
        assertEquals(listOf("matroska", "mp4"), found.map { it.container }.sorted())
        assertTrue(found.any { "attached file" in it.where })
    }

    @Test fun noFalsePositivesInPlainMedia() {
        val plain = SAMPLES.listFiles { f -> f.isFile && !f.name.startsWith("_") }.orEmpty()
        assumeTrue(plain.size >= 20)
        for (f in plain) assertEquals(emptyList(), Carver.scan(f.path, cache).map { it.label }, "false positive in ${f.name}")
    }
}

class HlsTest {
    private val ab = AdBlock()
    private val segs = { t: String -> t.lines().filter { it.isNotEmpty() && !it.startsWith("#") }.map { it.substringAfterLast('/') } }

    @Test fun vodRemovesAllThreeAdKinds() {
        val r = Hls.filter(sample("web/hls/vod.m3u8").readText(), "http://127.0.0.1:1/hls/vod.m3u8", ab)
        assertEquals((0..5).map { "content$it.ts" }, segs(r.text))
        assertEquals(3, r.removed); assertEquals(6.0, r.removedSecs, 1e-9)
        assertTrue("#EXT-X-ENDLIST" in r.text && r.text.split("#EXT-X-DISCONTINUITY").size - 1 >= 3)
        assertTrue(r.text.lines().filter { it.endsWith(".ts") }.all { it.startsWith("http://127.0.0.1:1/hls/") })
    }

    @Test fun disabledKeepsEverything() {
        val r = Hls.filter(sample("web/hls/vod.m3u8").readText(), "http://h/x.m3u8", AdBlock(enabled = false))
        assertEquals(0, r.removed); assertEquals(9, segs(r.text).size)
    }

    @Test fun stickyKeyAndMapSurvive() {
        val pl = listOf("#EXTM3U", "#EXT-X-TARGETDURATION:2", "#EXT-X-MEDIA-SEQUENCE:7", "#EXT-X-MAP:URI=\"init.mp4\"",
            "#EXT-X-KEY:METHOD=AES-128,URI=\"k1\"", "#EXTINF:2,", "c1.m4s", "#EXT-X-CUE-OUT:2",
            "#EXT-X-KEY:METHOD=AES-128,URI=\"adkey\"", "#EXTINF:2,", "ad.m4s", "#EXT-X-CUE-IN",
            "#EXT-X-KEY:METHOD=AES-128,URI=\"k2\"", "#EXTINF:2,", "c2.m4s", "#EXT-X-ENDLIST").joinToString("\n")
        val out = Hls.filter(pl, "https://h/x/p.m3u8", ab).text
        assertFalse("adkey" in out || "ad.m4s" in out)
        assertTrue("URI=\"https://h/x/k2\"" in out.substringAfter("c1.m4s"))
        assertTrue(out.indexOf("init.mp4") < out.indexOf("c1.m4s") && "#EXT-X-MEDIA-SEQUENCE:7" in out)
    }

    @Test fun breakEndsByDeclaredDuration() {
        val pl = listOf("#EXTM3U", "#EXT-X-TARGETDURATION:2", "#EXTINF:2,", "c0.ts", "#EXT-X-CUE-OUT:DURATION=4",
            "#EXTINF:2,", "a0.ts", "#EXTINF:2,", "a1.ts", "#EXTINF:2,", "c1.ts", "#EXTINF:2,", "c2.ts", "#EXT-X-ENDLIST").joinToString("\n")
        assertEquals(listOf("c0.ts", "c1.ts", "c2.ts"), segs(Hls.filter(pl, "https://h/p.m3u8", ab).text))
    }

    @Test fun liveSequenceNumbersStayCoherent() {
        val live = listOf("content0.ts" to false, "content1.ts" to false, "ad0.ts" to true, "ad1.ts" to true,
            "content2.ts" to false, "content3.ts" to false, "content4.ts" to false, "content5.ts" to false)
        val sm = SeqMap(); val seen = HashMap<String, Long>()
        for (call in 0 until 6) {
            val i = minOf(call, live.size - 3)
            val lines = mutableListOf("#EXTM3U", "#EXT-X-TARGETDURATION:2", "#EXT-X-MEDIA-SEQUENCE:$i")
            var inAd = false
            for ((name, ad) in live.subList(i, i + 3)) {
                if (ad && !inAd) lines += listOf("#EXT-X-CUE-OUT:DURATION=4.0", "#EXT-X-DISCONTINUITY")
                if (inAd && !ad) lines += listOf("#EXT-X-CUE-IN", "#EXT-X-DISCONTINUITY")
                inAd = ad; lines += listOf("#EXTINF:2.000,", name)
            }
            val out = Hls.filter(lines.joinToString("\n"), "http://h/hls/live.m3u8", ab, sm).text
            val first = out.lines().first { it.startsWith("#EXT-X-MEDIA-SEQUENCE") }.substringAfter(':').toLong()
            val names = segs(out)
            assertFalse(names.any { it.startsWith("ad") })
            names.forEachIndexed { k, n -> assertEquals(first + k, seen.getOrPut(n) { first + k }, "segment $n renumbered") }
        }
        assertEquals((0L until seen.size).toList(), seen.values.sorted())
    }

    @Test fun masterVariantsRewritten() {
        val r = Hls.filter(sample("web/hls/master.m3u8").readText(), "http://h/hls/master.m3u8", ab, rewriteVariant = { "proxy:$it" })
        assertTrue(r.master && "proxy:http://h/hls/vod.m3u8" in r.text)
    }
}

class AdBlockTest {
    @ParameterizedTest
    @CsvSource("https://pubads.g.doubleclick.net/gampad/ads?sz=640x480,true", "https://imasdk.googleapis.com/js/sdkloader/ima3.js,true",
        "https://cdn.example.com/vast/preroll.xml,true", "https://example.com/ads/clip.mp4,true",
        "https://video.example.com/uploads/movie.mp4,false", "https://example.com/headset-review.mp4,false",
        "https://cdn.example.com/hls/content3.ts,false")
    fun urlFilter(url: String, ad: Boolean) = assertEquals(ad, AdBlock().isAd(url))

    @Test fun filterListParsing() = assertEquals(setOf("ads.example.com", "track.example.net", "bad.example.io"),
        AdBlock.parseFilterList("! c\n||ads.example.com^\n||track.example.net^\$third-party\n||example.org/path^\n0.0.0.0 bad.example.io\nexample.com##.banner\n"))
}

class SkipsTest {
    @Test fun youtubeIds() {
        for (u in listOf("https://www.youtube.com/watch?v=dQw4w9WgXcQ&t=1", "https://youtu.be/dQw4w9WgXcQ",
            "https://www.youtube.com/shorts/dQw4w9WgXcQ", "https://www.youtube-nocookie.com/embed/dQw4w9WgXcQ"))
            assertEquals("dQw4w9WgXcQ", SponsorBlock.youtubeId(u))
        assertNull(SponsorBlock.youtubeId("https://vimeo.com/1"))
    }

    @Test fun sponsorBlockPrivacyAndMatching() {
        val id = "abcdefghijk"
        val url = SponsorBlock.requestUrl(id)
        assertFalse(id in url); assertTrue(SponsorBlock.prefix(id) in url)
        val body = """[{"videoID":"zzzzzzzzzzz","segments":[{"segment":[1,2],"category":"sponsor"}]},
            {"videoID":"$id","segments":[{"segment":[30.5,61.0],"category":"sponsor","actionType":"skip"},
            {"segment":[5,9],"category":"selfpromo","actionType":"skip"},{"segment":[70,70],"category":"poi_highlight","actionType":"poi"}]}]"""
        assertEquals(listOf(SkipRange(5.0, 9.0, "selfpromo"), SkipRange(30.5, 61.0, "sponsor")), SponsorBlock.parse(id, body))
    }

    @Test fun sponsorBlockLive() {
        val r = runCatching { SponsorBlock.fetch("dQw4w9WgXcQ", 8000) }
        assumeTrue(r.isSuccess, "SponsorBlock unreachable")
    }

    @Test fun comskipAndChapters(@TempDir d: File) {
        File(d, "show.edl").writeText("0.00\t95.50\t3\n1200.0\t1380.0\t3\n1500.0\t1510.0\t1\n")
        val r = Recordings.adRanges(File(d, "show.ts").path, listOf(Recordings.Chapter(400.0, 460.0, "Commercial Break"), Recordings.Chapter(0.0, 400.0, "Act 1")))
        assertEquals(listOf(SkipRange(0.0, 95.5, "commercial"), SkipRange(400.0, 460.0, "ad chapter"), SkipRange(1200.0, 1380.0, "commercial")), r)
    }

    @Test fun skipperRespectsDeliberateSeeks() {
        val s = Skipper(listOf(SkipRange(2.0, 5.0, "commercial")))
        assertNull(s.onPosition(1.5)); assertNotNull(s.onPosition(2.05))      // ran into it: skip
        s.reset(); s.onPosition(8.0)
        assertNull(s.onPosition(3.0))                                          // seeked into the middle: respect
    }
}

class RankingTest {
    private val tracks = listOf(
        Track(1, "video", "h264", width = 1280, height = 720, fps = 30.0),
        Track(2, "video", "h264", width = 1920, height = 1080, fps = 60.0),
        Track(1, "audio", "aac", "eng", "Stereo", default = true, channels = 1, bitrate = 128000),
        Track(2, "audio", "ac3", "eng", "Surround", channels = 6, bitrate = 448000),
        Track(3, "audio", "opus", "eng", "Director Commentary", channels = 1, commentary = true),
        Track(4, "audio", "flac", "jpn", "Japanese Lossless", channels = 6),
        Track(1, "sub", "subrip", "eng"), Track(2, "sub", "ass", "eng", "Forced", forced = true), Track(3, "sub", "subrip", "spa"),
    )

    @Test fun picksLikeTheDesktopTracer() {
        val s = Ranking.select(tracks, "eng")
        assertEquals(2, s.bestVideo!!.id)                              // 1080p60 beats 720p30
        assertEquals("Surround", s.bestAudio!!.title)
        assertTrue(s.audio.first { it.track.commentary }.score < s.audio[0].score)
        assertTrue(s.bestSub!!.forced)
        assertEquals("Japanese Lossless", Ranking.select(tracks, "jpn").bestAudio!!.title)
        assertEquals(listOf("1080p", "60fps", "H264", "5.1"), s.badges)
    }

    @Test fun hdrAndBitDepthCount() {
        val hdr = Track(1, "video", "hevc", width = 3840, height = 2160, fps = 24.0, pixelFormat = "yuv420p10", gamma = "pq")
        assertEquals("HDR10", hdr.hdr); assertEquals(10, hdr.bitDepth)
        assertEquals(listOf("4K", "HDR10", "10-bit", "HEVC"), Ranking.badges(hdr, null))
    }
}

class GovernorTest {
    @Test fun stepsDownOnDropsAndRecoversAfterBurn() {
        val g = Governor(0); var t = 1000.0
        assertNull(g.step(0, 5.0, 16.7, true, t)); t += 3
        assertEquals(1, g.step(5, 5.0, 16.7, true, t)); t += 3
        assertEquals(2, g.step(5, 15.5, 16.7, true, t))                    // 93 % of budget
        repeat(20) { t += 1; assertNull(g.step(5, 3.0, 16.7, true, t)) }  // tier 1 burned for 60 s
        t += 60
        assertEquals(1, g.step(5, 3.0, 16.7, true, t))
    }

    @Test fun manualLock() {
        val g = Governor(); g.manual(3)
        assertEquals("Zero-copy", g.name); assertNull(g.step(100, 30.0, 16.7, true, 1e6))
    }
}

class JsonTest {
    @Test fun parses() {
        val v = Json.parse("""{"a":[1,2.5,-3e2],"b":"x\"yé","c":true,"d":null,"e":{}}""") as Map<*, *>
        assertEquals(listOf(1.0, 2.5, -300.0), v["a"]); assertEquals("x\"yé", v["b"]); assertEquals(true, v["c"])
        assertTrue(v.containsKey("d") && v["d"] == null)
    }
}

class ScraperTest {
    private val root = File(SAMPLES, "web")

    /** Serve the desktop web fixture from disk (any host/port maps onto it). */
    private fun fake(url: String): Scraper.Fetched {
        val path = java.net.URI(url).path.trimStart('/')
        val f = File(root, path)
        if (!f.isFile || "doubleclick" in url || "/ads/" in url) throw java.io.IOException("404 $url")
        val ct = when (f.extension) { "html" -> "text/html"; "mp4" -> "video/mp4"; "webm" -> "video/webm"; "mkv" -> "video/x-matroska"; "m3u8" -> "application/vnd.apple.mpegurl"; else -> "application/octet-stream" }
        return Scraper.Fetched(url, ct, f.readBytes().copyOf(minOf(f.length().toInt(), 4096)))
    }

    @Test fun videoTagSkipsAds() {
        assumeTrue(root.isDirectory)
        val s = Scraper(AdBlock(), ::fake).resolve("http://127.0.0.1:9/page_video.html")
        assertEquals(listOf("http://127.0.0.1:9/media/h264_aac.mp4"), s.map { it.url })
    }

    @Test fun iframeJsonLdAndScript() {
        assumeTrue(root.isDirectory)
        val s = Scraper(AdBlock(), ::fake).resolve("http://127.0.0.1:9/page_iframe.html")
        assertTrue(s.any { it.url.endsWith("/media/h264_1080p60.mp4") && it.via == "iframe ▸ json-ld" })
        assertTrue(s.any { it.url.endsWith("/media/av1_svt.mkv") })
        assertFalse(s.any { "vast" in it.url || "doubleclick" in it.url })
    }

    @Test fun openGraphAndDirect() {
        assumeTrue(root.isDirectory)
        val sc = Scraper(AdBlock(), ::fake)
        assertEquals("og:video", sc.resolve("http://127.0.0.1:9/page_og.html").single().via)
        assertEquals("direct", sc.resolve("http://127.0.0.1:9/hls/vod.m3u8").single().via)
    }
}

class ProxyAndDownloadTest {
    private val web = File(SAMPLES, "web")
    private fun fileFor(url: String) = File(web, java.net.URI(url).path.trimStart('/'))
    private fun fakeText(url: String, h: Map<String, String>): Pair<String, String> {
        require("doubleclick" !in url && "/ad" !in java.net.URI(url).path) { "ad fetched: $url" }
        return url to fileFor(url).readText()
    }
    private val fetched = ArrayList<String>()
    private fun fakeStream(url: String, h: Map<String, String>): java.io.InputStream {
        fetched += url
        require("doubleclick" !in url) { "ad fetched: $url" }
        return fileFor(url).inputStream()
    }

    @Test fun proxyServesStrippedPlaylistsOverHttp() {
        assumeTrue(web.isDirectory)
        HlsProxy(AdBlock(), ::fakeText).use { p ->
            var told = 0
            p.onRemoved = { n, _ -> told += n }
            val master = java.net.URL(p.wrap("http://origin.test/hls/master.m3u8")).readText()
            val variant = master.lines().first { it.startsWith("http://127.0.0.1:${p.port}/") }   // variant routed via proxy
            val media = java.net.URL(variant).readText()
            assertEquals((0..5).map { "http://origin.test/hls/content$it.ts" }, media.lines().filter { it.endsWith(".ts") })
            java.net.URL(variant).readText()                                                       // reload: no double counting
            assertEquals(3, told); assertEquals(3, p.removed)
        }
    }

    @Test fun rawDownloadIsAdFreeAndByteExact() {
        assumeTrue(web.isDirectory)
        val out = java.io.ByteArrayOutputStream()
        val kind = RawDownloader(AdBlock(), ::fakeStream).download("http://origin.test/hls/master.m3u8", out)
        assertEquals("ts", kind)
        val expected = java.io.ByteArrayOutputStream().apply { for (i in 0..5) write(File(web, "hls/content$i.ts").readBytes()) }.toByteArray()
        assertTrue(expected.contentEquals(out.toByteArray()), "download is not the exact concatenation of content segments")
        assertFalse(fetched.any { "/ad" in it })
    }
}
