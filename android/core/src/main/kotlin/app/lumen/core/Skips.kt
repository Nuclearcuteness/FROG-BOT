package app.lumen.core

import java.io.File
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder
import java.security.MessageDigest

data class SkipRange(val start: Double, val end: Double, val label: String)

/** SponsorBlock with the privacy-preserving hash-prefix API: only sha256(id)[:4] leaves the device. */
object SponsorBlock {
    const val API = "https://sponsor.ajay.app/api/skipSegments/"
    val CATEGORIES = listOf("sponsor", "selfpromo", "interaction")
    private val YT = Regex("(?:youtube(?:-nocookie)?\\.com/(?:watch\\?(?:.*&)?v=|embed/|shorts/|live/|v/)|youtu\\.be/)([A-Za-z0-9_-]{11})")

    fun youtubeId(url: String?): String? = url?.let { YT.find(it)?.groupValues?.get(1) }

    fun prefix(id: String) = MessageDigest.getInstance("SHA-256").digest(id.toByteArray()).joinToString("") { "%02x".format(it) }.take(4)

    fun requestUrl(id: String, categories: List<String> = CATEGORIES): String =
        API + prefix(id) + "?categories=" + URLEncoder.encode(categories.joinToString(",", "[", "]") { "\"$it\"" }, "UTF-8")

    /** Pick this video's segments out of the bucket response (matching is local). */
    fun parse(id: String, body: String): List<SkipRange> {
        val data = Json.parse(body) as? List<*> ?: return emptyList()
        val entry = data.firstOrNull { (it as? Map<*, *>)?.get("videoID") == id } as? Map<*, *> ?: return emptyList()
        return (entry["segments"] as? List<*>).orEmpty().mapNotNull { s ->
            val m = s as? Map<*, *> ?: return@mapNotNull null
            if ((m["actionType"] ?: "skip") != "skip") return@mapNotNull null
            val seg = m["segment"] as? List<*> ?: return@mapNotNull null
            SkipRange((seg[0] as Number).toDouble(), (seg[1] as Number).toDouble(), (m["category"] as? String) ?: "sponsor")
        }.sortedBy { it.start }
    }

    fun fetch(id: String, timeoutMs: Int = 6000): List<SkipRange> {
        val c = URL(requestUrl(id)).openConnection() as HttpURLConnection
        c.connectTimeout = timeoutMs; c.readTimeout = timeoutMs
        c.setRequestProperty("User-Agent", "lumen-player")
        return try {
            when (c.responseCode) {
                404 -> emptyList()                       // no segments for any id with this prefix
                200 -> parse(id, c.inputStream.bufferedReader().readText())
                else -> emptyList()
            }
        } finally { c.disconnect() }
    }
}

/** Commercial breaks from comskip sidecars (.edl / .txt) or ad-titled chapters. */
object Recordings {
    private val AD_CHAPTER = Regex("\\b(ad|ads|advert|advertisement|commercials?|sponsor(?:ed)?|promo)\\b", RegexOption.IGNORE_CASE)

    data class Chapter(val start: Double, val end: Double, val title: String)

    fun adRanges(path: String?, chapters: List<Chapter> = emptyList(), fps: Double? = null): List<SkipRange> {
        val out = ArrayList<SkipRange>()
        val stem = path?.substringBeforeLast('.')
        if (stem != null) {
            val edl = File("$stem.edl")
            if (edl.isFile) edl.forEachLine { ln ->
                val p = ln.trim().split(Regex("\\s+"))
                if (p.size >= 2) {
                    val kind = p.getOrNull(2)?.toDoubleOrNull()?.toInt() ?: 0
                    val a = p[0].toDoubleOrNull(); val b = p[1].toDoubleOrNull()
                    if (a != null && b != null && kind in setOf(0, 3)) out += SkipRange(a, b, "commercial")
                }
            }
            val txt = File("$stem.txt")
            if (out.isEmpty() && txt.isFile) {
                val t = txt.readText()
                if ("FILE PROCESSING COMPLETE" in t) {
                    val rate = fps ?: 29.97
                    Regex("^(\\d+)\\s+(\\d+)\\s*$", RegexOption.MULTILINE).findAll(t).forEach {
                        val a = it.groupValues[1].toLong(); val b = it.groupValues[2].toLong()
                        if (b > a) out += SkipRange(a / rate, b / rate, "commercial")
                    }
                }
            }
        }
        for (c in chapters) if (AD_CHAPTER.containsMatchIn(c.title) && c.end > c.start) out += SkipRange(c.start, c.end, "ad chapter")
        return out.sortedBy { it.start }
    }
}

/**
 * Decides when to skip: only when playback *runs into* a range, never when the
 * user deliberately seeks into the middle of one.
 */
class Skipper(var ranges: List<SkipRange> = emptyList()) {
    private var prev = 0.0

    /** Returns the range to skip for this position update, if any. */
    fun onPosition(p: Double): SkipRange? {
        val before = prev
        prev = p
        val hit = ranges.firstOrNull { p >= it.start && p < it.end - 0.2 && before <= it.start + 0.75 && p - before < 1.5 }
        if (hit != null) prev = hit.end
        return hit
    }

    fun reset() { prev = 0.0 }

    /** The user moved the playhead: remember where, without evaluating a skip. */
    fun jumped(p: Double) { prev = p }
}
