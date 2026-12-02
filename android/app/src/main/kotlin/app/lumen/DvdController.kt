package app.lumen

import android.os.Handler
import android.os.Looper
import android.os.ParcelFileDescriptor
import android.util.Log
import app.lumen.core.DvdNative
import app.lumen.core.DvdSession
import java.io.IOException

/**
 * Plays a DVD with its interactive menus: libdvdnav's VM produces MPEG-PS
 * segments that stream into mpv through an OS pipe (`fdclose://N`).  When a
 * segment must end (button press, still frame, PTS reset) the writer closes its
 * pipe and the next segment is opened from wherever the VM now is.
 */
class DvdController(private val player: Player, private val host: Host) {
    /** Where a segment goes: a URL the player opens, and the stream the VM writes into. */
    fun interface Pipes { fun create(): Pair<String, java.io.OutputStream> }

    companion object {
        /** OS pipe; mpv owns and closes the read end (fdclose://). Tests swap in an in-memory pipe. */
        var pipes = Pipes {
            val (read, write) = ParcelFileDescriptor.createPipe()
            "fdclose://${read.detachFd()}" to ParcelFileDescriptor.AutoCloseOutputStream(write)
        }
    }

    interface Host {
        fun onDvdMenu(m: DvdSession.Menu)
        fun onDvdTitle(t: DvdSession.Title)
        fun onDvdOpened(s: DvdSession)
    }

    private val ui = Handler(Looper.getMainLooper())
    var session: DvdSession? = null; private set
    val active get() = session != null

    /** Open a disc image / VIDEO_TS path (works with /proc/self/fd/N). Returns false if it isn't a DVD. */
    fun open(path: String): Boolean {
        if (!DvdNative.load()) return false
        val s = runCatching { DvdSession.open(path) }.getOrNull() ?: return false
        session = s
        s.onRestart = { g -> ui.post { play(g) } }
        s.onMenu = { m -> ui.post { host.onDvdMenu(m) } }
        s.onTitle = { t -> ui.post { host.onDvdTitle(t) } }
        ui.post { host.onDvdOpened(s); play(s.newSegment()) }
        return true
    }

    private fun play(g: Int) {
        val s = session ?: return
        if (g != s.gen || s.closed) return
        val (url, out) = pipes.create()
        Thread({
            try {
                out.use { s.pump(g, it) }
            } catch (e: IOException) {
                // mpv moved on to a newer segment and closed its end: normal
            } catch (t: Throwable) {
                Log.e("lumen", "dvd segment $g failed", t)
            }
        }, "lumen-dvd-$g").start()
        player.load(url, DvdSession.SEGMENT_OPTIONS)
    }

    /** Title clock for what's on screen. */
    fun clock(playerTime: Double) = session?.clock(playerTime) ?: playerTime

    fun close() { session?.close(); session = null }
}
