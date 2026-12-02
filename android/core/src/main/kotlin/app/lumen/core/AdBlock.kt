package app.lumen.core

import java.net.URI
import java.util.concurrent.atomic.AtomicInteger

/**
 * Ad / tracker URL filter (built-in host list + ad-server path patterns,
 * extendable with EasyList / hosts-format lists) and HLS ad-break stripping.
 * Pure JVM: shared by the Android app and its unit tests.
 */
class AdBlock(var enabled: Boolean = true, extraHosts: Collection<String> = emptyList()) {
    @Volatile var hosts: Set<String> = AD_HOSTS + extraHosts
    val blocked = AtomicInteger()

    fun hostBlocked(host: String?): Boolean {
        val parts = (host ?: return false).lowercase().trimEnd('.').split('.')
        for (i in 0 until parts.size - 1) if (parts.subList(i, parts.size).joinToString(".") in hosts) return true
        return false
    }

    fun isAd(url: String?): Boolean {
        if (!enabled || url.isNullOrEmpty()) return false
        val u = runCatching { URI(url.replace(" ", "%20")) }.getOrNull()
        val host = u?.host ?: Regex("^[a-z]+://([^/:?#]+)", RegexOption.IGNORE_CASE).find(url)?.groupValues?.get(1)
        val pathQ = (u?.rawPath ?: "") + (u?.rawQuery?.let { "?$it" } ?: "")
        val hit = hostBlocked(host) || AD_PATH.containsMatchIn(pathQ)
        if (hit) blocked.incrementAndGet()
        return hit
    }

    companion object {
        val AD_PATH = Regex(
            "(?:^|[/_.\\-?&=])(?:ads?|adserver|adservice|adsystem|advert(?:s|isement)?|vast|vmap|ima3|" +
                "preroll|pre-roll|midroll|mid-roll|postroll|adbreak|ad_break|adunit|ad-unit|sponsored)" +
                "(?:$|[/_.\\-?&=])", RegexOption.IGNORE_CASE)

        val AD_HOSTS: Set<String> = """
            doubleclick.net googlesyndication.com googleadservices.com googletagservices.com adservice.google.com
            pagead2.googlesyndication.com imasdk.googleapis.com securepubads.g.doubleclick.net pubads.g.doubleclick.net
            2mdn.net admob.com adnxs.com adnxs-simple.com adsrvr.org advertising.com amazon-adsystem.com
            aax.amazon-adsystem.com moatads.com moatpixel.com scorecardresearch.com taboola.com outbrain.com criteo.com
            criteo.net pubmatic.com rubiconproject.com openx.net openx.com spotxchange.com spotx.tv springserve.com
            fwmrm.net freewheel.tv innovid.com tremorhub.com tremorvideo.com teads.tv adform.net smartadserver.com
            yieldmo.com serving-sys.com flashtalking.com sizmek.com casalemedia.com indexww.com contextweb.com
            sharethrough.com triplelift.com 33across.com gumgum.com media.net lijit.com sovrn.com adcolony.com
            applovin.com unityads.unity3d.com vungle.com chartboost.com inmobi.com mopub.com ads.yahoo.com adtech.de
            yieldlab.net stickyadstv.com smaato.net bidswitch.net adsafeprotected.com doubleverify.com iasds01.com
            quantserve.com quantcount.com zedo.com adition.com adhese.com improvedigital.com district-m.net emxdgt.com
            sonobi.com undertone.com connatix.com aniview.com vidazoo.com primis.tech minutemedia-prebid.com
            videoamp.com jwpltx.com ad.doubleclick.net ads.twitter.com ads-twitter.com ads.linkedin.com
            analytics.tiktok.com ads.tiktok.com adsystem.com adserver.com adtechus.com advertserve.com adbrite.com
            adzerk.net kargo.com nativo.com revcontent.com mgid.com zergnet.com adblade.com ad-delivery.net
            adsmoloco.com unrulymedia.com ads.pubmatic.com ib.adnxs.com cdn.adnxs.com vast.adsrvr.org
            ads.stickyadstv.com mediavine.com ezoic.net adthrive.com adsterra.com propellerads.com popads.net
            popcash.net exoclick.com juicyads.com trafficjunky.net trafficjunky.com adskeeper.com yllix.com hilltopads.net
        """.trim().split(Regex("\\s+")).toSet()

        val FILTER_SOURCES = listOf(
            "https://easylist.to/easylist/easylist.txt",
            "https://pgl.yoyo.org/adservers/serverlist.php?hostformat=nohtml&showintro=0&mimetype=plaintext",
        )

        private val ABP = Regex("^\\|\\|([a-z0-9.\\-]+\\.[a-z]{2,})\\^(?:\\$[~a-z\\-]+(?:,[~a-z\\-=|.]+)*)?$", RegexOption.IGNORE_CASE)
        private val HOSTS_LINE = Regex("^(?:0\\.0\\.0\\.0|127\\.0\\.0\\.1)?\\s*([a-z0-9.\\-]+\\.[a-z]{2,})$", RegexOption.IGNORE_CASE)

        /** Domains from EasyList (`||domain^` without paths) or plain/hosts-file lists. */
        fun parseFilterList(text: String): Set<String> {
            val out = HashSet<String>()
            for (raw in text.lineSequence()) {
                val ln = raw.trim()
                if (ln.isEmpty() || ln[0] in "!#[") continue
                val abp = ABP.find(ln)
                if (abp != null) {
                    out += abp.groupValues[1].lowercase()
                    continue
                }
                val host = HOSTS_LINE.find(ln)
                if (host != null && '/' !in ln) out += host.groupValues[1].lowercase()
            }
            return out
        }
    }
}

/** Stable output sequence numbers for content segments across live reloads. */
class SeqMap {
    private val seq = LinkedHashMap<String, Long>()
    private var next = 0L

    @Synchronized fun number(key: String): Long {
        seq[key]?.let { return it }
        val n = next++
        seq[key] = n
        if (seq.size > 20000) {                         // long-running live stream: forget the oldest
            val keys = seq.keys.iterator()
            repeat(10000) { keys.next(); keys.remove() }
        }
        return n
    }
}

data class HlsResult(
    val text: String,
    val removed: Int = 0,
    val removedSecs: Double = 0.0,
    val master: Boolean = false,
    val removedUrls: List<String> = emptyList(),
    val removedDurs: List<Double> = emptyList(),
)

object Hls {
    private val ATTR_URI = Regex("URI=\"([^\"]+)\"")
    private val AD_DATERANGE = Regex("CLASS=\"[^\"]*(?:ad|interstitial|stitched)[^\"]*\"|SCTE35-OUT|X-AD-", RegexOption.IGNORE_CASE)
    private val HEADER_TAGS = listOf("#EXTM3U", "#EXT-X-VERSION", "#EXT-X-TARGETDURATION", "#EXT-X-PLAYLIST-TYPE",
        "#EXT-X-INDEPENDENT-SEGMENTS", "#EXT-X-START", "#EXT-X-ALLOW-CACHE", "#EXT-X-SERVER-CONTROL", "#EXT-X-PART-INF")
    private val AD_START = listOf("#EXT-X-CUE-OUT", "#EXT-X-SCTE35", "#EXT-OATCLS-SCTE35", "#EXT-X-SPLICEPOINT-SCTE35")
    private val TITLE_AD = Regex(",\\s*(?:ad|advert|amazon|preroll)\\b", RegexOption.IGNORE_CASE)

    fun resolve(base: String, u: String): String = runCatching { URI(base).resolve(URI(u.replace(" ", "%20"))).toString() }.getOrDefault(u)

    private class Seg(val url: String, val tags: List<String>, val key: String?, val map: String?,
                      val dur: Double, val seq: Long, val ad: Boolean)

    /**
     * Strip ad breaks from a media playlist (making every URI absolute), or route a
     * master playlist's variants through [rewriteVariant].
     */
    fun filter(text: String, base: String, ab: AdBlock, seqMap: SeqMap? = null,
               rewriteVariant: (String) -> String = { it }): HlsResult {
        val lines = text.lines().map { it.trim() }
        val absAttr = { ln: String, f: (String) -> String -> ATTR_URI.replace(ln) { "URI=\"${f(resolve(base, it.groupValues[1]))}\"" } }

        if (lines.any { it.startsWith("#EXT-X-STREAM-INF") }) {                       // master playlist
            val out = ArrayList<String>()
            var variantNext = false
            for (ln in lines) when {
                ln.startsWith("#EXT-X-STREAM-INF") -> { variantNext = true; out += ln }
                ln.startsWith("#EXT-X-MEDIA") || ln.startsWith("#EXT-X-I-FRAME-STREAM-INF") -> out += absAttr(ln, rewriteVariant)
                ln.isNotEmpty() && !ln.startsWith("#") && variantNext -> { out += rewriteVariant(resolve(base, ln)); variantNext = false }
                else -> out += ln
            }
            return HlsResult(out.joinToString("\n") + "\n", master = true)
        }

        val header = ArrayList<String>()
        val segs = ArrayList<Seg>()
        var seq0 = 0L
        var inAd = false
        var adLeft: Double? = null
        val adIds = HashSet<String?>()
        var key: String? = null
        var map: String? = null
        var pending = ArrayList<String>()
        for (ln in lines) {
            if (ln.isEmpty()) continue
            when {
                ln.startsWith("#EXT-X-MEDIA-SEQUENCE:") -> seq0 = ln.substringAfter(':').trim().toLongOrNull() ?: 0
                ln.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE") || ln.startsWith("#EXT-X-ENDLIST") -> Unit
                HEADER_TAGS.any { ln.startsWith(it) } -> header += ln
                AD_START.any { ln.startsWith(it) } && "CONT" !in ln -> {
                    inAd = true
                    adLeft = Regex("(?:DURATION=|CUE-OUT:)([\\d.]+)").find(ln)?.groupValues?.get(1)?.toDoubleOrNull()
                }
                ln.startsWith("#EXT-X-CUE-IN") -> { inAd = false; adLeft = null }
                ln.startsWith("#EXT-X-CUE") -> Unit
                ln.startsWith("#EXT-X-DATERANGE") -> {
                    val id = Regex("ID=\"([^\"]*)\"").find(ln)?.groupValues?.get(1)
                    if (id in adIds && ("END-DATE" in ln || "SCTE35-IN" in ln)) { inAd = false; adLeft = null }
                    else if (AD_DATERANGE.containsMatchIn(ln) && "SCTE35-IN" !in ln) {
                        inAd = true
                        adIds += id
                        Regex("(?<![-\\w])DURATION=([\\d.]+)").find(ln)?.groupValues?.get(1)?.toDoubleOrNull()?.let { adLeft = it }
                    }
                }
                ln.startsWith("#EXT-X-KEY") -> key = absAttr(ln) { it }
                ln.startsWith("#EXT-X-MAP") -> map = absAttr(ln) { it }
                ln.startsWith("#") -> pending += ln
                else -> {
                    val url = resolve(base, ln)
                    val titleAd = pending.any { it.startsWith("#EXTINF") && TITLE_AD.containsMatchIn(it) }
                    val dur = pending.firstNotNullOfOrNull { Regex("#EXTINF:([\\d.]+)").find(it)?.groupValues?.get(1)?.toDoubleOrNull() } ?: 0.0
                    segs += Seg(url, pending, key, map, dur, seq0 + segs.size, inAd || titleAd || ab.isAd(url))
                    pending = ArrayList()
                    if (inAd && adLeft != null) {                       // declared-length break: count it down
                        adLeft = adLeft!! - dur
                        if (adLeft!! <= 0.05) { inAd = false; adLeft = null }
                    }
                }
            }
        }
        val ads = if (ab.enabled) segs.filter { it.ad } else emptyList()
        val kept = if (ab.enabled) segs.filter { !it.ad } else segs
        val first = if (seqMap != null && kept.isNotEmpty()) {
            kept.map { seqMap.number(runCatching { URI(it.url).path }.getOrNull() ?: it.url) }.first()
        } else kept.firstOrNull()?.seq ?: seq0
        val out = ArrayList(header)
        out += "#EXT-X-MEDIA-SEQUENCE:$first"
        var lastKey: String? = null
        var lastMap: String? = null
        var prev: Seg? = null
        for (sg in kept) {
            val cut = prev != null && sg.seq != prev.seq + 1
            if ("#EXT-X-DISCONTINUITY" in sg.tags || cut) out += "#EXT-X-DISCONTINUITY"   // decoder must reset
            if (sg.key != lastKey && sg.key != null) out += sg.key
            if (sg.map != lastMap && sg.map != null) out += sg.map
            lastKey = sg.key; lastMap = sg.map
            out += sg.tags.filter { it != "#EXT-X-DISCONTINUITY" }
            out += sg.url
            prev = sg
        }
        if ("#EXT-X-ENDLIST" in text) out += "#EXT-X-ENDLIST"
        return HlsResult(out.joinToString("\n") + "\n", ads.size, ads.sumOf { it.dur },
            removedUrls = ads.map { it.url }, removedDurs = ads.map { it.dur })
    }
}
