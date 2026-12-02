package app.lumen

import android.app.Activity
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.os.Looper
import android.os.SystemClock
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.LinearLayout
import app.lumen.ui.GooDrawable
import app.lumen.ui.IconButton
import app.lumen.ui.Pill
import app.lumen.ui.SeekBar
import app.lumen.ui.SlimeLoader
import app.lumen.ui.Theme
import app.lumen.ui.dp
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import org.robolectric.annotation.LooperMode
import java.io.File

/** Renders the slime UI for review (build/shots) and checks the goo behaves. */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@LooperMode(LooperMode.Mode.PAUSED)
class SlimeShots {
    private val out = File(System.getProperty("lumen.shots") ?: "build/shots").apply { mkdirs() }
    private val controllers = ArrayList<org.robolectric.android.controller.ActivityController<*>>()

    @Before fun setUp() {
        android.animation.ValueAnimator::class.java.getMethod("setDurationScale", Float::class.javaPrimitiveType).invoke(null, 0f)
        org.robolectric.shadows.ShadowChoreographer.setPaused(true)
    }
    @After fun tearDown() { controllers.forEach { runCatching { it.pause().stop().destroy() } }; Player.factory = { Mpv(it) }; Theme.setGoo(Theme.DEFAULT_HUE, Theme.DEFAULT_SAT) }

    private fun idle() = shadowOf(Looper.getMainLooper()).idleFor(java.time.Duration.ofMillis(50))
    private fun save(a: Activity, name: String): Bitmap {
        idle()
        val v = a.window.decorView
        val b = Bitmap.createBitmap(v.width, v.height, Bitmap.Config.ARGB_8888); v.draw(Canvas(b))
        File(out, "$name.png").outputStream().use { b.compress(Bitmap.CompressFormat.PNG, 100, it) }
        return b
    }

    @Test @Config(sdk = [34], qualifiers = "w600dp-h700dp-xxhdpi")
    fun kit() {
        val a = Robolectric.buildActivity(Activity::class.java).also { controllers += it }.setup().get()
        val col = LinearLayout(a).apply { orientation = LinearLayout.VERTICAL; background = app.lumen.ui.pondBackground(); setPadding(a.dp(24f).toInt(), a.dp(24f).toInt(), a.dp(24f).toInt(), 0) }
        fun row() = LinearLayout(a).apply { gravity = android.view.Gravity.CENTER_VERTICAL }.also { col.addView(it, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = a.dp(18f).toInt() }) }
        val r1 = row()
        val play = IconButton(a, "play", primary = true); r1.addView(play, LinearLayout.LayoutParams(a.dp(72f).toInt(), a.dp(72f).toInt()))
        val squashed = IconButton(a, "pause", primary = true); r1.addView(squashed, LinearLayout.LayoutParams(a.dp(72f).toInt(), a.dp(72f).toInt()))
        for (n in listOf("back", "tracks", "speed")) r1.addView(IconButton(a, n), LinearLayout.LayoutParams(a.dp(56f).toInt(), a.dp(56f).toInt()))
        val pressed = IconButton(a, "info"); r1.addView(pressed, LinearLayout.LayoutParams(a.dp(56f).toInt(), a.dp(56f).toInt()))
        val checked = IconButton(a, "lock").apply { this.checked = true }; r1.addView(checked, LinearLayout.LayoutParams(a.dp(56f).toInt(), a.dp(56f).toInt()))

        val seek = SeekBar(a); col.addView(seek, LinearLayout.LayoutParams(-1, a.dp(40f).toInt()))
        val drag = SeekBar(a); col.addView(drag, LinearLayout.LayoutParams(-1, a.dp(40f).toInt()))

        val r3 = row()
        for (t in listOf(0f, .8f, 1.6f, 2.4f, 3.2f)) r3.addView(SlimeLoader(a).apply { frozenTime = t }, LinearLayout.LayoutParams(a.dp(96f).toInt(), a.dp(96f).toInt()))

        val r4 = row()
        r4.addView(android.widget.TextView(a).apply { text = "Active track"; setTextColor(Theme.TEXT); setPadding(40, 30, 40, 30); background = GooDrawable(a.dp(14f), { app.lumen.ui.withAlpha(Theme.GOO, .18f) }, { Theme.GOO }, a.dp(2f)) })
        r4.addView(View(a), LinearLayout.LayoutParams(a.dp(12f).toInt(), 1))
        r4.addView(android.widget.TextView(a).apply { text = "Other track"; setTextColor(Theme.TEXT); setPadding(40, 30, 40, 30); background = GooDrawable(a.dp(14f), { app.lumen.ui.withAlpha(Theme.GLINT, .09f) }, { app.lumen.ui.withAlpha(Theme.GLINT, .15f) }, a.dp(1f)) })
        r4.addView(View(a), LinearLayout.LayoutParams(a.dp(12f).toInt(), 1))
        val pill = Pill(a); r4.addView(pill)

        a.setContentView(col)
        idle()
        seek.set(pos = 2160.0, duration = 5400.0, buffered = 3100.0); seek.chapters = listOf(900.0, 1800.0, 3600.0); seek.skipRanges = listOf(4200.0 to 4380.0)
        drag.set(pos = 1500.0, duration = 5400.0, buffered = 2600.0)
        val t0 = SystemClock.uptimeMillis()
        drag.dispatchTouchEvent(MotionEvent.obtain(t0, t0, MotionEvent.ACTION_DOWN, drag.width * .3f, drag.height / 2f, 0))
        drag.dispatchTouchEvent(MotionEvent.obtain(t0, t0 + 16, MotionEvent.ACTION_MOVE, drag.width * .48f, drag.height / 2f, 0))   // a fast flick
        for (b in listOf(squashed, pressed)) {                       // a finger lands off-centre: the goo dents right there
            b.dispatchTouchEvent(MotionEvent.obtain(t0, t0, MotionEvent.ACTION_DOWN, b.width * .72f, b.height * .28f, 0))
        }
        pill.show("Speed 1.5×", 60_000)
        save(a, "slime-kit")
        assertTrue(drag.dragging)
        drag.dispatchTouchEvent(MotionEvent.obtain(t0, t0 + 40, MotionEvent.ACTION_UP, drag.width * .48f, drag.height / 2f, 0))
        assertTrue(!drag.dragging)
    }

    @Test @Config(sdk = [34], qualifiers = "w915dp-h412dp-land-xxhdpi")
    fun player() {
        val fake = FakePlayer(); Player.factory = { fake }
        val f = sample("h264_aac.mp4")
        val c = Robolectric.buildActivity(PlayerActivity::class.java, Intent(Intent.ACTION_VIEW, Uri.fromFile(f))).also { controllers += it }.setup()
        val a = c.get()
        val end = System.nanoTime() + 10_000_000_000
        while (fake.loads.isEmpty() && System.nanoTime() < end) { idle(); Thread.sleep(10) }
        // stand-in for a video frame behind the controls (software rendering can't show the SurfaceView)
        val content = a.findViewById<ViewGroup>(android.R.id.content).getChildAt(0)
        content.background = GradientDrawable(GradientDrawable.Orientation.TL_BR, intArrayOf(0xFFFFC56B.toInt(), 0xFFF2614C.toInt(), 0xFF3A1F4F.toInt(), 0xFF0B1022.toInt()))
        val loader = a.window.decorView.findViewsOfType(SlimeLoader::class.java).single()
        assertEquals("slime hops while the source loads", View.VISIBLE, loader.visibility)
        loader.frozenTime = 1.1f
        save(a, "player-loading")
        fake.props["track-list"] = """[{"id":1,"type":"video","codec":"hevc","demux-w":3840,"demux-h":2160,"demux-fps":24,"selected":true},{"id":1,"type":"audio","codec":"eac3","demux-channel-count":6,"selected":true}]"""
        fake.emit("duration", 5400.0); fake.event(Mpv.EV_FILE_LOADED)
        fake.emit("time-pos", 2161.0); fake.emit("demuxer-cache-time", 2400.0)
        assertEquals(View.GONE, loader.visibility)
        fake.emit("paused-for-cache", true); assertEquals("buffering shows the slime", View.VISIBLE, loader.visibility)
        fake.emit("paused-for-cache", false); assertEquals(View.GONE, loader.visibility)
        fake.paused = true
        a.window.decorView.findViewsOfType(app.lumen.ui.Pill::class.java).single().show("Skipped sponsor · 0:42", 60_000)
        save(a, "player-controls")
    }

    @Test @Config(sdk = [34], qualifiers = "w412dp-h915dp-xxhdpi")
    fun library() {
        val app = org.robolectric.RuntimeEnvironment.getApplication() as LumenApp
        app.remember("file:///sdcard/Movies/Lanternfall.S01E07.mkv", "Lanternfall S01E07.mkv")
        app.remember("https://example.com/watch/night-ferry", "Night Ferry (web)")
        app.remember("file:///sdcard/Download/paper-comets.iso", "Paper Comets DVD")
        val a = Robolectric.buildActivity(MainActivity::class.java).also { controllers += it }.setup().get()
        save(a, "library-empty")
    }

    @Test @Config(sdk = [34], qualifiers = "w412dp-h915dp-xxhdpi")
    fun colourWheelRetintsLive() {
        val a = Robolectric.buildActivity(MainActivity::class.java).also { controllers += it }.setup().get()
        idle()
        a.window.decorView.findViewsOfType(IconButton::class.java).first { it.contentDescription == "Goo colour" }.performClick()
        idle()
        val d = org.robolectric.shadows.ShadowDialog.getLatestDialog() as android.app.AlertDialog
        val decor = d.window!!.decorView
        val wheel = decor.findViewsOfType(app.lumen.ui.ColorWheel::class.java).single()
        // drag to bubblegum: 330°, fairly vivid
        val r = minOf(wheel.width, wheel.height) / 2f - a.dp(19f)
        val ang = Math.toRadians(330.0)
        val x = wheel.width / 2f + (Math.cos(ang) * r * .6).toFloat(); val y = wheel.height / 2f + (Math.sin(ang) * r * .6).toFloat()
        val t0 = SystemClock.uptimeMillis()
        wheel.dispatchTouchEvent(MotionEvent.obtain(t0, t0, MotionEvent.ACTION_DOWN, x, y, 0))
        wheel.dispatchTouchEvent(MotionEvent.obtain(t0, t0 + 30, MotionEvent.ACTION_UP, x, y, 0))
        assertEquals(330f, Theme.hue, 1.5f)
        assertEquals(.6f, Theme.sat, .02f)
        idle()
        val b = Bitmap.createBitmap(decor.width, decor.height, Bitmap.Config.ARGB_8888); decor.draw(Canvas(b))
        File(out, "goo-picker.png").outputStream().use { b.compress(Bitmap.CompressFormat.PNG, 100, it) }
        decor.findViewsOfType(android.widget.TextView::class.java).first { it.text == "Use colour" }.performClick()
        idle()
        assertEquals(330f, LumenApp.of(a).prefs.getFloat("goo_hue", 0f), 1.5f)            // remembered for next launch
        save(a, "library-bubblegum")
    }
}
