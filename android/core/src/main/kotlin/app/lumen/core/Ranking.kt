package app.lumen.core

import kotlin.math.ln
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt

/** A track as mpv's `track-list` describes it (demux-time facts, no decoding needed). */
data class Track(
    val id: Int,
    val type: String,                 // video | audio | sub
    val codec: String = "",
    val lang: String? = null,
    val title: String? = null,
    val default: Boolean = false,
    val forced: Boolean = false,
    val selected: Boolean = false,
    val albumArt: Boolean = false,
    val external: Boolean = false,
    val width: Int = 0,
    val height: Int = 0,
    val fps: Double = 0.0,
    val bitrate: Long = 0,
    val channels: Int = 0,
    val sampleRate: Int = 0,
    val profile: String? = null,
    val hearingImpaired: Boolean = false,
    val visualImpaired: Boolean = false,
    val commentary: Boolean = false,
    val pixelFormat: String? = null,  // from video-params once decoding starts
    val gamma: String? = null,        // pq | hlg | … (HDR)
) {
    val bitDepth: Int get() = pixelFormat?.let { Regex("p(\\d{2})").find(it)?.groupValues?.get(1)?.toIntOrNull() } ?: 8
    val hdr: String? get() = when {
        profile?.contains("Dolby Vision", true) == true -> "Dolby Vision"
        gamma == "pq" -> "HDR10"
        gamma == "hlg" -> "HLG"
        else -> null
    }

    val label: String get() = buildList {
        add(codec.uppercase())
        if (type == "video" && width > 0) { add("$width×$height"); if (fps > 0) add("${"%.3g".format(fps)}fps"); hdr?.let { add(it) } }
        if (type == "audio") { if (channels > 0) add(channelName(channels)); if (sampleRate > 0) add("${sampleRate / 1000.0}".removeSuffix(".0") + "kHz") }
        lang?.takeIf { it != "und" }?.let { add(it) }
        title?.let { add("“$it”") }
    }.joinToString(" · ")

    companion object {
        fun channelName(n: Int) = when (n) { 1 -> "mono"; 2 -> "stereo"; 6 -> "5.1"; 8 -> "7.1"; else -> "${n}ch" }
    }
}

data class Ranked(val track: Track, val score: Double, val reasons: List<String>)

data class Selection(val video: List<Ranked>, val audio: List<Ranked>, val subs: List<Ranked>, val badges: List<String>) {
    val bestVideo get() = video.firstOrNull()?.track
    val bestAudio get() = audio.firstOrNull()?.track
    val bestSub get() = subs.firstOrNull()?.takeIf { it.score > 0 }?.track
}

/** Stream ranking – same model as the desktop tracer (lumen/quality.py). */
object Ranking {
    private val EFF = mapOf("av1" to 2.0, "vvc" to 2.3, "hevc" to 1.6, "vp9" to 1.5, "h264" to 1.0, "vp8" to 0.8,
        "mpeg4" to 0.65, "vc1" to 0.8, "wmv3" to 0.7, "wmv2" to 0.5, "mpeg2video" to 0.5, "theora" to 0.6,
        "h263" to 0.45, "flv1" to 0.45, "mjpeg" to 0.25, "prores" to 0.3, "dnxhd" to 0.3, "ffv1" to 0.2, "rawvideo" to 0.05)
    private val AEFF = mapOf("opus" to 2.0, "aac" to 1.4, "eac3" to 1.3, "vorbis" to 1.4, "ac3" to 1.0, "dts" to 1.0,
        "mp3" to 1.0, "mp2" to 0.7, "wmav2" to 0.8)
    private val LOSSLESS_A = setOf("flac", "alac", "truehd", "mlp", "wavpack", "ape", "tta")
    private val LOSSLESS_V = setOf("ffv1", "huffyuv", "ffvhuff", "utvideo", "magicyuv", "rawvideo", "png", "qtrle")
    private val LANG = mapOf("en" to "eng", "english" to "eng", "ja" to "jpn", "es" to "spa", "fr" to "fra", "de" to "deu",
        "it" to "ita", "pt" to "por", "ru" to "rus", "zh" to "chi", "ko" to "kor")

    fun normLang(l: String?) = l?.lowercase()?.let { LANG[it] ?: it }
    private fun log2(x: Double) = ln(x) / ln(2.0)
    private fun losslessAudio(t: Track) = t.codec in LOSSLESS_A || t.codec.startsWith("pcm_") ||
        (t.codec == "dts" && t.profile?.contains("MA") == true)
    private fun objectAudio(t: Track): String? {
        val p = t.profile?.lowercase() ?: return null
        return when { "atmos" in p || (t.codec == "eac3" && "joc" in p) -> "Dolby Atmos"; "dts:x" in p || "dts-x" in p -> "DTS:X"; else -> null }
    }

    fun video(t: Track): Ranked {
        val r = ArrayList<String>(); var s = 0.0
        val px = t.width.toDouble() * t.height
        if (px <= 0) return Ranked(t, 0.0, listOf("unknown resolution"))
        val res = log2(px / (640 * 360) + 1) * 30; s += res; r += "${t.width}×${t.height} (+${res.roundToInt()})"
        val fps = min(if (t.fps > 0) t.fps else 24.0, 240.0)
        val fb = log2(max(fps, 1.0) / 24 + 1) * 12; s += fb; r += "${"%.3g".format(fps)} fps (+${fb.roundToInt()})"
        if (t.bitDepth > 8) { val b = min(t.bitDepth - 8, 4) * 4.0; s += b; r += "${t.bitDepth}-bit (+${b.toInt()})" }
        t.hdr?.let { h -> val b = if (h.startsWith("Dolby")) 22.0 else 15.0; s += b; r += "$h (+${b.toInt()})" }
        if (t.bitrate > 0) {
            val bpp = t.bitrate * (EFF[t.codec] ?: 0.8) / (px * fps)
            val b = (log2(bpp / 0.02 + 1) * 6).coerceIn(0.0, 20.0); s += b
            r += "${"%.1f".format(t.bitrate / 1e6)} Mb/s ${t.codec} (+${b.roundToInt()})"
        }
        if (t.codec in LOSSLESS_V) { s += 10; r += "lossless (+10)" }
        if (t.default) s += 0.5
        return Ranked(t, s, r)
    }

    fun audio(t: Track, preferLang: String?): Ranked {
        val r = ArrayList<String>(); var s = 0.0
        val lang = normLang(t.lang); val pl = normLang(preferLang)
        if (pl != null && lang == pl) { s += 100; r += "preferred language $lang (+100)" }
        else if (pl == null && t.default) { s += 50; r += "default track (+50)" }
        if (t.commentary || t.title?.contains("comment", true) == true) { s -= 60; r += "commentary (−60)" }
        if (t.visualImpaired || t.title?.contains("descriptive", true) == true) { s -= 40; r += "audio description (−40)" }
        val ch = if (t.channels > 0) t.channels else 2
        s += min(ch, 16) * 3.0; r += "${Track.channelName(ch)} (+${min(ch, 16) * 3})"
        objectAudio(t)?.let { s += 12; r += "$it (+12)" }
        if (losslessAudio(t)) { s += 15; r += "lossless (+15)" }
        else if (t.bitrate > 0) { val b = min(t.bitrate * (AEFF[t.codec] ?: 1.0) / ch / 16000, 10.0); s += b; r += "${t.bitrate / 1000} kb/s ${t.codec} (+${b.roundToInt()})" }
        if (t.sampleRate > 48000) { s += 2; r += "${t.sampleRate / 1000.0} kHz (+2)" }
        return Ranked(t, s, r)
    }

    /** Subtitles auto-enable only when forced, or translating foreign audio. */
    fun sub(t: Track, audioLang: String?, preferLang: String?): Ranked {
        val r = ArrayList<String>(); var s = 0.0
        val lang = normLang(t.lang); val al = normLang(audioLang); val pl = normLang(preferLang)
        if (t.forced && (lang == al || lang == null)) { s += 50; r += "forced for audio language (+50)" }
        if (pl != null && al != null && al != pl && lang == pl) { s += 40; r += "translates foreign audio (+40)" }
        if (s > 0) {
            if (t.codec !in setOf("hdmv_pgs_subtitle", "dvd_subtitle", "dvb_subtitle")) { s += 3; r += "text (+3)" }
            if (t.hearingImpaired) { s -= 2; r += "SDH (−2)" }
        } else r += "not needed"
        return Ranked(t, s, r)
    }

    fun select(tracks: List<Track>, preferLang: String?): Selection {
        val v = tracks.filter { it.type == "video" && !it.albumArt }.map(::video).sortedByDescending { it.score }
        val a = tracks.filter { it.type == "audio" }.map { audio(it, preferLang) }.sortedByDescending { it.score }
        val al = a.firstOrNull()?.track?.lang
        val s = tracks.filter { it.type == "sub" }.map { sub(it, al, preferLang) }.sortedByDescending { it.score }
        return Selection(v, a, s, badges(v.firstOrNull()?.track, a.firstOrNull()?.track))
    }

    fun badges(v: Track?, a: Track?): List<String> = buildList {
        if (v != null) {
            val w = v.width; val h = v.height
            add(when {
                w >= 7680 || h >= 4320 -> "8K"; w >= 3800 || h >= 2100 -> "4K"; w >= 2500 || h >= 1400 -> "1440p"
                w >= 1900 || h >= 1000 -> "1080p"; w >= 1270 || h >= 700 -> "720p"; h > 0 -> "${h}p"; else -> "?"
            })
            if (v.fps >= 47) add("${v.fps.roundToInt()}fps")
            v.hdr?.let { add(it) }
            if (v.bitDepth > 8) add("${v.bitDepth}-bit")
            if (v.codec.isNotEmpty()) add(v.codec.uppercase())
        }
        if (a != null) {
            objectAudio(a)?.let { add(it) }
            if (a.channels > 2) add(Track.channelName(a.channels))
            if (losslessAudio(a)) add("${a.codec.uppercase()} lossless")
        }
    }
}

/** Adaptive quality governor (same policy as desktop lumen/governor.py). */
class Governor(startTier: Int = 1) {
    /** Android tiers: options are mpv settings; the last tier is MediaCodec zero-copy. */
    val tiers: List<Pair<String, Map<String, String>>> = listOf(
        "Ultra" to mapOf("scale" to "ewa_lanczossharp", "cscale" to "ewa_lanczossharp", "dscale" to "mitchell",
            "deband" to "yes", "correct-downscaling" to "yes", "sigmoid-upscaling" to "yes", "hdr-compute-peak" to "yes"),
        "High" to mapOf("scale" to "spline36", "cscale" to "spline36", "dscale" to "mitchell", "deband" to "yes",
            "correct-downscaling" to "yes", "sigmoid-upscaling" to "yes", "hdr-compute-peak" to "yes"),
        "Balanced" to mapOf("scale" to "bilinear", "cscale" to "bilinear", "dscale" to "bilinear", "deband" to "no",
            "correct-downscaling" to "no", "sigmoid-upscaling" to "no", "hdr-compute-peak" to "no"),
        "Zero-copy" to mapOf("__zerocopy" to "yes"),
    )
    var tier = startTier; private set
    var auto = true
    var reason = "starting"; private set
    private var lastDrops = 0L
    private var calmSince = 0.0
    private var lastChange = -1e9
    private val burned = HashMap<Int, Double>()

    val name get() = tiers[tier].first

    fun manual(t: Int?) { if (t == null) { auto = true; reason = "auto" } else { auto = false; tier = t.coerceIn(0, tiers.size - 1); reason = "manual" } }
    fun resetCounters(drops: Long = 0, now: Double = 0.0) { lastDrops = drops; calmSince = now }

    /** One sample per second; returns the new tier when it should change. */
    fun step(drops: Long, renderMs: Double?, budgetMs: Double?, playing: Boolean, now: Double): Int? {
        val newDrops = max(0L, drops - lastDrops); lastDrops = drops
        if (!auto || !playing) { calmSince = now; return null }
        if (now - lastChange < 2.0) return null
        val load = if (renderMs != null && budgetMs != null && budgetMs > 0) renderMs / budgetMs else null
        if ((newDrops >= 2 || (load != null && load > 0.85)) && tier < tiers.size - 1) {
            burned[tier] = now
            return change(tier + 1, now, if (newDrops >= 2) "↓ $newDrops dropped" else "↓ GPU ${(load!! * 100).roundToInt()}% of budget")
        }
        if (newDrops > 0 || (load != null && load > 0.40)) { calmSince = now; return null }
        val target = tier - 1
        if (target >= 0 && now - calmSince >= 15 && now - (burned[target] ?: -1e9) >= 60) return change(target, now, "↑ headroom")
        return null
    }

    private fun change(t: Int, now: Double, why: String): Int { tier = t; lastChange = now; calmSince = now; reason = why; return t }
}
