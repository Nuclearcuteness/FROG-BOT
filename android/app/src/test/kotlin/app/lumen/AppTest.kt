package app.lumen

import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.net.Uri
import android.os.Looper
import android.os.SystemClock
import android.view.KeyEvent
import android.view.MotionEvent
import android.view.Surface
import android.view.View
import android.widget.TextView
import app.lumen.core.Track
import app.lumen.ui.DvdHighlights
import app.lumen.ui.IconButton
import app.lumen.ui.SeekBar
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import org.robolectric.annotation.LooperMode
import java.io.File

/** Records everything the UI asks of the engine; tests emit mpv events back. */
class FakePlayer : Player {
    val loads = ArrayList<Pair<String, Map<String, String>>>()
    val sets = ArrayList<Pair<String, String>>()
    val seeks = ArrayList<Double>()
    val rel = ArrayList<Double>()
    val props = HashMap<String, String>()
    var listener: Player.Listener? = null
    private var zc = false
    override val zeroCopy get() = zc
    override var paused = false
        set(v) { field = v; listener?.onProperty("pause", v) }
    override fun addListener(l: Player.Listener) { listener = l }
    override fun attach(s: Surface) {}
    override fun resize(w: Int, h: Int) {}
    override fun detach() {}
    override fun setZeroCopy(on: Boolean) { zc = on }
    val drained = java.util.concurrent.atomic.AtomicLong()
    val pipes = java.util.concurrent.ConcurrentHashMap<String, java.io.InputStream>()
    private val pipeNo = java.util.concurrent.atomic.AtomicInteger()

    /** In-memory stand-in for the OS pipe (Robolectric can't detach real fds). */
    fun pipe(): Pair<String, java.io.OutputStream> {
        val i = java.io.PipedInputStream(1 shl 16); val o = java.io.PipedOutputStream(i)
        val url = "fdclose://test-${pipeNo.incrementAndGet()}"
        pipes[url] = i
        return url to o
    }
    override fun load(url: String, options: Map<String, String>) {
        loads += url to options
        // like mpv's demuxer: read a DVD segment's pipe to its end
        pipes.remove(url)?.let { input ->
            Thread { runCatching { input.use { i -> val b = ByteArray(65536); while (true) { val n = i.read(b); if (n < 0) break; drained.addAndGet(n.toLong()) } } } }.start()
        }
    }
    override fun cmd(vararg a: String) = Result.success(Unit)
    override fun seek(t: Double, exact: Boolean): Result<Unit> { seeks += t; return Result.success(Unit) }
    override fun seekRel(d: Double): Result<Unit> { rel += d; return Result.success(Unit) }
    override fun double(p: String) = props[p]?.toDoubleOrNull()
    override fun int(p: String) = props[p]?.toIntOrNull()
    override fun str(p: String) = props[p]
    override fun set(p: String, v: String): Result<Unit> {
        sets += p to v; props[p] = v
        // like mpv: switching a track updates the track-list's "selected" flags and notifies observers
        val type = mapOf("vid" to "video", "aid" to "audio", "sid" to "sub")[p]
        val js = props["track-list"]
        if (type != null && js != null) {
            val list = (app.lumen.core.Json.parse(js) as List<*>).map { e ->
                val m = LinkedHashMap(e as Map<*, *>)
                if (m["type"] == type) m["selected"] = ((m["id"] as Number).toInt().toString() == v)
                m
            }
            props["track-list"] = toJson(list)
            listener?.onProperty("track-list", null)
        }
        return Result.success(Unit)
    }

    private fun toJson(v: Any?): String = when (v) {
        null -> "null"; is String -> "\"" + v.replace("\"", "\\\"") + "\""; is Boolean, is Number -> v.toString()
        is Map<*, *> -> v.entries.joinToString(",", "{", "}") { "\"${it.key}\":" + toJson(it.value) }
        is List<*> -> v.joinToString(",", "[", "]") { toJson(it) }
        else -> "\"$v\""
    }
    override fun tracks(): List<Track> = Player.parseTracks(props["track-list"], props["video-params/gamma"], props["video-params/pixelformat"])
    override fun destroy() {}
    fun emit(name: String, v: Any?) = listener!!.onProperty(name, v)
    fun event(id: Int) = listener!!.onEvent(id)
    fun end(reason: Int) = listener!!.onEndFile(reason)
}

private val SAMPLES = File(System.getProperty("lumen.samples") ?: "../../tests/samples")
internal fun sample(p: String) = File(SAMPLES, p).also { assumeTrue("fixture $p missing", it.exists()) }

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
@LooperMode(LooperMode.Mode.PAUSED)
class PlayerActivityTest {
    private lateinit var fake: FakePlayer

    @Before fun setUp() {
        fake = FakePlayer(); Player.factory = { fake }
        DvdController.pipes = DvdController.Pipes { fake.pipe() }
        org.robolectric.shadows.ShadowLog.stream = System.out
        // Robolectric's paused clock never advances, so running animators would never end;
        // scale 0 = the "animations off" setting users can pick (the app must work with it).
        android.animation.ValueAnimator::class.java.getMethod("setDurationScale", Float::class.javaPrimitiveType).invoke(null, 0f)
        // frames only arrive when a test advances time: per-frame callbacks (the pacing sampler) can't flood the looper
        org.robolectric.shadows.ShadowChoreographer.setPaused(true)
        org.robolectric.shadows.ShadowChoreographer.setFrameDelay(java.time.Duration.ofMillis(16))
    }
    private val controllers = ArrayList<org.robolectric.android.controller.ActivityController<PlayerActivity>>()

    /** Tear every activity down through onDestroy (stops tickers/executors), like the system would. */
    @After fun tearDown() {
        controllers.forEach { runCatching { it.pause().stop().destroy() } }
        controllers.clear()
        Player.factory = { Mpv(it) }
    }

    /** Pump the main looper until [cond] holds (background work posts back to it). */
    private fun until(secs: Double = 15.0, cond: () -> Boolean) {
        val end = System.nanoTime() + (secs * 1e9).toLong()
        // advance simulated time a little each turn: posts from worker threads are stamped with
        // the real clock and would never come due on a frozen one
        while (System.nanoTime() < end) { shadowOf(Looper.getMainLooper()).idleFor(java.time.Duration.ofMillis(5)); if (cond()) return; Thread.sleep(10) }
        throw AssertionError("condition not reached in ${secs}s")
    }

    private fun launch(uri: Uri): PlayerActivity =
        Robolectric.buildActivity(PlayerActivity::class.java, Intent(Intent.ACTION_VIEW, uri)).also { controllers += it }.setup().get()

    private val multitrack = """[
        {"id":1,"type":"video","codec":"h264","demux-w":1280,"demux-h":720,"demux-fps":30,"selected":true,"default":true},
        {"id":2,"type":"video","codec":"h264","demux-w":1920,"demux-h":1080,"demux-fps":60},
        {"id":1,"type":"audio","codec":"aac","lang":"eng","title":"Stereo","demux-channel-count":1,"selected":true,"default":true},
        {"id":2,"type":"audio","codec":"ac3","lang":"eng","title":"Surround","demux-channel-count":6,"demux-bitrate":448000},
        {"id":3,"type":"audio","codec":"opus","lang":"eng","title":"Director Commentary","demux-channel-count":1},
        {"id":4,"type":"audio","codec":"flac","lang":"jpn","title":"Japanese Lossless","demux-channel-count":6},
        {"id":1,"type":"sub","codec":"subrip","lang":"eng"},
        {"id":2,"type":"sub","codec":"ass","lang":"eng","title":"Forced","forced":true},
        {"id":3,"type":"sub","codec":"subrip","lang":"spa"}]"""

    @Test fun playsLocalFileAndPicksBestTracks() {
        val f = sample("multitrack.mkv")
        val a = launch(Uri.fromFile(f))
        until { fake.loads.isNotEmpty() }
        assertEquals(f.path, fake.loads[0].first)                              // a real container plays directly
        fake.props["track-list"] = multitrack
        fake.event(Mpv.EV_FILE_LOADED)
        assertTrue("switches to 1080p60", "vid" to "2" in fake.sets)
        assertTrue("switches to 5.1 English", "aid" to "2" in fake.sets)
        assertTrue("enables forced subs", "sid" to "2" in fake.sets)
        val badges = a.findViewByText("1080p")
        assertNotNull("quality badges shown", badges)
        a.finish()
    }

    @Test fun documentOpensItsEmbeddedVideoZeroCopy() {
        val f = sample("embedded/slides.pptx")
        launch(Uri.fromFile(f))
        until { fake.loads.isNotEmpty() }
        val url = fake.loads[0].first
        assertTrue(url, url.startsWith("lavf://subfile,,start,") && url.endsWith(",,:${f.path}"))   // plays inside the pptx, no copy
    }

    @Test fun blobPlaysLargestEmbeddedVideo() {
        val f = sample("embedded/blob.bin")
        launch(Uri.fromFile(f))
        until { fake.loads.isNotEmpty() }
        val m = Regex("start,(\\d+),end,(\\d+)").find(fake.loads[0].first)!!
        assertEquals(sample("prores_hq.mov").length(), m.groupValues[2].toLong() - m.groupValues[1].toLong())
    }

    @Test fun commercialBreakSkippedButDeliberateSeekRespected() {
        val dir = createTempDirSafe()
        val rec = File(dir, "show.mkv"); sample("h264_aac.mp4").copyTo(rec)
        File(dir, "show.edl").writeText("2.0\t5.0\t3\n")
        val a = launch(Uri.fromFile(rec))
        until { fake.loads.isNotEmpty() }
        fake.props["track-list"] = """[{"id":1,"type":"video","codec":"h264","demux-w":640,"demux-h":360,"selected":true}]"""
        fake.emit("duration", 8.0)
        fake.event(Mpv.EV_FILE_LOADED)
        fake.emit("time-pos", 1.6); fake.emit("time-pos", 2.05)
        assertEquals(listOf(5.0), fake.seeks)                                   // ran into the break → skipped
        fake.props["time-pos"] = "3.0"; fake.event(Mpv.EV_PLAYBACK_RESTART)     // user seeks into it
        fake.emit("time-pos", 3.0); fake.emit("time-pos", 3.2)
        assertEquals(listOf(5.0), fake.seeks)                                   // respected
        a.finish()
    }

    @Test fun unplayableFileFallsBackToEmbeddedScan() {
        val dir = createTempDirSafe()
        val f = File(dir, "movie.mkv"); sample("embedded/blob.bin").copyTo(f)  // looks like a video, isn't one
        launch(Uri.fromFile(f))
        until { fake.loads.isNotEmpty() }
        // starts with no container signature → treated as a blob straight away
        assertTrue(fake.loads[0].first.startsWith("lavf://subfile"))
    }

    @Test fun gesturesAndKeys() {
        val a = launch(Uri.fromFile(sample("h264_aac.mp4")))
        until { fake.loads.isNotEmpty() }
        fake.emit("duration", 120.0); fake.emit("pause", false)
        a.dispatchKeyEvent(KeyEvent(KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_MEDIA_FAST_FORWARD))
        assertEquals(listOf(10.0), fake.rel)
        a.dispatchKeyEvent(KeyEvent(KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_MEDIA_PLAY_PAUSE))
        assertTrue(fake.paused)
        a.dispatchKeyEvent(KeyEvent(KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_I))   // inspector builds without crashing
        until { a.findViewByText("Media DNA") != null }
    }

    @Test fun dvdMenuPlaysThroughPipeAndTouchNavigates() {
        val iso = sample("dvd/menu_test.iso")
        val a = launch(Uri.fromFile(iso))
        until { fake.loads.isNotEmpty() }
        val (url, opts) = fake.loads[0]
        assertTrue(url, url.startsWith("fdclose://"))                         // segment streamed through a pipe
        assertEquals("mpeg", opts["demuxer-lavf-format"])
        val overlay = a.window.decorView.findViewsOfType(DvdHighlights::class.java).single()
        until { overlay.visibility == View.VISIBLE && overlay.buttons.size == 2 }
        assertTrue("menu bytes flowed to the player", fake.drained.get() > 50_000)
        assertNotNull(a.findViewByText("DVD-Video"))
        // tap the centre of button 2 (380..560 × 300..360 in DVD pixels) → title 2 starts as a new segment
        // the overlay just became visible: run the layout pass the next frame would do
        a.window.decorView.let { d ->
            d.measure(View.MeasureSpec.makeMeasureSpec(d.width, View.MeasureSpec.EXACTLY), View.MeasureSpec.makeMeasureSpec(d.height, View.MeasureSpec.EXACTLY))
            d.layout(d.left, d.top, d.right, d.bottom)
        }
        val gestureLayer = a.window.decorView.findViewWithTag<View>("lumen-gestures")
        assertEquals("gesture layer and overlay share geometry", overlay.width, gestureLayer.width)
        val r = overlay.videoRect()
        val x = r.left + (470f / 720f) * r.width(); val y = r.top + (330f / 480f) * r.height()
        val now = SystemClock.uptimeMillis()
        gestureLayer.dispatchTouchEvent(MotionEvent.obtain(now, now, MotionEvent.ACTION_DOWN, x, y, 0))
        gestureLayer.dispatchTouchEvent(MotionEvent.obtain(now, now + 30, MotionEvent.ACTION_UP, x, y, 0))
        until { fake.loads.size >= 2 }
        assertTrue(fake.loads[1].first.startsWith("fdclose://"))
        until { a.findViewByText("Title 2") != null }
        // remote "menu" key → root menu from wherever the VM is: a new segment starts
        // (chapter skipping is covered deterministically in core DvdTest; this fake drains
        // faster than real time, so the title has already ended here)
        val loadsBefore = fake.loads.size
        a.dispatchKeyEvent(KeyEvent(KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_MENU))
        until { fake.loads.size > loadsBefore }
    }

    private fun createTempDirSafe(): File = kotlin.io.path.createTempDirectory("lumen").toFile()
}

fun <T : View> View.findViewsOfType(c: Class<T>): List<T> {
    val out = ArrayList<T>()
    fun walk(v: View) { if (c.isInstance(v)) out += c.cast(v)!!; if (v is android.view.ViewGroup) for (i in 0 until v.childCount) walk(v.getChildAt(i)) }
    walk(this); return out
}

/** Depth-first search for a TextView whose text contains [t]. */
fun android.app.Activity.findViewByText(t: String): TextView? {
    fun walk(v: View): TextView? {
        if (v is TextView && v.text?.toString()?.contains(t) == true) return v
        if (v is android.view.ViewGroup) for (i in 0 until v.childCount) walk(v.getChildAt(i))?.let { return it }
        return null
    }
    return walk(window.decorView)
}

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class UiTest {
    private val ctx get() = org.robolectric.RuntimeEnvironment.getApplication()

    @Test fun everyIconDraws() {
        for (name in listOf("play", "pause", "back", "fwd", "close", "info", "tracks", "lock", "unlock", "pip", "fit",
            "speed", "menu", "dvdmenu", "open", "link", "disc", "shield", "save")) {
            val b = IconButton(ctx, name)
            b.measure(View.MeasureSpec.makeMeasureSpec(96, View.MeasureSpec.EXACTLY), View.MeasureSpec.makeMeasureSpec(96, View.MeasureSpec.EXACTLY))
            b.layout(0, 0, 96, 96)
            val bmp = Bitmap.createBitmap(96, 96, Bitmap.Config.ARGB_8888)
            b.draw(Canvas(bmp))                                                  // must not throw for any icon
        }
    }

    @Test fun seekBarScrubs() {
        val s = SeekBar(ctx); s.layout(0, 0, 1000, 60); s.set(duration = 100.0)
        val got = ArrayList<Pair<Double, Boolean>>()
        s.onScrub = { t, done -> got += t to done }
        val now = SystemClock.uptimeMillis()
        s.dispatchTouchEvent(MotionEvent.obtain(now, now, MotionEvent.ACTION_DOWN, 500f, 30f, 0))
        s.dispatchTouchEvent(MotionEvent.obtain(now, now + 20, MotionEvent.ACTION_UP, 500f, 30f, 0))
        assertEquals(2, got.size); assertTrue(got.last().second)
        assertEquals(50.0, got.last().first, 1.5)
    }

    @Test fun dvdHighlightMapsTouchToDiscCoordinates() {
        val d = DvdHighlights(ctx); d.layout(0, 0, 1920, 1080)               // 4:3 frame pillarboxed in 16:9
        val r = d.videoRect()
        assertEquals(1440f, r.width(), 0.5f)
        assertEquals(360 to 240, d.toDvd(r.centerX(), r.centerY()))
        assertEquals(null, d.toDvd(10f, 10f))                                  // in the pillarbox
    }
}

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class MainActivityTest {
    @Test fun launchesWithActionsAndEmptyState() {
        val a = Robolectric.buildActivity(MainActivity::class.java).setup().get()
        assertNotNull(a.findViewByText("lumen"))
        assertNotNull(a.findViewByText("No videos found yet"))
        assertFalse(a.isFinishing)
    }
}
