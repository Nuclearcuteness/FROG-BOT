package app.lumen.core

import java.net.HttpURLConnection
import java.net.URI
import java.net.URL

/** A direct media URL found for a page or link. */
data class Source(
    val url: String,
    val via: String,
    val headers: Map<String, String> = emptyMap(),
    val title: String = "",
    val page: String = "",
) {
    val isHls get() = ".m3u8" in url.lowercase()
}

/**
 * Turns a page with an embedded player into direct media URLs: <video>/<source>,
 * OpenGraph/Twitter player tags, JSON-LD VideoObject, <iframe> embeds (followed one
 * level) and media URLs inside scripts.  Ad/tracker URLs are dropped throughout.
 */
class Scraper(private val ab: AdBlock, private val fetch: (String) -> Fetched = ::httpGet) {
    data class Fetched(val finalUrl: String, val contentType: String, val body: ByteArray)

    companion object {
        const val UA = "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0 Mobile Safari/537.36"
        private val MEDIA = Regex("https?:[^\\s\"'<>()\\\\]+?\\.(?:m3u8|mpd|mp4|m4v|webm|mov|mkv|ts|ogv|flv)(?:\\?[^\\s\"'<>\\\\]*)?", RegexOption.IGNORE_CASE)
        private val TAG = Regex("<(video|audio|source|meta|link|iframe|embed|title|script)\\b([^>]*)>", RegexOption.IGNORE_CASE)
        private val ATTR = Regex("([a-zA-Z_:\\-]+)\\s*=\\s*(\"([^\"]*)\"|'([^']*)'|([^\\s>]+))")
        private val SCRIPT = Regex("<script\\b[^>]*>(.*?)</script>", setOf(RegexOption.IGNORE_CASE, RegexOption.DOT_MATCHES_ALL))
        private val TITLE = Regex("<title[^>]*>(.*?)</title>", setOf(RegexOption.IGNORE_CASE, RegexOption.DOT_MATCHES_ALL))
        private val MEDIA_TYPES = listOf("video/", "audio/", "application/vnd.apple.mpegurl", "application/x-mpegurl",
            "application/dash+xml", "application/octet-stream")

        fun httpGet(url: String): Fetched {
            val c = URL(url).openConnection() as HttpURLConnection
            c.connectTimeout = 12000; c.readTimeout = 12000; c.instanceFollowRedirects = true
            c.setRequestProperty("User-Agent", UA); c.setRequestProperty("Accept", "*/*")
            try {
                val body = c.inputStream.use { it.readNBytes(4 shl 20) }
                return Fetched(c.url.toString(), (c.contentType ?: "").lowercase(), body)
            } finally { c.disconnect() }
        }

        fun unescape(s: String) = s.replace("&amp;", "&").replace("&quot;", "\"").replace("&#39;", "'").replace("&lt;", "<").replace("&gt;", ">")
    }

    private fun abs(base: String, u: String) = runCatching { URI(base).resolve(URI(unescape(u.trim()).replace(" ", "%20"))).toString() }.getOrDefault(u)

    fun isDirect(f: Fetched) = MEDIA_TYPES.any { f.contentType.startsWith(it) } ||
        String(f.body, 0, minOf(16, f.body.size), Charsets.ISO_8859_1).trimStart().startsWith("#EXTM3U") ||
        String(f.body, 0, minOf(512, f.body.size), Charsets.ISO_8859_1).contains("<MPD")

    fun resolve(url: String, depth: Int = 1): List<Source> {
        if (ab.isAd(url)) return emptyList()
        val f = fetch(url)
        if (isDirect(f)) return listOf(Source(f.finalUrl, "direct"))
        val html = String(f.body, Charsets.UTF_8)
        val base = f.finalUrl
        val found = ArrayList<Pair<String, String>>()
        val iframes = ArrayList<String>()
        var title = TITLE.find(html)?.groupValues?.get(1)?.trim().orEmpty()
        for (m in TAG.findAll(html)) {
            val tag = m.groupValues[1].lowercase()
            val a = ATTR.findAll(m.groupValues[2]).associate { it.groupValues[1].lowercase() to (it.groups[3]?.value ?: it.groups[4]?.value ?: it.groupValues[5]) }
            when (tag) {
                "video", "audio" -> a["src"]?.let { found += abs(base, it) to "<$tag>" }
                "source" -> a["src"]?.let { found += abs(base, it) to "<source>" }
                "meta" -> {
                    val prop = (a["property"] ?: a["name"] ?: "").lowercase()
                    if (prop in setOf("og:video", "og:video:url", "og:video:secure_url", "twitter:player:stream", "twitter:player:stream:url"))
                        a["content"]?.let { found += abs(base, it) to prop }
                    if (prop == "og:title" && a["content"] != null) title = a["content"]!!
                }
                "link" -> if (a["rel"]?.lowercase() == "video_src") a["href"]?.let { found += abs(base, it) to "video_src" }
                "iframe", "embed" -> a["src"]?.let { iframes += abs(base, it) }
            }
        }
        for (sm in SCRIPT.findAll(html)) {
            val js = sm.groupValues[1]
            runCatching { Json.parse(js.trim()) }.getOrNull()?.let { j ->
                for (o in (j as? List<*> ?: listOf(j))) {
                    val obj = o as? Map<*, *> ?: continue
                    (obj["contentUrl"] as? String)?.let { found += abs(base, it) to "json-ld" }
                    (obj["embedUrl"] as? String)?.let { iframes += abs(base, it) }
                }
            }
            MEDIA.findAll(js.replace("\\/", "/")).forEach { found += it.value to "script" }
        }
        val seen = HashSet<String>()
        val out = ArrayList<Source>()
        for ((u, via) in found) if (seen.add(u) && !ab.isAd(u)) out += Source(u, via, mapOf("Referer" to base), title, base)
        if (depth > 0) for (fr in iframes) {
            if (ab.isAd(fr) || !seen.add(fr)) continue
            runCatching { resolve(fr, depth - 1) }.getOrNull()?.forEach {
                out += it.copy(via = "iframe ▸ ${it.via}", title = it.title.ifEmpty { title })
            }
        }
        return out
    }
}
