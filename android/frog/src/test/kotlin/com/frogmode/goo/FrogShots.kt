package com.frogmode.goo

import android.graphics.Bitmap
import android.graphics.Canvas
import android.os.Looper
import android.view.View
import android.view.ViewGroup
import android.widget.ScrollView
import androidx.recyclerview.widget.RecyclerView
import com.frogmode.goo.ui.HeroPager
import org.junit.Assume.assumeTrue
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

/** Drives the real app against the real catalogues (-Pfrog.net=1) and saves screenshots for review. */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@LooperMode(LooperMode.Mode.PAUSED)
@Config(sdk = [34], application = FrogApp::class, qualifiers = "w412dp-h915dp-xxhdpi")
class FrogShots {
    private val out = File(System.getProperty("frog.shots") ?: "build/shots").apply { mkdirs() }

    @Before fun setUp() {
        android.animation.ValueAnimator::class.java.getMethod("setDurationScale", Float::class.javaPrimitiveType).invoke(null, 0f)
        org.robolectric.shadows.ShadowChoreographer.setPaused(true)
    }

    private fun pump(ms: Long) { val end = System.currentTimeMillis() + ms; while (System.currentTimeMillis() < end) { shadowOf(Looper.getMainLooper()).idleFor(java.time.Duration.ofMillis(20)); Thread.sleep(15) } }
    private fun until(secs: Int, cond: () -> Boolean): Boolean { val end = System.currentTimeMillis() + secs * 1000; while (System.currentTimeMillis() < end) { pump(100); if (cond()) return true }; return false }

    private fun <T : View> View.find(c: Class<T>): List<T> = buildList { if (c.isInstance(this@find)) add(c.cast(this@find)!!); if (this@find is ViewGroup) for (i in 0 until childCount) addAll(getChildAt(i).find(c)) }

    private fun shot(a: FrogActivity, name: String, full: Boolean = false) {
        pump(2500)                                                       // posters arrive
        val v = a.window.decorView
        val b = Bitmap.createBitmap(v.width, v.height, Bitmap.Config.ARGB_8888); v.draw(Canvas(b))
        File(out, "$name.png").outputStream().use { b.compress(Bitmap.CompressFormat.PNG, 100, it) }
        if (full) {
            val sv = v.find(ScrollView::class.java).firstOrNull { it.isShown } ?: return
            val child = sv.getChildAt(0)
            val h = minOf(child.height + sv.paddingTop + sv.paddingBottom, 9000)
            val fb = Bitmap.createBitmap(sv.width, h, Bitmap.Config.ARGB_8888); val c = Canvas(fb)
            a.root.background?.let { bg -> bg.setBounds(0, 0, sv.width, h); bg.draw(c) }
            c.translate(0f, sv.paddingTop.toFloat()); child.draw(c)
            File(out, "$name-full.png").outputStream().use { fb.compress(Bitmap.CompressFormat.PNG, 92, it) }
        }
    }

    private fun heroCount(a: FrogActivity) = a.window.decorView.find(HeroPager::class.java).firstOrNull { it.isShown }?.adapter?.itemCount ?: 0

    @Test fun tour() {
        assumeTrue(System.getProperty("frog.net") == "1")
        val a = Robolectric.buildActivity(FrogActivity::class.java).setup().get()
        for (m in Mode.entries) {
            a.setMode(m)
            println("$m loaded=${until(60) { heroCount(a) > 0 && a.window.decorView.find(RecyclerView::class.java).count { it.isShown } > 2 }} hero=${heroCount(a)}")
            shot(a, "home-${m.name.lowercase()}", full = m == Mode.ANIME || m == Mode.LIVE)
            if (m in setOf(Mode.ANIME, Mode.MUSIC, Mode.AUDIOBOOKS, Mode.LIVE)) {
                val hero = a.window.decorView.find(HeroPager::class.java).first { it.isShown }
                hero.getChildAt(0)?.performClick()
                pump(4000)
                shot(a, "detail-${m.name.lowercase()}", full = true)
                @Suppress("DEPRECATION") a.onBackPressed()
            }
        }
        a.setMode(Mode.ANIME); until(30) { heroCount(a) > 0 }
        // the frog switcher
        a.window.decorView.find(com.frogmode.goo.ui.FrogLogo::class.java).first { it.isShown }.performClick()
        shot(a, "switcher")
        for ((i, n) in listOf(1 to "search", 3 to "library", 4 to "settings")) { a.dock.select(i, user = true); shot(a, n) }
        // the black style: white goo on black
        a.dock.select(0, user = true); a.setBlack(true); until(30) { heroCount(a) > 0 }
        shot(a, "black-home")
        a.window.decorView.find(com.frogmode.goo.ui.FrogLogo::class.java).first { it.isShown }.performClick(); shot(a, "black-switcher")
        a.setMode(Mode.MUSIC); until(60) { heroCount(a) > 0 }; shot(a, "black-music")
        a.setBlack(false)
    }
}
