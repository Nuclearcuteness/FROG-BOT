package com.frogmode.goo.ui

import android.annotation.SuppressLint
import android.text.InputType
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import app.lumen.ui.GooButton
import app.lumen.ui.GooDrawable
import app.lumen.ui.GooPanel
import app.lumen.ui.IconButton
import app.lumen.ui.RoundImage
import app.lumen.ui.SlimeLoader
import app.lumen.ui.Theme
import app.lumen.ui.gooButtons
import app.lumen.ui.gooDialog
import app.lumen.ui.gooTitle
import app.lumen.ui.withAlpha
import coil.load
import com.frogmode.goo.FrogActivity
import com.frogmode.goo.Mode
import com.frogmode.goo.data.Action
import com.frogmode.goo.data.Home
import com.frogmode.goo.data.Item
import com.frogmode.goo.data.Row
import com.frogmode.goo.data.Shelf
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/** A screen in a dock tab's stack. */
abstract class Page(val act: FrogActivity) {
    abstract val view: View
    open fun onShow() {}
    open fun onInsets() {}
    open fun onModeChanged() {}
    open fun onDestroy() {}
    protected val c get() = act
    protected fun px(v: Float) = act.px(v)
}

/** Vertical page body: scrolls, clears the status bar and the floating dock. */
open class ScrollPage(act: FrogActivity, private val edgeToEdge: Boolean = false) : Page(act) {
    protected val body = LinearLayout(act).apply { orientation = LinearLayout.VERTICAL }
    final override val view: View = ScrollView(act).apply { isVerticalScrollBarEnabled = false; overScrollMode = View.OVER_SCROLL_NEVER; addView(body); clipToPadding = false }
    init { pad() }
    private fun pad() = view.setPadding(0, if (edgeToEdge) 0 else act.topInset, 0, act.dockSpace)
    override fun onInsets() = pad()
}

/** The goo blob that floats while something loads. */
fun loading(c: android.content.Context): View = FrameLayout(c).apply {
    addView(SlimeLoader(c).apply { contentDescription = "Loading" }, FrameLayout.LayoutParams(c.px(96f), c.px(96f), Gravity.CENTER))
    layoutParams = LinearLayout.LayoutParams(-1, c.px(260f))
}

/** "Couldn't load" card with a retry button. */
fun errorCard(c: android.content.Context, what: String, retry: () -> Unit): View = GooPanel(c, c.px(22f).toFloat(), GooPanel.Kind.Sheet).apply {
    orientation = LinearLayout.VERTICAL; setPadding(c.px(20f), c.px(18f), c.px(20f), c.px(18f))
    addView(text(c, 18f, Theme.TEXT, Fonts.display).apply { text = "Can't reach $what" })
    addView(text(c, 14f, Theme.MUTED, Fonts.body, 3).apply { text = "Check your connection. Anything you've opened before still works offline."; setPadding(0, c.px(6f), 0, 0) })
    addView(gooButtons(c, "Try again" to retry))
    layoutParams = LinearLayout.LayoutParams(-1, -2).apply { setMargins(c.px(16f), c.px(16f), c.px(16f), 0) }
}

// =========================================================================== home ==

/** A mode's home: frog header, mode switcher, genre chips, feature cards, shelves. */
class HomePage(act: FrogActivity, private val mode: Mode) : ScrollPage(act) {
    private val src = act.app.source(mode)
    private val logo = FrogLogo(act, mode)
    private val switcher = LinearLayout(act).apply { visibility = View.GONE }
    private val chips = ChipRow(act) { load(it) }
    private val hero = HeroPager(act, mode, act::open) { beads.select(it) }
    private val beads = PageBeads(act)
    private val clock = text(act, 12f, Theme.MUTED, Fonts.mono).apply { letterSpacing = .18f }
    private val shelves = LinearLayout(act).apply { orientation = LinearLayout.VERTICAL }
    private val bell = IconButton(act, "bell", resting = .32f)
    private var chip: String? = null
    /** One recycled-tile pool for every shelf on this page: scrolling shelves never inflate new tiles. */
    private val pool = RecyclerView.RecycledViewPool().apply { setMaxRecycledViews(0, 40) }

    init {
        // header
        body.addView(LinearLayout(act).apply {
            gravity = Gravity.CENTER_VERTICAL; setPadding(px(14f), px(12f), px(10f), px(10f))
            addView(logo, lp(px(62f), px(62f)))
            addView(text(act, 25f, Theme.TEXT, Fonts.display).apply {
                text = frogTitle(act, mode, Theme.GOO); ellipsize = null
                setAutoSizeTextTypeUniformWithConfiguration(15, 25, 1, android.util.TypedValue.COMPLEX_UNIT_SP)        // FROG AUDIOBOOKS fits
            }, lp(0, px(40f), 1f, l = px(10f)))
            if (mode == Mode.VAULT) {
                addView(IconButton(act, "plus", resting = .32f).apply { contentDescription = "Add a source"; setOnClickListener { addSource() } }, lp(px(50f), px(50f)))
                addView(IconButton(act, "lock", resting = .32f).apply { contentDescription = "Vault PIN"; setOnClickListener { pinSettings() } }, lp(px(50f), px(50f)))
            } else addView(bell.apply { contentDescription = "What's new"; setOnClickListener { updatesSheet() } }, lp(px(50f), px(50f)))
            addView(IconButton(act, "dice", resting = .32f).apply { contentDescription = "Surprise me"; setOnClickListener { dice() } }, lp(px(50f), px(50f)))
            if (mode.calendar) addView(IconButton(act, "calendar", resting = .32f).apply { contentDescription = "Schedule"; setOnClickListener { act.push(SchedulePage(act, mode)) } }, lp(px(50f), px(50f)))
        })
        logo.setOnClickListener { toggleSwitcher() }
        buildSwitcher()
        body.addView(switcher, lp(-1, -2))
        body.addView(chips, lp(-1, -2, b = px(14f)))
        body.addView(hero, lp(-1, -2))
        body.addView(LinearLayout(act).apply {
            gravity = Gravity.CENTER_VERTICAL; setPadding(0, px(14f), px(20f), 0)
            addView(beads, lp(0, -2, 1f)); addView(clock)
        })
        body.addView(shelves, lp(-1, -2))
        chips.set(src.chips, null)
        val cached = act.app.cachedHome(mode, null)
        when {
            cached != null -> { render(cached, seed = false); if (!act.app.homeIsFresh(mode, null)) load(null, quiet = true) }
            else -> { src.seed()?.let { render(it, seed = true) }; load(null) }
        }
    }


    override fun onShow() { clock.text = "SYS  " + SimpleDateFormat("HH:mm", Locale.US).format(Date()) }

    private fun buildSwitcher() {
        switcher.removeAllViews()
        val grid = android.widget.GridLayout(act).apply { columnCount = 4; setPadding(px(10f), 0, px(10f), px(8f)) }
        for (m in Mode.entries) {
            grid.addView(LinearLayout(act).apply {
                orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER_HORIZONTAL; setPadding(px(4f), px(4f), px(4f), px(8f))
                val f = FrogLogo(act, m, styled = false).apply { setOnClickListener { boing(); act.setMode(m) } }
                addView(f, lp(px(58f), px(58f)))
                addView(text(act, 11.5f, if (m == mode) Theme.GOO else Theme.MUTED, Fonts.mono).apply { text = m.label.uppercase(); letterSpacing = .1f })
                if (m == mode) addView(GooBar(act).apply { rotation = 90f }, lp(px(5f), px(22f)))
            }, android.widget.GridLayout.LayoutParams().apply { width = (act.resources.displayMetrics.widthPixels - px(28f)) / 4 })
        }
        switcher.addView(grid)
    }

    private fun toggleSwitcher() {
        logo.boing()
        val open = switcher.visibility != View.VISIBLE
        switcher.visibility = if (open) View.VISIBLE else View.GONE
        if (open) { switcher.alpha = 0f; switcher.translationY = -px(12f).toFloat(); switcher.animate().alpha(1f).translationY(0f).setDuration(200).start() }
    }

    private fun load(ch: String?, quiet: Boolean = false) {
        chip = ch
        act.app.cachedHome(mode, ch)?.takeIf { !quiet }?.let { render(it, seed = !act.app.homeIsFresh(mode, ch)) }
        if (shelves.childCount == 0) shelves.addView(loading(act))
        act.io({ act.app.loadHome(mode, ch) }) { r ->
            r.onSuccess { if (ch == chip) { render(it, seed = false); act.app.prewarm(mode) } }.onFailure {
                if (quiet) return@onFailure
                if (shelves.childCount <= 1) { shelves.removeAllViews(); shelves.addView(errorCard(act, mode.label) { load(chip) }) }
                else act.toast("Offline · showing what's saved")
            }
        }
    }

    private fun render(h: Home, seed: Boolean) {
        hero.set(h.hero); beads.count = h.hero.size; beads.select(0)
        shelves.removeAllViews()
        val history = act.app.store.history(mode)
        if (history.isNotEmpty()) addShelf(Shelf(if (mode in setOf(Mode.MUSIC, Mode.AUDIOBOOKS)) "Continue listening" else "Continue", history))
        if (mode == Mode.MUSIC) addPlaylists()
        if (mode == Mode.VAULT) vaultSources(h)
        h.shelves.forEach(::addShelf)
        val saved = act.app.store.saved(mode)
        if (saved.isNotEmpty()) addShelf(Shelf("My list", saved))
        if (seed) shelves.addView(loading(act))
        bell.checked = act.app.store.saved(mode).isNotEmpty()
    }

    private fun addShelf(s: Shelf) {
        if (s.items.isEmpty()) return
        shelves.addView(shelfHeader(act, s.title) { act.push(GridPage(act, mode, s.title, s.items)) })
        shelves.addView(ShelfView(act, mode, act::open).apply { setRecycledViewPool(pool); set(s.items) }, lp(-1, -2))
    }

    private fun addPlaylists() {
        shelves.addView(shelfHeader(act, "My playlists", null))
        val row = LinearLayout(act).apply { setPadding(px(16f), 0, px(16f), 0) }
        for (pl in act.app.store.playlists()) row.addView(GooButton(act, "${pl.name} · ${pl.tracks.size}") {
            act.run(Action.Play(pl.tracks.map { it.first }, pl.tracks.map { it.second }, subtitle = pl.name))
        }, lp(-2, -2, r = px(8f)))
        row.addView(GooButton(act, "+  New playlist") { newPlaylist() })
        shelves.addView(android.widget.HorizontalScrollView(act).apply { isHorizontalScrollBarEnabled = false; addView(row) })
    }

    private fun newPlaylist() = app.lumen.ui.gooPrompt(act, "New playlist", "Name", "Create") { name ->
        act.app.store.savePlaylists(act.app.store.playlists() + com.frogmode.goo.data.Store.Playlist(name, emptyList()))
        act.toast("Playlist “$name” · add tracks from any album"); render(Home(emptyList(), emptyList()), false); load(chip)
    }

    // ---- the vault ------------------------------------------------------------------------
    /** Your sources as goo chips (tap to open, long-press to remove), plus the empty state. */
    private fun vaultSources(h: Home) {
        val srcs = act.app.store.vaultSources()
        shelves.addView(shelfHeader(act, "Your sources", null))
        if (srcs.isEmpty()) {
            shelves.addView(LinearLayout(act).apply {
                orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER_HORIZONTAL; setPadding(px(28f), px(12f), px(28f), px(8f))
                addView(SlimeLoader(act, morph = .05f, speed = 1.1f, idleSeconds = 5f).apply { isClickable = true; setOnClickListener { jiggle() } }, lp(px(120f), px(120f)))
                addView(text(act, 15f, Theme.MUTED, Fonts.body, 5).apply { gravity = Gravity.CENTER; setPadding(0, px(12f), 0, px(14f))
                    text = "Nothing here yet. Add an M3U playlist, a media feed, a direct video or audio link, or any web page with a video." })
                addView(GooButton(act, "+  Add a source", primary = true) { addSource() })
            })
            return
        }
        val row = LinearLayout(act).apply { setPadding(px(16f), 0, px(16f), 0) }
        for (s in srcs) row.addView(GooButton(act, s.name) { chips.set(chips.chips, s.name); load(s.name) }.apply {
            setOnLongClickListener { removeSource(s); true }; contentDescription = "${s.name}, long-press to remove"
        }, lp(-2, -2, r = px(8f)))
        row.addView(GooButton(act, "+  Add") { addSource() })
        shelves.addView(android.widget.HorizontalScrollView(act).apply { isHorizontalScrollBarEnabled = false; addView(row) })
        if (h.shelves.isEmpty() && h.hero.isEmpty()) shelves.addView(text(act, 14f, Theme.MUTED, Fonts.body, 3).apply { text = "Couldn't read anything playable from your sources yet."; setPadding(px(20f), px(14f), px(20f), 0) })
    }

    private fun addSource() = gooDialog(act) { sheet, close ->
        sheet.addView(gooTitle(act, "Add a source", "M3U / M3U8 playlist, RSS or podcast-style feed, a direct media link, or a web page."))
        val name = vaultField("Name"); val url = vaultField("https://…").apply { inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_URI }
        sheet.addView(name, lp(-1, -2, t = px(12f))); sheet.addView(url, lp(-1, -2, t = px(10f)))
        sheet.addView(gooButtons(act, "Cancel" to close, "Add" to {
            val u = url.text.toString().trim()
            if (!u.startsWith("http")) { act.toast("Add a full link (https://…)") } else {
                val n = name.text.toString().trim().ifBlank { android.net.Uri.parse(u).host ?: "Source" }
                act.app.store.setVaultSources(act.app.store.vaultSources().filterNot { it.url == u } + com.frogmode.goo.data.Store.VaultSource(n, u))
                close(); act.app.forgetHome(mode); chips.set(src.chips, null); load(null); act.toast("Added · $n")
            }
        }))
    }.show()

    private fun removeSource(s: com.frogmode.goo.data.Store.VaultSource) = gooDialog(act) { sheet, close ->
        sheet.addView(gooTitle(act, "Remove ${s.name}?", s.url))
        sheet.addView(gooButtons(act, "Keep" to close, "Remove" to {
            act.app.store.setVaultSources(act.app.store.vaultSources().filterNot { it.url == s.url })
            close(); act.app.forgetHome(mode); chips.set(src.chips, null); load(null)
        }))
    }.show()

    private fun pinSettings() = gooDialog(act) { sheet, close ->
        val has = act.app.store.vaultPin != null
        sheet.addView(gooTitle(act, "Vault PIN", if (has) "The vault asks for this PIN once each time the app starts." else "Set a PIN and the vault asks for it once each time the app starts."))
        val pin = vaultField("4–8 digits").apply { inputType = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_VARIATION_PASSWORD }
        sheet.addView(pin, lp(-1, -2, t = px(12f)))
        sheet.addView(gooButtons(act, *(listOfNotNull(if (has) "Remove PIN" to { act.app.store.vaultPin = null; close(); act.toast("PIN removed") } else null,
            "Cancel" to close, "Save" to {
                val v = pin.text.toString().trim()
                if (v.length !in 4..8) act.toast("Use 4 to 8 digits") else { act.app.store.vaultPin = v; close(); act.toast("Vault PIN set") }
            })).toTypedArray()))
    }.show()

    private fun vaultField(hint: String) = EditText(act).apply {
        this.hint = hint; setSingleLine(); textSize = 15f; setTextColor(Theme.TEXT); setHintTextColor(withAlpha(Theme.MUTED, .8f)); typeface = Fonts.body
        background = GooDrawable(px(16f).toFloat(), { withAlpha(Theme.GLINT, .08f) }, { withAlpha(Theme.GOO, .45f) }, px(1.5f).toFloat())
        setPadding(px(14f), px(12f), px(14f), px(12f))
    }

    private fun dice() = act.io({ src.random() }) { r -> r.getOrNull()?.let(act::open) ?: act.toast("The dice rolled off the table · try again") }

    private fun updatesSheet() {
        val saved = act.app.store.saved(mode)
        val d = gooDialog(act) { sheet, close ->
            sheet.addView(gooTitle(act, "What's new", if (saved.isEmpty()) "Save titles with ♥ and their new episodes show up here." else "For the ${saved.size} titles in your list"))
            val list = LinearLayout(act).apply { orientation = LinearLayout.VERTICAL }
            sheet.addView(list, lp(-1, -2, t = px(10f)))
            if (saved.isNotEmpty()) {
                list.addView(SlimeLoader(act), lp(px(64f), px(64f)))
                act.io({ src.updates(saved) }) { r ->
                    list.removeAllViews()
                    val rows = r.getOrDefault(emptyList())
                    if (rows.isEmpty()) list.addView(text(act, 14f, Theme.MUTED).apply { text = "Nothing new yet." })
                    rows.forEach { row -> list.addView(rowView(act, row) { close(); act.run(row.action) }) }
                }
            }
            sheet.addView(gooButtons(act, "Close" to close))
        }
        d.show()
    }

    override fun onDestroy() {}
}

/** One list row in goo: thumbnail, title, subtitle, trailing text, optional download. */
fun rowView(act: FrogActivity, r: Row, onDownload: ((Row) -> Unit)? = null, onTap: () -> Unit): View = GooPanel(act, act.px(16f).toFloat(), GooPanel.Kind.Sheet).apply {
    orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL; isClickable = r.action != null; isFocusable = r.action != null
    setPadding(act.px(12f), act.px(10f), act.px(8f), act.px(10f))
    if (r.image != null) addView(RoundImage(act, act.px(10f).toFloat()).apply { scaleType = ImageView.ScaleType.CENTER_CROP; load(r.image) { crossfade(false) } }, lp(act.px(72f), act.px(46f), r = act.px(12f)))
    else if (r.action is Action.Play) addView(IconButton(act, "play").apply { isClickable = false; isFocusable = false; checked = true }, lp(act.px(34f), act.px(34f), r = act.px(8f)))
    addView(LinearLayout(act).apply {
        orientation = LinearLayout.VERTICAL
        addView(text(act, 14.5f, Theme.TEXT, Fonts.bodyBold, 2).apply { text = r.title })
        r.subtitle?.let { s -> addView(text(act, 12.5f, Theme.MUTED, Fonts.body).apply { text = s; setPadding(0, act.px(3f), 0, 0) }) }
    }, lp(0, -2, 1f))
    r.trailing?.let { t -> addView(text(act, 12.5f, Theme.MUTED, Fonts.mono).apply { text = t; setPadding(act.px(8f), 0, act.px(4f), 0) }) }
    if (r.download != null && onDownload != null) addView(IconButton(act, "download").apply { contentDescription = "Download"; setOnClickListener { onDownload(r) } }, lp(act.px(42f), act.px(42f)))
    if (r.action != null) setOnClickListener { onTap() }
    layoutParams = LinearLayout.LayoutParams(-1, -2).apply { setMargins(act.px(14f), act.px(4f), act.px(14f), act.px(4f)) }
}

// =========================================================================== grid ==

/** "Expand": a shelf as a full grid. */
class GridPage(act: FrogActivity, private val mode: Mode, title: String, items: List<Item>) : Page(act) {
    override val view: View
    init {
        val cols = when (mode) { Mode.LIVE -> 2; Mode.MUSIC, Mode.AUDIOBOOKS -> 2; else -> 3 }
        val tileW = (act.resources.displayMetrics.widthPixels - act.px(28f)) / cols - act.px(10f)
        val rv = RecyclerView(act).apply {
            layoutManager = GridLayoutManager(act, cols).apply { spanSizeLookup = object : GridLayoutManager.SpanSizeLookup() { override fun getSpanSize(p: Int) = if (p == 0) cols else 1 } }
            clipToPadding = false; setPadding(act.px(14f), act.topInset, act.px(4f), act.dockSpace); setHasFixedSize(true); itemAnimator = null
            adapter = object : RecyclerView.Adapter<RecyclerView.ViewHolder>() {
                override fun getItemCount() = items.size + 1
                override fun getItemViewType(p: Int) = if (p == 0) 0 else 1
                override fun onCreateViewHolder(p: ViewGroup, t: Int) = object : RecyclerView.ViewHolder(
                    if (t == 0) LinearLayout(act).apply { gravity = Gravity.CENTER_VERTICAL; setPadding(0, act.px(10f), 0, act.px(10f))
                        addView(IconButton(act, "chevron", resting = .32f).apply { contentDescription = "Back"; setOnClickListener { @Suppress("DEPRECATION") act.onBackPressed() } }, lp(act.px(46f), act.px(46f)))
                        addView(text(act, 26f, Theme.TEXT, Fonts.display).apply { text = title }, lp(0, -2, 1f, l = act.px(8f)))
                        layoutParams = RecyclerView.LayoutParams(-1, -2) }
                    else PosterTile(act, mode, tileW / act.d).apply { layoutParams = RecyclerView.LayoutParams(-2, -2).apply { setMargins(0, 0, act.px(10f), act.px(16f)) } }) {}
                override fun onBindViewHolder(h: RecyclerView.ViewHolder, p: Int) { if (p > 0) (h.itemView as PosterTile).apply { bind(items[p - 1]); setOnClickListener { act.open(items[p - 1]) } } }
            }
        }
        view = rv
    }
}

/** Calendar: what airs each day this week. */
class SchedulePage(act: FrogActivity, private val mode: Mode) : ScrollPage(act) {
    init {
        body.addView(backRow(act, "Schedule"))
        val list = LinearLayout(act).apply { orientation = LinearLayout.VERTICAL; addView(loading(act)) }
        body.addView(list)
        act.io({ act.app.source(mode).schedule() }) { r ->
            list.removeAllViews()
            r.onFailure { list.addView(errorCard(act, "the schedule") { act.push(SchedulePage(act, mode)) }) }
            r.getOrDefault(emptyList()).forEach { s ->
                list.addView(shelfHeader(act, s.title) { act.push(GridPage(act, mode, s.title, s.items)) })
                list.addView(ShelfView(act, mode, act::open).apply { set(s.items) }, lp(-1, -2))
            }
        }
    }
}

fun backRow(act: FrogActivity, title: String): View = LinearLayout(act).apply {
    gravity = Gravity.CENTER_VERTICAL; setPadding(act.px(10f), act.px(10f), act.px(14f), act.px(4f))
    addView(IconButton(act, "chevron", resting = .32f).apply { contentDescription = "Back"; setOnClickListener { @Suppress("DEPRECATION") act.onBackPressed() } }, lp(act.px(46f), act.px(46f)))
    addView(text(act, 26f, Theme.TEXT, Fonts.display).apply { text = title }, lp(0, -2, 1f, l = act.px(8f)))
}

// ========================================================================= search ==

class SearchPage(act: FrogActivity) : ScrollPage(act) {
    private var mode = act.mode
    private val field = EditText(act).apply {
        hint = "Search ${mode.label.lowercase()}…"; setSingleLine(); textSize = 17f; typeface = Fonts.body; setTextColor(Theme.TEXT); setHintTextColor(withAlpha(Theme.MUTED, .8f))
        inputType = InputType.TYPE_CLASS_TEXT; imeOptions = EditorInfo.IME_ACTION_SEARCH
        background = GooDrawable(act.px(24f).toFloat(), { withAlpha(Theme.GLINT, .08f) }, { withAlpha(Theme.GOO, .5f) }, act.px(1.5f).toFloat())
        setPadding(act.px(20f), act.px(16f), act.px(20f), act.px(16f))
        setOnEditorActionListener { _, _, _ -> go(); true }
    }
    private val modes = ChipRow(act) { m -> mode = Mode.entries.first { it.label == m }; field.hint = "Search ${mode.label.lowercase()}…"; go() }
    private val results = LinearLayout(act).apply { orientation = LinearLayout.VERTICAL }
    private var seq = 0
    init {
        body.addView(pageTitle(act, "Search"))
        body.addView(field, lp(-1, -2, l = px(16f), t = px(6f), r = px(16f), b = px(12f)))
        body.addView(modes, lp(-1, -2, b = px(8f)))
        body.addView(results)
        modes.set(Mode.entries.map { it.label }, mode.label)
        var pending: Runnable? = null
        field.addTextChangedListener(object : android.text.TextWatcher {
            override fun afterTextChanged(s: android.text.Editable?) { pending?.let(field::removeCallbacks); pending = Runnable { go() }.also { field.postDelayed(it, 450) } }
            override fun beforeTextChanged(s: CharSequence?, a: Int, b: Int, c: Int) {}
            override fun onTextChanged(s: CharSequence?, a: Int, b: Int, c: Int) {}
        })
    }
    private fun go() {
        val q = field.text.toString().trim(); if (q.length < 2) return
        val n = ++seq; val m = mode
        results.removeAllViews(); results.addView(loading(act))
        act.io({ act.app.source(m).search(q) }) { r ->
            if (n != seq) return@io
            results.removeAllViews()
            r.onFailure { results.addView(errorCard(act, m.label) { go() }) }
            val l = r.getOrDefault(emptyList())
            if (r.isSuccess && l.isEmpty()) results.addView(text(act, 15f, Theme.MUTED, Fonts.body, 3).apply { text = "No ${m.label.lowercase()} matches “$q”."; setPadding(px(20f), px(20f), px(20f), 0) })
            if (l.isNotEmpty()) {
                results.addView(shelfHeader(act, "${l.size} results") { act.push(GridPage(act, m, "“$q”", l)) })
                gridInto(act, results, m, l)
            }
        }
    }
}

/** A non-scrolling grid of tiles inside a scrolling page. */
fun gridInto(act: FrogActivity, into: LinearLayout, m: Mode, items: List<Item>) {
    val cols = if (m in setOf(Mode.LIVE, Mode.MUSIC, Mode.AUDIOBOOKS)) 2 else 3
    val tileW = (act.resources.displayMetrics.widthPixels - act.px(28f)) / cols - act.px(10f)
    items.chunked(cols).forEach { row ->
        into.addView(LinearLayout(act).apply {
            setPadding(act.px(14f), 0, act.px(4f), act.px(14f))
            row.forEach { i -> addView(PosterTile(act, m, tileW / act.d).apply { bind(i); setOnClickListener { act.open(i) } }, lp(-2, -2, r = act.px(10f))) }
        })
    }
}

// ======================================================================== library ==

class LibraryPage(act: FrogActivity) : ScrollPage(act) {
    private val list = LinearLayout(act).apply { orientation = LinearLayout.VERTICAL }
    private val chips = ChipRow(act) { render(it) }
    init {
        body.addView(pageTitle(act, "Library"))
        body.addView(chips, lp(-1, -2, b = px(6f)))
        body.addView(list)
    }
    override fun onShow() { chips.set(listOf("All") + Mode.entries.map { it.label }, chips.selected ?: "All"); render(chips.selected ?: "All") }
    private fun render(which: String) {
        list.removeAllViews()
        val m = Mode.entries.firstOrNull { it.label == which }
        val saved = act.app.store.saved(m).filter { m == Mode.VAULT || it.mode != Mode.VAULT }
        val hist = act.app.store.history(m).filter { m == Mode.VAULT || it.mode != Mode.VAULT }
        if (saved.isEmpty() && hist.isEmpty()) {
            list.addView(LinearLayout(act).apply {
                orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER_HORIZONTAL; setPadding(px(30f), px(40f), px(30f), 0)
                addView(SlimeLoader(act, morph = .05f, speed = 1.1f, idleSeconds = 5f).apply { isClickable = true; setOnClickListener { jiggle() } }, lp(px(120f), px(120f)))
                addView(text(act, 15f, Theme.MUTED, Fonts.body, 4).apply { text = "Tap ♥ on anything to keep it here. What you play shows up under Continue."; gravity = Gravity.CENTER; setPadding(0, px(14f), 0, 0) })
            })
            return
        }
        if (hist.isNotEmpty()) { list.addView(shelfHeader(act, "Continue", null)); list.addView(ShelfView(act, m ?: act.mode, act::open).apply { set(hist) }, lp(-1, -2)) }
        for (mm in (m?.let { listOf(it) } ?: Mode.entries.filter { it != Mode.VAULT })) {
            val s = saved.filter { it.mode == mm }; if (s.isEmpty()) continue
            list.addView(shelfHeader(act, "${mm.label} · ${s.size}") { act.push(GridPage(act, mm, mm.label, s)) })
            list.addView(ShelfView(act, mm, act::open).apply { set(s) }, lp(-1, -2))
        }
    }
}

// ====================================================================== downloads ==

class DownloadsPage(act: FrogActivity) : ScrollPage(act) {
    private val list = LinearLayout(act).apply { orientation = LinearLayout.VERTICAL }
    init { body.addView(pageTitle(act, "Downloads")); body.addView(list) }
    override fun onShow() = refresh()
    @SuppressLint("Range")
    private fun refresh() {
        list.removeAllViews()
        val dm = act.getSystemService(android.content.Context.DOWNLOAD_SERVICE) as android.app.DownloadManager
        val rows = ArrayList<Triple<Long, String, Pair<Int, String?>>>()
        runCatching {
            dm.query(android.app.DownloadManager.Query()).use { cur ->
                while (cur.moveToNext()) rows += Triple(cur.getLong(cur.getColumnIndex(android.app.DownloadManager.COLUMN_ID)), cur.getString(cur.getColumnIndex(android.app.DownloadManager.COLUMN_TITLE)).orEmpty(),
                    cur.getInt(cur.getColumnIndex(android.app.DownloadManager.COLUMN_STATUS)) to cur.getString(cur.getColumnIndex(android.app.DownloadManager.COLUMN_LOCAL_URI)))
            }
        }
        if (rows.isEmpty()) {
            list.addView(text(act, 15f, Theme.MUTED, Fonts.body, 4).apply { text = "Nothing saved yet. Tap the download arrow on a track or chapter to keep it for offline."; setPadding(px(22f), px(20f), px(22f), 0) })
            return
        }
        for ((id, title, st) in rows.reversed()) {
            val (status, uri) = st
            val state = when (status) { android.app.DownloadManager.STATUS_SUCCESSFUL -> "Saved"; android.app.DownloadManager.STATUS_FAILED -> "Failed"; android.app.DownloadManager.STATUS_PAUSED -> "Paused"; else -> "Downloading…" }
            val play = uri?.takeIf { status == android.app.DownloadManager.STATUS_SUCCESSFUL }?.let { Action.Play(listOf(it), listOf(title.substringBeforeLast('.'))) }
            list.addView(LinearLayout(act).apply {
                gravity = Gravity.CENTER_VERTICAL
                addView(rowView(act, Row(title.substringBeforeLast('.'), state, null, play)) { act.run(play) }, lp(0, -2, 1f))
                addView(IconButton(act, "trash").apply { contentDescription = "Delete"; setOnClickListener { dm.remove(id); refresh() } }, lp(px(46f), px(46f), r = px(10f)))
            })
        }
    }
}
