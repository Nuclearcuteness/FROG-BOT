package app.lumen.core

import java.io.OutputStream
import java.nio.ByteBuffer
import java.util.Timer
import java.util.TimerTask

/** JNI bridge to libdvdnav (liblumendvd.so, see dvd-native/). */
object DvdNative {
    @Volatile private var loaded = false

    /** Loads the bridge: Android's System.loadLibrary, or an explicit path (desktop tests). */
    @Synchronized fun load(path: String? = null): Boolean {
        if (loaded) return true
        loaded = runCatching { if (path != null) System.load(path) else System.loadLibrary("lumendvd") }.isSuccess
        return loaded
    }

    @JvmStatic external fun openPath(path: String): Long
    @JvmStatic external fun openFd(fd: Int): Long
    @JvmStatic external fun close(h: Long)
    @JvmStatic external fun nextBlock(h: Long, buf: ByteBuffer): Int
    @JvmStatic external fun stillSkip(h: Long): Int
    @JvmStatic external fun waitSkip(h: Long): Int
    @JvmStatic external fun menuCall(h: Long, menu: Int): Int
    @JvmStatic external fun titlePlay(h: Long, title: Int): Int
    @JvmStatic external fun partPlay(h: Long, title: Int, part: Int): Int
    @JvmStatic external fun nextPg(h: Long): Int
    @JvmStatic external fun prevPg(h: Long): Int
    @JvmStatic external fun goUp(h: Long): Int
    @JvmStatic external fun timeSearch(h: Long, t90k: Long): Int
    @JvmStatic external fun currentTime(h: Long): Long
    @JvmStatic external fun titles(h: Long): Int
    @JvmStatic external fun position(h: Long): IntArray
    @JvmStatic external fun chapters(h: Long, title: Int): LongArray
    @JvmStatic external fun inMenu(h: Long): Boolean
    @JvmStatic external fun buttons(h: Long): IntArray
    @JvmStatic external fun button(h: Long, op: Int, a: Int, b: Int): Int
    @JvmStatic external fun vobuPtm(h: Long): LongArray
    @JvmStatic external fun video(h: Long): IntArray
    @JvmStatic external fun discTitle(h: Long): String

    const val OK = 1
    const val EV_BLOCK_OK = 0; const val EV_NOP = 1; const val EV_STILL = 2; const val EV_SPU = 3; const val EV_AUDIO = 4
    const val EV_VTS = 5; const val EV_CELL = 6; const val EV_NAV = 7; const val EV_STOP = 8; const val EV_HIGHLIGHT = 9
    const val EV_HOP = 12; const val EV_WAIT = 13
    const val MENU_TITLE = 2; const val MENU_ROOT = 3
}

/**
 * DVD-Video with interactive menus: drives libdvdnav's VM and streams its MPEG-PS
 * sectors to the player as *segments*.  Discontinuities (channel hops after a
 * button press, still frames, PTS resets between cells) end a segment; the player
 * then opens the next one, which continues from wherever the VM is.  Generation
 * numbers make sure a stale writer can never steal sectors from the new segment.
 * Port of the desktop lumen/dvd.py.
 */
class DvdSession private constructor(private val h: Long) : AutoCloseable {
    data class Button(val n: Int, val x0: Int, val y0: Int, val x1: Int, val y1: Int)
    data class Menu(val inMenu: Boolean = false, val buttons: List<Button> = emptyList(), val selected: Int = 0,
                    val width: Int = 720, val height: Int = 480, val aspect: Float = 4f / 3)
    data class Title(val title: Int = 0, val chapter: Int = 0, val titles: Int = 0, val duration: Double = 0.0,
                     val chapterStarts: List<Double> = emptyList())
    enum class End { STILL, HOP, PTS_RESET, STOP, SUPERSEDED, ERROR }

    private val lock = Object()
    @Volatile var gen = 0; private set
    @Volatile var closed = false; private set
    @Volatile var still: Double? = null; private set
    @Volatile var menu = Menu(); private set
    @Volatile var title = Title(titles = DvdNative.titles(h)); private set
    /** (generation, title time at that segment's first sector) – title clock = start + player time. */
    @Volatile var segmentStart: Pair<Int, Double> = 0 to 0.0; private set
    val discTitle: String = DvdNative.discTitle(h).ifBlank { "DVD" }
    private val buf: ByteBuffer = ByteBuffer.allocateDirect(4096)
    private var lastEptm = -1L
    private var timer: Timer? = null

    var onRestart: (Int) -> Unit = {}
    var onMenu: (Menu) -> Unit = {}
    var onTitle: (Title) -> Unit = {}

    companion object {
        const val BLOCK = 2048
        /** mpv options per segment: MPEG-PS, small probe/read-ahead so the VM stays close to the picture. */
        val SEGMENT_OPTIONS = mapOf("demuxer-lavf-format" to "mpeg", "demuxer-lavf-probesize" to "262144",
            "demuxer-lavf-analyzeduration" to "0.4", "cache" to "no", "demuxer-readahead-secs" to "0.5",
            "demuxer-max-bytes" to "8MiB")

        fun open(path: String): DvdSession? = DvdNative.openPath(path).takeIf { it != 0L }?.let { DvdSession(it) }
        fun open(fd: Int): DvdSession? = DvdNative.openFd(fd).takeIf { it != 0L }?.let { DvdSession(it) }
        fun isDvdPath(name: String) = name.lowercase().let { it.endsWith(".iso") || it.endsWith("video_ts.ifo") || it.endsWith("/video_ts") }
    }

    /** Start a new segment (the caller then pumps it). */
    fun newSegment(): Int = synchronized(lock) { ++gen }

    /**
     * Write segment [g] to [out] until it has to end.  Sectors are read under the lock
     * but written outside it, so a slow consumer never blocks navigation.
     */
    fun pump(g: Int, out: OutputStream): End {
        val chunk = ByteArray(BLOCK * 32)
        var first = true
        var wrote = false
        while (true) {
            var n = 0
            var end: End? = null
            synchronized(lock) {
                if (closed || g != gen) return End.SUPERSEDED
                if (first) { segmentStart = g to position(); first = false }
                while (n + BLOCK <= chunk.size && end == null) {
                    buf.clear()
                    when (DvdNative.nextBlock(h, buf)) {
                        -1 -> end = End.ERROR
                        DvdNative.EV_BLOCK_OK -> { buf.get(chunk, n, BLOCK); n += BLOCK }
                        DvdNative.EV_NAV -> {
                            updateMenu(false)
                            val (s, e) = DvdNative.vobuPtm(h).let { it[0] to it[1] }
                            val prev = lastEptm; lastEptm = e
                            if ((wrote || n > 0) && prev >= 0 && kotlin.math.abs(s - prev) > 9000) end = End.PTS_RESET   // >0.1 s jump
                        }
                        DvdNative.EV_HIGHLIGHT -> updateMenu(false)
                        DvdNative.EV_VTS, DvdNative.EV_CELL -> updateTitle()
                        DvdNative.EV_WAIT -> DvdNative.waitSkip(h)
                        DvdNative.EV_HOP -> if (wrote || n > 0) end = End.HOP
                        DvdNative.EV_STILL -> { enterStill(buf.order(java.nio.ByteOrder.nativeOrder()).getInt(0)); end = End.STILL }
                        DvdNative.EV_STOP -> end = End.STOP
                    }
                }
                if (end == End.HOP || end == End.PTS_RESET) gen++                      // the next segment continues here
            }
            if (n > 0) { out.write(chunk, 0, n); wrote = true }
            if (end != null) {
                out.flush()
                if (end == End.HOP || end == End.PTS_RESET) onRestart(gen)
                return end!!
            }
        }
    }

    private fun position(): Double = if (title.title > 0) DvdNative.currentTime(h) / 90000.0 else 0.0

    /** Title clock for the picture on screen: segment start + time the player has shown of it. */
    fun clock(playerTime: Double): Double = segmentStart.second + playerTime

    private fun enterStill(length: Int) {
        still = if (length == 0xFF) Double.POSITIVE_INFINITY else length.toDouble()
        updateMenu(true)
        timer?.cancel(); timer = null
        if (length != 0xFF) timer = Timer("dvd-still", true).apply {
            schedule(object : TimerTask() { override fun run() { finishStill() } }, length * 1000L)
        }
    }

    private fun finishStill() {
        synchronized(lock) {
            if (still == null || closed) return
            still = null
            DvdNative.stillSkip(h)
            gen++
        }
        onRestart(gen)
    }

    private fun updateMenu(force: Boolean) {
        val b = DvdNative.buttons(h)
        val buttons = (0 until (b.size - 1) / 5).map { Button(b[it * 5], b[it * 5 + 1], b[it * 5 + 2], b[it * 5 + 3], b[it * 5 + 4]) }
        val v = DvdNative.video(h)
        val m = Menu(DvdNative.inMenu(h) || buttons.isNotEmpty(), buttons, b.last(), v[0].takeIf { it > 0 } ?: 720,
            v[1].takeIf { it > 0 } ?: 480, if (v[2] == 3) 16f / 9 else 4f / 3)
        if (force || m != menu) { menu = m; onMenu(m) }
    }

    private fun updateTitle() {
        val (t, p) = DvdNative.position(h).let { it[0] to it[1] }
        var st = title
        if (t != st.title) {
            st = if (t > 0) {
                val c = DvdNative.chapters(h, t)                      // chapter *ends*, then duration
                val ends = c.dropLast(1).map { it / 90000.0 }
                Title(t, 0, st.titles, c.last() / 90000.0, if (ends.isEmpty()) emptyList() else listOf(0.0) + ends.dropLast(1))
            } else Title(titles = st.titles)
        }
        title = st.copy(chapter = if (t > 0) p else 0)
        onTitle(title)
    }

    /** Every title with (duration s, chapters). */
    fun titles(): List<Triple<Int, Double, Int>> = synchronized(lock) {
        (1..title.titles).map { t -> DvdNative.chapters(h, t).let { Triple(t, it.last() / 90000.0, it.size - 1) } }
    }

    // ---- navigation (UI thread) ---------------------------------------------------
    private fun act(restart: Boolean, op: () -> Int): Boolean {
        val ok: Boolean
        synchronized(lock) {
            if (closed) return false
            ok = op() == DvdNative.OK
            if (restart && ok) {
                timer?.cancel(); timer = null
                if (still != null) { still = null; DvdNative.stillSkip(h) }
                gen++
            }
            updateMenu(false)
        }
        if (restart && ok) onRestart(gen)
        return ok
    }

    fun select(direction: String) = act(false) { DvdNative.button(h, listOf("up", "down", "left", "right").indexOf(direction), 0, 0) }
    fun selectButton(n: Int) = act(false) { DvdNative.button(h, 5, n, 0) }
    fun activate() = act(true) { DvdNative.button(h, 4, 0, 0) }
    fun mouseMove(x: Int, y: Int) = act(false) { DvdNative.button(h, 6, x, y) }
    fun mouseClick(x: Int, y: Int) = act(true) { DvdNative.button(h, 7, x, y) }
    fun menuCall() = act(true) { DvdNative.menuCall(h, DvdNative.MENU_ROOT) } || act(true) { DvdNative.menuCall(h, DvdNative.MENU_TITLE) }
    fun nextChapter() = act(true) { DvdNative.nextPg(h) }
    /** Like a hardware player: "previous" on the first chapter restarts the title. */
    fun prevChapter() = act(true) { DvdNative.prevPg(h) } ||
        act(true) { DvdNative.position(h)[0].let { t -> if (t > 0) DvdNative.partPlay(h, t, 1) else 0 } }
    fun playTitle(t: Int, part: Int = 1) = act(true) { DvdNative.partPlay(h, t, part) }
    fun seek(seconds: Double) = title.title > 0 && act(true) { DvdNative.timeSearch(h, (seconds.coerceAtLeast(0.0) * 90000).toLong()) }

    override fun close() {
        synchronized(lock) {
            if (closed) return
            closed = true; gen++
            timer?.cancel()
            DvdNative.close(h)
        }
    }
}
