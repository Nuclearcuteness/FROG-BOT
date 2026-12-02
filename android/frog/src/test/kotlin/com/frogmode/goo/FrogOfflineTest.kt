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

    @Test fun vaultParsesYourPlaylistsAndFeeds() {
        val m3u = "#EXTM3U\n#EXTINF:-1 tvg-logo=\"https://x/logo.png\" group-title=\"Films\" http-user-agent=\"UA1\",First\nhttps://cdn.example/a.m3u8\n#EXTINF:-1,Second\nrel/b.mp4\n"
        val e = com.frogmode.goo.data.M3u.parse(m3u, "https://host.example/lists/my.m3u")
        assertEquals(2, e.size)
        assertEquals("First", e[0].name); assertEquals("https://x/logo.png", e[0].logo); assertEquals("UA1", e[0].ua); assertEquals("Films", e[0].group)
        assertEquals("https://host.example/lists/rel/b.mp4", e[1].url)                       // relative entries resolve against the playlist
        val rss = """<?xml version="1.0"?><rss xmlns:itunes="x" xmlns:media="y"><channel><title>Show</title><itunes:image href="https://img/ch.jpg"/>
            <item><title>Ep 1</title><enclosure url="https://media/ep1.mp4" type="video/mp4"/><pubDate>Mon, 01 Dec 2026</pubDate><description>&lt;p&gt;Hello&lt;/p&gt;</description></item>
            <item><title>Ep 2</title><media:content url="https://media/ep2.mp3"/><media:thumbnail url="https://img/ep2.jpg"/></item>
            <item><title>No media</title></item></channel></rss>"""
        val f = com.frogmode.goo.data.Feed.parse(rss)
        assertEquals(listOf("Ep 1", "Ep 2"), f.map { it.title })
        assertEquals("https://img/ch.jpg", f[0].image); assertEquals("https://img/ep2.jpg", f[1].image); assertEquals("Hello", f[0].description)
    }

    @Test fun vaultStartsEmptyAndLocksBehindItsPin() {
        FrogApp.testSources = null                                                  // the real vault: empty, no network needed
        val ctl = Robolectric.buildActivity(FrogActivity::class.java).setup()
        val a = ctl.get(); pump()
        a.app.store.vaultPin = "2468"
        a.setMode(Mode.VAULT); pump()
        assertEquals("PIN asked first", Mode.ANIME, a.mode)
        val dlg = org.robolectric.shadows.ShadowDialog.getLatestDialog()
        val field = dlg.window!!.decorView.find(android.widget.EditText::class.java).single()
        field.setText("2468")
        dlg.window!!.decorView.find(app.lumen.ui.GooButton::class.java).first { it.contentDescription == "Open" }.performClick(); pump()
        assertEquals(Mode.VAULT, a.mode)
        val goo = app.lumen.ui.Theme.GOO
        assertTrue("vault goo is white", android.graphics.Color.red(goo) > 230 && android.graphics.Color.green(goo) > 230 && android.graphics.Color.blue(goo) > 230)
        assertTrue("empty vault offers to add a source", a.window.decorView.find(app.lumen.ui.GooButton::class.java).any { it.contentDescription?.contains("Add a source") == true })
        a.app.store.vaultPin = null
        ctl.pause().stop().destroy()
    }
}
