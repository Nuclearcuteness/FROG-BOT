package app.lumen

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.Surface
import app.lumen.core.Json
import app.lumen.core.Track
import dev.jdtech.mpv.MPVLib
import java.io.File

/**
 * Thin, main-thread-friendly wrapper over libmpv.
 *
 * Rendering happens on mpv's own VO thread into the SurfaceView's Surface, so
 * the UI thread never blocks on frames.  Property changes arrive on mpv's event
 * thread and are re-posted to the main looper.
 */
/** What the player UI needs from an engine (libmpv in the app, a recording fake in tests). */
interface Player {
    interface Listener {
        fun onProperty(name: String, value: Any?) {}
        fun onEvent(id: Int) {}
        fun onEndFile(reason: Int) {}
        fun onLog(prefix: String, level: Int, text: String) {}
    }
    val zeroCopy: Boolean
    var paused: Boolean
    fun addListener(l: Listener)
    fun attach(s: Surface)
    fun resize(w: Int, h: Int)
    fun detach()
    fun setZeroCopy(on: Boolean)
    fun load(url: String, options: Map<String, String> = emptyMap())
    fun cmd(vararg a: String): Result<Unit>
    fun seek(t: Double, exact: Boolean = true): Result<Unit>
    fun seekRel(d: Double): Result<Unit>
    fun double(p: String): Double?
    fun int(p: String): Int?
    fun str(p: String): String?
    fun set(p: String, v: String): Result<Unit>
    fun tracks(): List<Track>
    fun destroy()

    companion object {
        /** Engine factory (tests swap in a fake). */
        var factory: (Context) -> Player = { Mpv(it) }

        /** mpv track-list JSON → core [Track]s. */
        fun parseTracks(js: String?, gamma: String?, pf: String?): List<Track> {
            val list = runCatching { Json.parse(js ?: return emptyList()) as List<*> }.getOrNull() ?: return emptyList()
            return list.mapNotNull { e ->
                val m = e as? Map<*, *> ?: return@mapNotNull null
                fun s(k: String) = m[k] as? String
                fun n(k: String) = (m[k] as? Number)
                fun b(k: String) = m[k] == true
                val type = s("type") ?: return@mapNotNull null
                Track(id = n("id")?.toInt() ?: 0, type = type, codec = s("codec") ?: "", lang = s("lang"), title = s("title"),
                    default = b("default"), forced = b("forced"), selected = b("selected"), albumArt = b("albumart") || b("image"),
                    external = b("external"), width = n("demux-w")?.toInt() ?: 0, height = n("demux-h")?.toInt() ?: 0,
                    fps = n("demux-fps")?.toDouble() ?: 0.0, bitrate = n("demux-bitrate")?.toLong() ?: 0,
                    channels = n("demux-channel-count")?.toInt() ?: 0, sampleRate = n("demux-samplerate")?.toInt() ?: 0,
                    profile = s("codec-profile"), hearingImpaired = b("hearing-impaired"), visualImpaired = b("visual-impaired"),
                    pixelFormat = if (type == "video" && b("selected")) pf else null, gamma = if (type == "video" && b("selected")) gamma else null)
            }
        }
    }
}

class Mpv(context: Context) : Player {

    val lib: MPVLib = MPVLib.create(context.applicationContext) ?: error("libmpv failed to initialise")
    private val main = Handler(Looper.getMainLooper())
    private val listeners = LinkedHashSet<Player.Listener>()
    override var zeroCopy = false; private set
    @Volatile private var loadedSinceStart = true
    var surfaceAttached = false; private set

    init {
        val ca = File(context.filesDir, "cacert.pem")
        if (!ca.exists()) context.assets.open("cacert.pem").use { i -> ca.outputStream().use { i.copyTo(it) } }
        fun o(k: String, v: String) = lib.setOptionString(k, v)
        o("config", "no")
        o("vo", "gpu")
        o("gpu-context", "android")
        o("opengl-es", "yes")
        o("hwdec", "mediacodec-copy")              // HW decode; copy-back keeps shaders, subs and screenshots working
        o("hwdec-codecs", "all")
        o("ao", "audiotrack,opensles")
        o("audio-channels", "auto-safe")
        o("tls-verify", "yes")
        o("tls-ca-file", ca.path)
        o("video-sync", "display-resample")         // lock to the panel clock: no judder
        o("interpolation", "no")
        o("tscale", "oversample")
        o("keep-open", "yes")
        o("idle", "yes")
        o("force-window", "no")
        o("input-default-bindings", "no")
        o("osd-level", "0")
        o("sub-auto", "fuzzy")
        o("sub-font-size", "46")
        o("sub-border-size", "2.6")
        o("hr-seek", "yes")
        o("hr-seek-framedrop", "no")
        o("cache", "yes")
        o("demuxer-max-bytes", "${96 shl 20}")     // modest: phones are memory-constrained
        o("demuxer-max-back-bytes", "${32 shl 20}")
        o("demuxer-readahead-secs", "20")
        o("target-colorspace-hint", "yes")
        o("tone-mapping", "auto")
        o("screenshot-directory", context.cacheDir.path)
        lib.init()
        lib.addObserver(object : MPVLib.EventObserver {
            override fun eventProperty(property: String) = post(property, null)
            override fun eventProperty(property: String, value: Long) = post(property, value)
            override fun eventProperty(property: String, value: Double) = post(property, value)
            override fun eventProperty(property: String, value: Boolean) = post(property, value)
            override fun eventProperty(property: String, value: String) = post(property, value)
            override fun event(eventId: Int) {
                // libmpv-android doesn't pass end-file reasons: an END_FILE before any
                // FILE_LOADED since START_FILE means the file failed to open.
                val endReason = when (eventId) {
                    EV_START_FILE -> { loadedSinceStart = false; null }
                    EV_FILE_LOADED -> { loadedSinceStart = true; null }
                    EV_END_FILE -> if (loadedSinceStart) END_EOF else END_ERROR
                    else -> null
                }
                main.post {
                    listeners.forEach { it.onEvent(eventId) }
                    if (endReason != null) listeners.forEach { it.onEndFile(endReason) }
                }
            }
        })
        lib.addLogObserver(object : MPVLib.LogObserver {
            override fun logMessage(prefix: String, level: Int, text: String) {
                if (level <= LOG_WARN) Log.w("mpv", "[$prefix] ${text.trim()}")
                main.post { listeners.forEach { it.onLog(prefix, level, text) } }
            }
        })
        for ((p, f) in listOf("time-pos" to F_DOUBLE, "duration" to F_DOUBLE, "pause" to F_FLAG, "paused-for-cache" to F_FLAG,
            "eof-reached" to F_FLAG, "track-list" to F_NONE, "video-params/gamma" to F_STRING, "video-params/pixelformat" to F_STRING,
            "speed" to F_DOUBLE, "demuxer-cache-time" to F_DOUBLE, "chapter-list" to F_NONE, "media-title" to F_STRING,
            "hwdec-current" to F_STRING, "video-params/aspect" to F_DOUBLE, "container-fps" to F_DOUBLE))
            lib.observeProperty(p, f)
    }

    private fun post(name: String, v: Any?) { main.post { listeners.forEach { it.onProperty(name, v) } } }

    override fun addListener(l: Player.Listener) { listeners += l }

    // ---- surface ---------------------------------------------------------------
    override fun attach(s: Surface) {
        lib.attachSurface(s)
        surfaceAttached = true
        lib.setOptionString("force-window", "yes")
        lib.setPropertyString("vo", if (zeroCopy) "mediacodec_embed" else "gpu")
    }

    override fun resize(w: Int, h: Int) = lib.setPropertyString("android-surface-size", "${w}x$h")

    override fun detach() {
        lib.setPropertyString("vo", "null")
        lib.setOptionString("force-window", "no")
        lib.detachSurface()
        surfaceAttached = false
    }

    /**
     * Zero-copy path: MediaCodec renders straight into the Surface (vo=mediacodec_embed).
     * Lowest power, and HDR metadata reaches the panel untouched – but no shaders
     * or burned-in subtitles.  Takes effect on the next load.
     */
    override fun setZeroCopy(on: Boolean) {
        zeroCopy = on
        lib.setOptionString("hwdec", if (on) "mediacodec" else "mediacodec-copy")
        if (surfaceAttached) lib.setPropertyString("vo", if (on) "mediacodec_embed" else "gpu")
    }

    // ---- transport ---------------------------------------------------------------
    override fun load(url: String, options: Map<String, String>) {
        val opts = options.entries.joinToString(",") { (k, v) -> "$k=%${v.toByteArray().size}%$v" }
        if (opts.isEmpty()) lib.command(arrayOf("loadfile", url)) else lib.command(arrayOf("loadfile", url, "replace", "-1", opts))
        lib.setPropertyBoolean("pause", false)
    }

    override fun cmd(vararg a: String): Result<Unit> = runCatching { lib.command(arrayOf(*a)) }
    override fun seek(t: Double, exact: Boolean) = cmd("seek", "%.3f".format(java.util.Locale.ROOT, t), if (exact) "absolute+exact" else "absolute+keyframes")
    override fun seekRel(d: Double) = cmd("seek", "%.3f".format(java.util.Locale.ROOT, d), "relative+exact")
    override var paused: Boolean
        get() = lib.getPropertyBoolean("pause") ?: true
        set(v) = lib.setPropertyBoolean("pause", v)

    override fun double(p: String) = runCatching { lib.getPropertyDouble(p) }.getOrNull()
    override fun int(p: String) = runCatching { lib.getPropertyInt(p) }.getOrNull()
    override fun str(p: String) = runCatching { lib.getPropertyString(p) }.getOrNull()
    override fun set(p: String, v: String): Result<Unit> = runCatching { lib.setPropertyString(p, v) }

    /** mpv's track-list (serialised as JSON) → core [Track]s. */
    override fun tracks(): List<Track> = Player.parseTracks(str("track-list"), str("video-params/gamma"), str("video-params/pixelformat"))

    override fun destroy() {
        listeners.clear()
        runCatching { lib.destroy() }
    }

    companion object {
        const val F_NONE = 0; const val F_STRING = 1; const val F_FLAG = 3; const val F_INT64 = 4; const val F_DOUBLE = 5
        const val EV_START_FILE = 6; const val EV_END_FILE = 7; const val EV_FILE_LOADED = 8
        const val EV_VIDEO_RECONFIG = 17; const val EV_SEEK = 20; const val EV_PLAYBACK_RESTART = 21
        const val LOG_WARN = 30
        const val END_EOF = 0; const val END_ERROR = 4
    }
}
