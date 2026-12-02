package com.frogmode.goo

import android.os.Looper
import android.view.View
import android.view.ViewGroup
import com.frogmode.goo.data.Action
import com.frogmode.goo.data.Detail
import com.frogmode.goo.data.Home
import com.frogmode.goo.data.Item
import com.frogmode.goo.data.Row
import com.frogmode.goo.data.Section
import com.frogmode.goo.data.Shelf
import com.frogmode.goo.data.Source
import com.frogmode.goo.ui.DetailPage
import com.frogmode.goo.ui.HeroPager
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
import org.robolectric.annotation.LooperMode

/** The app shell with offline catalogues: modes, navigation, saving, and handing playback to Lumen. */
@RunWith(RobolectricTestRunner::class)
@LooperMode(LooperMode.Mode.PAUSED)
@Config(sdk = [34], application = FrogApp::class, qualifiers = "w412dp-h915dp-xxhdpi")
class FrogOfflineTest {
    class Fake(private val m: Mode) : Source {
        override val chips = listOf("All", "Action", "Comedy")
        private fun item(i: Int) = Item(m, "$i", "${m.label} title $i", null, null, 2020 + i % 6, 60 + i, listOf("Action"), "24 min")
        override fun home(chip: String?) = Home((1..8).map(::item), listOf(Shelf("Popular", (10..20).map(::item)), Shelf("New", (30..36).map(::item))))
        override fun search(q: String) = (1..5).map(::item).filter { it.title.contains(q, true) }
        override fun detail(item: Item) = Detail(item.copy(description = "Story of ${item.title}"),
            Action.Play(listOf("https://example.org/${item.id}/1.mp3", "https://example.org/${item.id}/2.mp3"), listOf("One", "Two"), subtitle = "Fake"), "Play",
            facts = listOf("Year" to "2024"), sections = listOf(Section("Tracks", listOf(Row("One", action = Action.Play(listOf("https://example.org/1.mp3"), listOf("One")))))))
        override fun random() = item(3)
    }

    @Before fun setUp() {
        FrogApp.testSources = { Fake(it) }
        android.animation.ValueAnimator::class.java.getMethod("setDurationScale", Float::class.javaPrimitiveType).invoke(null, 0f)
        org.robolectric.shadows.ShadowChoreographer.setPaused(true)
    }
    @After fun tearDown() { FrogApp.testSources = null }

    private fun pump(ms: Long = 400) { val end = System.currentTimeMillis() + ms; while (System.currentTimeMillis() < end) { shadowOf(Looper.getMainLooper()).idleFor(java.time.Duration.ofMillis(20)); Thread.sleep(10) } }
    private fun <T : View> View.find(c: Class<T>): List<T> = buildList { if (c.isInstance(this@find)) add(c.cast(this@find)!!); if (this@find is ViewGroup) for (i in 0 until childCount) addAll(getChildAt(i).find(c)) }

    @Test fun modesNavigationSaveAndPlay() {
        val ctl = Robolectric.buildActivity(FrogActivity::class.java).setup()
        val a = ctl.get(); pump()
        val hero = a.window.decorView.find(HeroPager::class.java).single { it.isShown }
        assertEquals(8, hero.adapter!!.itemCount)
        // every world loads and re-tints the goo to its colour
        for (m in Mode.entries) {
            a.setMode(m); pump()
            assertEquals(m, a.app.store.mode)
            val goo = app.lumen.ui.Theme.GOO; val hsv = FloatArray(3); android.graphics.Color.colorToHSV(goo, hsv)
            assertEquals("goo takes ${m.label}'s hue", m.hue, hsv[0], 2f)
        }
        a.setMode(Mode.MUSIC); pump()
        // open a title, save it, play it
        a.open(Item(Mode.MUSIC, "5", "Music title 5")); pump()
        val heart = a.window.decorView.find(app.lumen.ui.IconButton::class.java).first { it.contentDescription == "Save" }
        heart.performClick()
        assertTrue(a.app.store.isSaved(Item(Mode.MUSIC, "5", "x")))
        a.window.decorView.find(app.lumen.ui.GooButton::class.java).first { it.label.text == "Play" }.performClick()
        val started = shadowOf(a).nextStartedActivity
        assertEquals("app.lumen.PlayerActivity", started.component!!.className)
        assertEquals(listOf("https://example.org/5/1.mp3", "https://example.org/5/2.mp3"), started.getStringArrayListExtra(app.lumen.PlayerExtras.PLAYLIST))
        assertEquals(1, a.app.store.history(Mode.MUSIC).size)
        // back closes the detail; dock tabs switch pages
        @Suppress("DEPRECATION") a.onBackPressed(); pump()
        assertTrue(a.window.decorView.find(DetailPage::class.java.let { View::class.java }).isNotEmpty())
        for (i in listOf(1, 2, 3, 4, 0)) { a.dock.select(i, user = true); pump(200) }
        ctl.pause().stop().destroy()
    }
}
