package com.frogmode.goo.ui

import android.graphics.drawable.GradientDrawable
import android.text.InputType
import android.view.Gravity
import android.view.View
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.HorizontalScrollView
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import app.lumen.ui.GooButton
import app.lumen.ui.GooDrawable
import app.lumen.ui.GooPanel
import app.lumen.ui.IconButton
import app.lumen.ui.RoundImage
import app.lumen.ui.Theme
import app.lumen.ui.gooButtons
import app.lumen.ui.gooDialog
import app.lumen.ui.gooTitle
import app.lumen.ui.showGooPicker
import app.lumen.ui.withAlpha
import coil.load
import com.frogmode.goo.FrogActivity
import com.frogmode.goo.Mode
import com.frogmode.goo.data.Action
import com.frogmode.goo.data.Detail
import com.frogmode.goo.data.Item
import com.frogmode.goo.data.Net

/**
 * A title: art as atmosphere, then a goo info sheet – the one solid goo action (play /
 * watch on / listen), a heart, trailer, where-to-watch links, facts, the story, and its
 * episodes / tracks / chapters.
 */
class DetailPage(act: FrogActivity, private val item: Item) : ScrollPage(act, edgeToEdge = true) {
    private val src = act.app.source(item.mode)
    private val actions = LinearLayout(act).apply { gravity = Gravity.CENTER_VERTICAL }
    private val rest = LinearLayout(act).apply { orientation = LinearLayout.VERTICAL }
    private val desc = text(act, 15f, withAlpha(Theme.TEXT, .9f), Fonts.body, 6).apply { setLineSpacing(0f, 1.25f) }
    private var detail: Detail? = null

    init {
        val w = act.resources.displayMetrics.widthPixels
        val heroH = (w * .62f).toInt()
        // backdrop with a fade into the pond
        body.addView(FrameLayout(act).apply {
            val art = RoundImage(act, 0f).apply { scaleType = ImageView.ScaleType.CENTER_CROP; alpha = .85f; load(item.backdrop ?: item.poster) { crossfade(false) } }
            addView(art, FrameLayout.LayoutParams(-1, -1))
            addView(View(act).apply { background = GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, intArrayOf(withAlpha(Theme.POND[2], .35f), withAlpha(Theme.POND[1], .2f), Theme.POND[1])) }, FrameLayout.LayoutParams(-1, -1))
            addView(IconButton(act, "chevron", resting = .45f).apply { contentDescription = "Back"; setOnClickListener { @Suppress("DEPRECATION") act.onBackPressed() } },
                FrameLayout.LayoutParams(px(50f), px(50f)).apply { setMargins(px(10f), act.topInset + px(8f), 0, 0) })
        }, lp(-1, heroH + act.topInset))                                         // art runs up under the status bar
        // poster + title block, overlapping the backdrop
        body.addView(LinearLayout(act).apply {
            gravity = Gravity.BOTTOM; setPadding(px(16f), 0, px(16f), 0)
            val pw = px(if (item.mode.posterRatio() < 1.2f) 120f else 108f)
            val poster = if (item.mode == Mode.LIVE) LiveArt(act).also { loadArt(it, item) } else RoundImage(act, px(14f).toFloat()).apply { scaleType = ImageView.ScaleType.CENTER_CROP; load(item.poster) { crossfade(false) } }
            addView(GooPanel(act, px(18f).toFloat(), GooPanel.Kind.Sheet, glassOver = true).apply { setPadding(px(5f), px(5f), px(5f), px(5f)); addView(poster, lp(-1, ((pw - px(10f)) * item.mode.posterRatio()).toInt())) }, lp(pw, -2))
            addView(LinearLayout(act).apply {
                orientation = LinearLayout.VERTICAL; setPadding(px(14f), 0, 0, px(4f))
                addView(text(act, 13f, Theme.GOO, Fonts.mono).apply { text = "——  ${item.mode.eyebrow}"; letterSpacing = .2f })
                addView(text(act, 26f, Theme.TEXT, Fonts.display, 4).apply { text = item.title; setLineSpacing(0f, 1.02f); setPadding(0, px(6f), 0, px(6f)) })
                addView(text(act, 13.5f, Theme.MUTED, Fonts.body, 2).apply { text = item.metaLine() })
            }, lp(0, -2, 1f))
        }, lp(-1, -2, t = -px(70f)))
        body.addView(actions, lp(-1, -2, l = px(16f), t = px(16f), r = px(16f)))
        if (!item.description.isNullOrBlank()) desc.text = item.description else desc.visibility = View.GONE
        body.addView(desc, lp(-1, -2, l = px(18f), t = px(14f), r = px(18f)))
        desc.setOnClickListener { desc.maxLines = if (desc.maxLines == 6) Int.MAX_VALUE else 6 }
        body.addView(rest)
        renderActions(null)
        rest.addView(loading(act))
        load()
    }

    private fun load(): kotlinx.coroutines.Job = act.io({ src.detail(item) }) { r ->
        rest.removeAllViews()
        r.onFailure { rest.addView(errorCard(act, item.title) { rest.removeAllViews(); rest.addView(loading(act)); load() }) }
        r.onSuccess { render(it) }
    }

    private fun renderActions(d: Detail?) {
        actions.removeAllViews()
        val primary = d?.primary
        actions.addView(GooButton(act, d?.primaryLabel ?: "Loading…", primary = true) { act.run(primary, d?.item ?: item) }.apply {
            label.typeface = Fonts.title; label.textSize = 16f; isEnabled = primary != null; alpha = if (primary != null || d == null) 1f else .6f
        }, lp(0, -2, 1f))
        val heart = IconButton(act, if (act.app.store.isSaved(item)) "heart" else "heart-o", resting = .4f).apply { contentDescription = "Save"; checked = act.app.store.isSaved(item) }
        heart.setOnClickListener { val on = act.app.store.toggleSave(d?.item ?: item); heart.icon = if (on) "heart" else "heart-o"; heart.checked = on; act.toast(if (on) "Saved to your library" else "Removed") }
        actions.addView(heart, lp(px(54f), px(54f), l = px(8f)))
        d?.trailer?.let { t -> actions.addView(IconButton(act, "film", resting = .4f).apply { contentDescription = "Trailer"; setOnClickListener { act.run(t, d.item) } }, lp(px(54f), px(54f))) }
    }

    private fun render(d: Detail) {
        detail = d
        renderActions(d)
        d.item.description?.takeIf { it.isNotBlank() }?.let { desc.text = it; desc.visibility = View.VISIBLE }
        if (d.links.isNotEmpty()) {
            val row = LinearLayout(act).apply { setPadding(px(14f), 0, px(14f), 0) }
            d.links.forEach { l -> row.addView(GooButton(act, l.label + "  ↗") { act.run(l) }.apply { label.textSize = 13.5f; minimumHeight = px(44f) }, lp(-2, -2, r = px(8f))) }
            rest.addView(HorizontalScrollView(act).apply { isHorizontalScrollBarEnabled = false; addView(row) }, lp(-1, -2, t = px(16f)))
        }
        if (d.facts.isNotEmpty()) rest.addView(GooPanel(act, px(18f).toFloat(), GooPanel.Kind.Sheet).apply {
            orientation = LinearLayout.VERTICAL; setPadding(px(16f), px(12f), px(16f), px(12f))
            d.facts.forEach { (k, v) -> addView(LinearLayout(act).apply {
                setPadding(0, px(5f), 0, px(5f))
                addView(text(act, 12.5f, Theme.MUTED, Fonts.mono).apply { text = k.uppercase(); letterSpacing = .12f }, lp(px(110f), -2))
                addView(text(act, 14f, Theme.TEXT, Fonts.body, 2).apply { text = v }, lp(0, -2, 1f))
            }) }
        }, lp(-1, -2, l = px(14f), t = px(16f), r = px(14f)))
        for (s in d.sections) {
            if (s.items.isNotEmpty()) {
                rest.addView(shelfHeader(act, s.title) { act.push(GridPage(act, item.mode, s.title, s.items)) })
                rest.addView(ShelfView(act, item.mode, act::open).apply { set(s.items) }, lp(-1, -2))
            } else if (s.rows.isNotEmpty()) {
                rest.addView(shelfHeader(act, "${s.title} · ${s.rows.size}", null))
                val shown = s.rows.take(40)
                shown.forEach { r -> rest.addView(rowView(act, r, onDownload = { row -> row.download?.let { (u, n) -> act.download(u, n) } }) {
                    if (item.mode == Mode.MUSIC && r.action is Action.Play) trackMenu(r.action, r.title) else act.run(r.action, d.item)
                }) }
                if (s.rows.size > shown.size) rest.addView(text(act, 13f, Theme.MUTED, Fonts.mono).apply { text = "+ ${s.rows.size - shown.size} more · play all from the top"; setPadding(px(20f), px(8f), px(20f), 0) })
            }
        }
    }

    /** Music rows: play now, or add the track to one of your playlists. */
    private fun trackMenu(a: Action.Play, title: String) {
        val pls = act.app.store.playlists()
        if (pls.isEmpty()) { act.run(a, detail?.item ?: item); return }
        gooDialog(act) { sheet, close ->
            sheet.addView(gooTitle(act, title))
            sheet.addView(gooButtons(act, "Add to playlist" to { close(); pickPlaylist(a.urls[a.index], title) }, "Play" to { close(); act.run(a, detail?.item ?: item) }))
        }.show()
    }

    private fun pickPlaylist(url: String, title: String) = gooDialog(act) { sheet, close ->
        sheet.addView(gooTitle(act, "Add to playlist"))
        act.app.store.playlists().forEach { p -> sheet.addView(GooButton(act, p.name) { act.app.store.addToPlaylist(p.name, url, title); close(); act.toast("Added to ${p.name}") }, lp(-1, -2, t = px(8f))) }
        sheet.addView(gooButtons(act, "Cancel" to close))
    }.show()
}

// ======================================================================== settings ==

/** Settings as tiles of goo, like the original: Player, Look, Sources, Data, About. */
class SettingsPage(act: FrogActivity) : ScrollPage(act) {
    init {
        body.addView(pageTitle(act, "Settings"))
        val tiles = listOf(Triple("play", "Player", ::player), Triple("palette", "Look", ::look), Triple("plus", "Sources", ::sources), Triple("grid", "Data", ::data), Triple("info", "About", ::about))
        tiles.chunked(2).forEach { pair ->
            body.addView(LinearLayout(act).apply {
                setPadding(px(14f), 0, px(14f), px(12f))
                pair.forEachIndexed { i, (icon, label, fn) ->
                    addView(GooPanel(act, px(22f).toFloat(), GooPanel.Kind.Sheet).apply {
                        orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER; isClickable = true; isFocusable = true; contentDescription = label
                        setPadding(0, px(26f), 0, px(26f))
                        addView(IconButton(act, icon).apply { isClickable = false; isFocusable = false; checked = true }, lp(px(48f), px(48f)))
                        addView(text(act, 17f, Theme.TEXT, Fonts.title).apply { text = label; gravity = Gravity.CENTER; setPadding(0, px(10f), 0, 0) }, lp(-1, -2))
                        setOnClickListener { fn() }
                    }, lp(0, -2, 1f, l = if (i == 1) px(12f) else 0))
                }
                if (pair.size == 1) addView(View(act), lp(0, 1, 1f, l = px(12f)))
            })
        }
    }

    private fun toggle(label: String, on: Boolean, set: (Boolean) -> Unit): View = LinearLayout(act).apply {
        gravity = Gravity.CENTER_VERTICAL; setPadding(0, px(8f), 0, px(8f)); isClickable = true
        val t = text(act, 15f, Theme.TEXT, Fonts.body, 2).apply { text = label }
        val dot = IconButton(act, if (on) "check" else "plus").apply { isClickable = false; isFocusable = false; checked = on }
        addView(t, lp(0, -2, 1f)); addView(dot, lp(px(40f), px(40f)))
        var state = on
        setOnClickListener { state = !state; dot.icon = if (state) "check" else "plus"; dot.checked = state; set(state) }
    }

    private fun player() = gooDialog(act) { sheet, close ->
        val p = act.app.prefs
        sheet.addView(gooTitle(act, "Player", "Everything plays in Lumen: hardware decoding, any format, ad-stripped streams."))
        sheet.addView(toggle("Block ads in streams", act.app.adblock.enabled) { act.app.adblock.enabled = it; p.edit().putBoolean("adblock", it).apply() }, lp(-1, -2, t = px(12f)))
        sheet.addView(toggle("Native HDR output", p.getBoolean("hdr_passthrough", true)) { p.edit().putBoolean("hdr_passthrough", it).apply() })
        sheet.addView(gooButtons(act, "Done" to close))
    }.show()

    private fun look() = gooDialog(act) { sheet, close ->
        val m = act.mode
        sheet.addView(gooTitle(act, "Look", "Each world has its own goo. Tint ${m.label} your way, or put it back."))
        sheet.addView(toggle("Black style · white goo on black", act.app.store.black) { act.setBlack(it) }, lp(-1, -2, t = px(10f)))
        sheet.addView(toggle("Calmer motion", act.app.store.reduceMotion) { act.app.store.reduceMotion = it })
        sheet.addView(gooButtons(act, "Reset ${m.label}" to { act.app.store.setHue(m, null); act.retint(); close() }, "Colour wheel" to {
            close(); showGooPicker(act) { act.app.store.setHue(m, app.lumen.ui.Theme.hue); act.root.background = app.lumen.ui.pondBackground() }
        }))
    }.show()

    private fun sources() = gooDialog(act) { sheet, close ->
        val st = act.app.store
        sheet.addView(gooTitle(act, "Sources", "Live TV country, and your own M3U playlists (one link per line)."))
        val country = field(st.country, "Country code (US, GB, JP…)").apply { inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS }
        val lists = field(st.iptvPlaylists.joinToString("\n"), "https://…/playlist.m3u").apply { isSingleLine = false; minLines = 3; inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_MULTI_LINE or InputType.TYPE_TEXT_VARIATION_URI }
        sheet.addView(country, lp(-1, -2, t = px(12f))); sheet.addView(lists, lp(-1, -2, t = px(10f)))
        sheet.addView(text(act, 12.5f, Theme.MUTED, Fonts.body, 6).apply { text = "Catalogues: AniList, TVmaze, Apple charts, iptv-org, the Internet Archive (LibriVox, Live Music Archive, netlabels) and artists' own Bandcamp pages."; setPadding(0, px(10f), 0, 0) })
        sheet.addView(gooButtons(act, "Cancel" to close, "Save" to {
            st.country = country.text.toString().trim().uppercase().take(2).ifBlank { "US" }
            st.iptvPlaylists = lists.text.toString().lines().map { it.trim() }.filter { it.startsWith("http") }
            close(); act.toast("Saved · Live TV reloads with your playlists")
        }))
    }.show()

    private fun field(v: String, hint: String) = EditText(act).apply {
        setText(v); this.hint = hint; textSize = 15f; setTextColor(Theme.TEXT); setHintTextColor(withAlpha(Theme.MUTED, .8f)); typeface = Fonts.body
        background = GooDrawable(px(16f).toFloat(), { withAlpha(Theme.GLINT, .08f) }, { withAlpha(Theme.GOO, .45f) }, px(1.5f).toFloat())
        setPadding(px(14f), px(12f), px(14f), px(12f))
    }

    private fun data() = gooDialog(act) { sheet, close ->
        sheet.addView(gooTitle(act, "Data", "Catalogue cache: %.1f MB".format(Net.cacheBytes() / 1e6)))
        sheet.addView(gooButtons(act, "Clear history" to { act.app.prefs.edit().apply(); act.getSharedPreferences("frog", 0).edit().remove("history").apply(); act.toast("History cleared") },
            "Clear cache" to { Net.clearCache(); close(); act.toast("Cache cleared") }))
    }.show()

    private fun about() = gooDialog(act) { sheet, close ->
        sheet.addView(gooTitle(act, "FrogMode Goo", "2.0 · plays with Lumen"))
        sheet.addView(text(act, 13f, Theme.MUTED, Fonts.body, 0).apply {
            setLineSpacing(0f, 1.25f); setPadding(0, px(10f), 0, 0)
            text = "Data: AniList · TVmaze (CC BY-SA) · Apple iTunes charts · iptv-org (public channel index) · Internet Archive: LibriVox (public domain), Live Music Archive, netlabels · Bandcamp artist pages. " +
                "Artist directory: MusicBrainz + Wikidata (CC0).\nFonts: Chakra Petch, Share Tech Mono, Inter (SIL OFL).\nPlayer: Lumen on mpv + FFmpeg (LGPL)."
        })
        sheet.addView(gooButtons(act, "Close" to close))
    }.show()
}
