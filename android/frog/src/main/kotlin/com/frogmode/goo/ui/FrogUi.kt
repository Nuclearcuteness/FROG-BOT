package com.frogmode.goo.ui

import android.animation.ValueAnimator
import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RadialGradient
import android.graphics.Shader
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.text.SpannableStringBuilder
import android.text.Spanned
import android.text.TextUtils
import android.text.style.ForegroundColorSpan
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.HorizontalScrollView
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.PagerSnapHelper
import androidx.recyclerview.widget.RecyclerView
import app.lumen.ui.GooButton
import app.lumen.ui.GooPanel
import app.lumen.ui.IconButton
import app.lumen.ui.Jelly
import app.lumen.ui.RoundImage
import app.lumen.ui.Theme
import app.lumen.ui.Tinted
import app.lumen.ui.dp
import app.lumen.ui.withAlpha
import coil.load
import com.frogmode.goo.Mode
import com.frogmode.goo.R
import com.frogmode.goo.data.Item
import kotlin.math.abs
import kotlin.math.min

/** FrogMode's type: Chakra Petch for display, Share Tech Mono for system labels, Inter for reading. */
object Fonts {
    lateinit var display: Typeface; lateinit var title: Typeface; lateinit var mono: Typeface; lateinit var body: Typeface; lateinit var bodyBold: Typeface
    fun init(c: Context) {
        if (::display.isInitialized) return
        display = c.resources.getFont(R.font.chakra_700); title = c.resources.getFont(R.font.chakra_600); mono = c.resources.getFont(R.font.sharetech_400)
        body = c.resources.getFont(R.font.inter_regular); bodyBold = c.resources.getFont(R.font.inter_semibold)
    }
}

/** Current mode's palette: the goo takes the mode colour, the pond the same hue, darkened. */
object FrogTheme {
    var mode = Mode.ANIME; private set
    val accent get() = Theme.GOO
    /** Black style: white goo on a black pond, the black frog. */
    var black = false; private set
    fun apply(m: Mode, hue: Float? = null, black: Boolean = false) {
        mode = m; this.black = black
        Theme.setGoo(hue ?: m.hue, m.sat, pond = hue ?: m.hue, mono = black || m == Mode.VAULT)
    }
    fun logo(m: Mode) = if (black) R.drawable.logo_6 else m.logo
}

fun text(c: Context, size: Float, color: Int = Theme.TEXT, face: Typeface = Fonts.body, lines: Int = 1) = TextView(c).apply {
    textSize = size; setTextColor(color); typeface = face; includeFontPadding = false
    if (lines > 0) { maxLines = lines; ellipsize = TextUtils.TruncateAt.END }
}

fun lp(w: Int, h: Int, weight: Float = 0f, l: Int = 0, t: Int = 0, r: Int = 0, b: Int = 0) =
    LinearLayout.LayoutParams(w, h, weight).apply { setMargins(l, t, r, b) }

val Context.d get() = resources.displayMetrics.density
fun Context.px(v: Float) = (v * d).toInt()

/** The frog: tap it and it squishes and wobbles (and opens the mode switcher). */
@SuppressLint("ViewConstructor")
class FrogLogo(c: Context, mode: Mode, private val styled: Boolean = true) : ImageView(c) {
    private val jelly = Jelly(this, stiffness = 360f, damping = 9f) { j -> scaleX = j.sx; scaleY = j.sy }
    var mode = mode; set(v) { field = v; setImageResource(if (styled) FrogTheme.logo(v) else v.logo) }
    init {
        setImageResource(if (styled) FrogTheme.logo(mode) else mode.logo)
        // the black frog gets a soft white glow so it never sinks into the black pond
        if (styled && (FrogTheme.black || mode == Mode.VAULT)) background = GradientDrawable().apply { gradientType = GradientDrawable.RADIAL_GRADIENT; gradientRadius = c.dp(34f); colors = intArrayOf(withAlpha(Color.WHITE, .22f), 0) }
        scaleType = ScaleType.FIT_CENTER; isClickable = true; isFocusable = true; contentDescription = "Frog ${mode.label}" }
    override fun onSizeChanged(w: Int, h: Int, ow: Int, oh: Int) { pivotX = w / 2f; pivotY = h * .62f }
    override fun setPressed(pressed: Boolean) { if (pressed != isPressed) { if (pressed) jelly.hold(.14f) else { jelly.release(); jelly.poke(4f) } }; super.setPressed(pressed) }
    fun boing() = jelly.poke(5f)
}

/** "FROG ANIME": white FROG, the mode name in its goo colour. */
fun frogTitle(c: Context, m: Mode, color: Int): CharSequence = SpannableStringBuilder("FROG ").apply {
    val s = length; append(m.label.uppercase()); setSpan(ForegroundColorSpan(color), s, length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
}

/** Horizontal genre / filter chips; the chosen one is solid goo. */
class ChipRow(c: Context, private val onPick: (String) -> Unit) : HorizontalScrollView(c) {
    private val row = LinearLayout(c).apply { setPadding(c.px(14f), c.px(2f), c.px(14f), c.px(2f)); gravity = Gravity.CENTER_VERTICAL }
    var chips: List<String> = emptyList(); private set
    var selected: String? = null; private set
    init { isHorizontalScrollBarEnabled = false; overScrollMode = OVER_SCROLL_NEVER; clipToPadding = false; addView(row) }
    fun set(list: List<String>, sel: String?) {
        chips = list; selected = sel ?: list.firstOrNull()
        row.removeAllViews()
        for (ch in list) {
            val on = ch == selected
            row.addView(GooButton(context, ch, primary = on) { if (ch != selected) { set(chips, ch); onPick(ch) } }.apply {
                label.textSize = 14.5f; label.typeface = Fonts.title
                minimumHeight = context.px(44f); setPadding(context.px(18f), 0, context.px(18f), 0)
            }, lp(-2, -2, r = context.px(6f)))
        }
    }
}

/** Section heading: a little goo bar, the title, and Expand. */
fun shelfHeader(c: Context, title: String, onExpand: (() -> Unit)?): View = LinearLayout(c).apply {
    gravity = Gravity.CENTER_VERTICAL; setPadding(c.px(18f), c.px(22f), c.px(10f), c.px(8f))
    addView(GooBar(c), lp(c.px(6f), c.px(26f), r = c.px(12f)))
    addView(text(c, 22f, Theme.TEXT, Fonts.display), lp(0, -2, 1f)).also { (getChildAt(1) as TextView).text = title }
    if (onExpand != null) addView(LinearLayout(c).apply {
        gravity = Gravity.CENTER_VERTICAL; isClickable = true; isFocusable = true; setPadding(c.px(8f), c.px(8f), c.px(8f), c.px(8f))
        addView(IconButton(c, "grid").apply { isClickable = false; isFocusable = false; isDuplicateParentStateEnabled = true; checked = true }, lp(c.px(30f), c.px(30f)))
        addView(text(c, 15f, Theme.GOO, Fonts.title).apply { this.text = "Expand" })
        setOnClickListener { onExpand() }
        contentDescription = "Expand $title"
    })
}

/** A short vertical bead of goo used as a section marker. */
class GooBar(c: Context) : View(c), Tinted {
    private val p = Paint(Paint.ANTI_ALIAS_FLAG)
    override fun retint() { onSizeChanged(width, height, 0, 0); invalidate() }
    override fun onSizeChanged(w: Int, h: Int, ow: Int, oh: Int) {
        p.shader = LinearGradient(0f, 0f, 0f, h.toFloat(), intArrayOf(Theme.GOO_HI, Theme.GOO, withAlpha(Theme.GOO, .7f)), null, Shader.TileMode.CLAMP)
    }
    override fun onDraw(c: Canvas) { val r = width / 2f; c.drawRoundRect(0f, 0f, width.toFloat(), height.toFloat(), r, r, p) }
}

/** Poster shape per mode: 2:3 for screen titles, square for audio, 16:9 for channels. */
fun Mode.posterRatio(): Float = when (this) { Mode.MUSIC, Mode.AUDIOBOOKS -> 1f; Mode.LIVE -> .62f; else -> 1.5f }

/**
 * Channel art like the original FrogMode: a retro horizon in the mode colour with the
 * channel's logo floating in a pane of goo.
 */
class LiveArt(c: Context) : FrameLayout(c), Tinted {
    val logo = ImageView(c).apply { scaleType = ImageView.ScaleType.FIT_CENTER }
    /** Shown when a channel has no logo (or it fails to load). */
    val name = TextView(c).apply { textSize = 15f; setTextColor(Theme.TEXT); gravity = Gravity.CENTER; maxLines = 2; ellipsize = TextUtils.TruncateAt.END; visibility = View.GONE }
    private val p = Paint(Paint.ANTI_ALIAS_FLAG)
    private val sun = Paint(Paint.ANTI_ALIAS_FLAG)
    private val pane = GooPanel(c, c.dp(18f), GooPanel.Kind.Solid).apply { gravity = Gravity.CENTER }
    init {
        setWillNotDraw(false)
        pane.addView(FrameLayout(c).apply { addView(name, LayoutParams(-1, -1)); addView(logo, LayoutParams(-1, -1)) },
            LinearLayout.LayoutParams(-1, -1).apply { setMargins(c.px(14f), c.px(10f), c.px(14f), c.px(10f)) })
        addView(pane, LayoutParams(-1, -1))
    }
    override fun retint() { onSizeChanged(width, height, 0, 0); invalidate() }
    override fun onSizeChanged(w: Int, h: Int, ow: Int, oh: Int) {
        super.onSizeChanged(w, h, ow, oh)
        sun.shader = RadialGradient(w / 2f, h * .55f, w * .32f, intArrayOf(withAlpha(Theme.GOO, .55f), withAlpha(Theme.GOO, .12f), 0), floatArrayOf(0f, .6f, 1f), Shader.TileMode.CLAMP)
        val pw = (w * .56f).toInt(); val ph = (min(h * .46f, pw * .62f)).toInt()
        (pane.layoutParams as LayoutParams).apply { width = pw; height = ph; gravity = Gravity.CENTER_HORIZONTAL or Gravity.TOP; topMargin = (h * .22f).toInt() }
        pane.requestLayout()
    }
    override fun onDraw(c: Canvas) {
        val w = width.toFloat(); val h = height.toFloat(); val horizon = h * .62f
        c.drawColor(Theme.hsv(Theme.pondHue, .7f, .1f))
        c.drawCircle(w / 2f, h * .55f, w * .32f, sun)
        p.color = withAlpha(Theme.GOO, .45f); p.strokeWidth = context.dp(1f)
        for (i in -8..8) c.drawLine(w / 2f + i * w * .04f, horizon, w / 2f + i * w * .22f, h, p)          // perspective floor
        var y = horizon; var gap = context.dp(4f)
        while (y < h) { c.drawLine(0f, y, w, y, p); y += gap; gap *= 1.28f }
        p.color = withAlpha(Color.WHITE, .5f)
        val r = java.util.Random(7)
        repeat(28) { c.drawCircle(r.nextFloat() * w, r.nextFloat() * horizon * .9f, context.dp(.9f + r.nextFloat()), p) }
    }
}

/** Load a poster into an image, or a channel logo into live art. */
fun loadArt(v: View, item: Item) {
    when (v) {
        is LiveArt -> {
            v.name.text = item.title; v.name.typeface = Fonts.title
            v.name.visibility = if (item.poster == null) View.VISIBLE else View.GONE
            v.logo.load(item.poster) { crossfade(false); listener(onError = { _, _ -> v.name.visibility = View.VISIBLE }, onSuccess = { _, _ -> v.name.visibility = View.GONE }) }
        }
        is ImageView -> v.load(item.poster ?: item.backdrop) { crossfade(false) }
    }
}

/**
 * A poster tile on a shelf: art in a goo frame with a glass lens over it, two lines of
 * title, one of meta.  It squishes when pressed and ripples its frame.
 */
@SuppressLint("ViewConstructor")
class PosterTile(c: Context, private val mode: Mode, widthDp: Float) : LinearLayout(c) {
    private val frame = GooPanel(c, c.dp(16f), GooPanel.Kind.Sheet, glassOver = true).apply { setPadding(c.px(5f), c.px(5f), c.px(5f), c.px(5f)) }
    val art: View = if (mode == Mode.LIVE) LiveArt(c) else RoundImage(c, c.dp(12f)).apply { scaleType = ImageView.ScaleType.CENTER_CROP; setBackgroundColor(Theme.hsv(Theme.pondHue, .5f, .18f)) }
    private val title = text(c, 13.5f, Theme.TEXT, Fonts.bodyBold, 2).apply { minLines = 2; setLineSpacing(0f, 1.08f); setPadding(c.px(4f), c.px(7f), c.px(4f), 0) }
    private val meta = text(c, 11.5f, Theme.MUTED, Fonts.body).apply { setPadding(c.px(4f), c.px(3f), c.px(4f), 0) }
    private val jelly = Jelly(this, stiffness = 380f, damping = 11f) { j -> scaleX = j.sx; scaleY = j.sy }
    var item: Item? = null; private set
    init {
        orientation = VERTICAL; isClickable = true; isFocusable = true
        val w = c.px(widthDp)
        frame.addView(art, LayoutParams(-1, ((w - c.px(10f)) * mode.posterRatio()).toInt()))
        addView(frame, LayoutParams(w, -2)); addView(title, LayoutParams(w, -2)); addView(meta, LayoutParams(w, -2))
    }
    fun bind(i: Item) { item = i; title.text = i.title; meta.text = i.meta.ifBlank { i.metaLine() }; contentDescription = i.title; loadArt(art, i) }
    override fun onSizeChanged(w: Int, h: Int, ow: Int, oh: Int) { pivotX = w / 2f; pivotY = h / 2f }
    override fun setPressed(pressed: Boolean) {
        if (pressed != isPressed) { if (pressed) { jelly.hold(.04f); frame.pokeAt(frame.width / 2f, frame.height / 2f, dp(180f)) } else { jelly.release(); jelly.poke(1.3f) } }
        super.setPressed(pressed)
    }
    override fun onFocusChanged(gain: Boolean, direction: Int, prev: android.graphics.Rect?) { super.onFocusChanged(gain, direction, prev); if (gain) jelly.poke(2f); scaleX = if (gain) 1.04f else 1f; scaleY = scaleX }
}

/** A horizontal shelf of poster tiles (recycled: scrolling stays at the display's refresh rate). */
class ShelfView(c: Context, private val mode: Mode, private val onOpen: (Item) -> Unit) : RecyclerView(c) {
    private var items: List<Item> = emptyList()
    private val tileDp = when (mode) { Mode.LIVE -> 176f; Mode.MUSIC, Mode.AUDIOBOOKS -> 144f; else -> 128f }
    init {
        layoutManager = LinearLayoutManager(c, HORIZONTAL, false); clipToPadding = false; setPadding(c.px(14f), 0, c.px(14f), c.px(6f))
        overScrollMode = OVER_SCROLL_NEVER; setHasFixedSize(true); itemAnimator = null
        adapter = object : Adapter<ViewHolder>() {
            override fun getItemCount() = items.size
            override fun onCreateViewHolder(p: ViewGroup, t: Int) = object : ViewHolder(PosterTile(c, mode, tileDp).apply {
                layoutParams = LayoutParams(-2, -2).apply { marginEnd = c.px(10f) }
            }) {}
            override fun onBindViewHolder(h: ViewHolder, i: Int) { val t = h.itemView as PosterTile; t.bind(items[i]); t.setOnClickListener { onOpen(items[i]) } }
        }
    }
    @SuppressLint("NotifyDataSetChanged") fun set(l: List<Item>) { items = l; adapter?.notifyDataSetChanged() }
}

/**
 * The big swipeable feature cards: a poster in goo, the eyebrow ("— ANIME   1 / 30"),
 * the title and its line of facts.  Each card settles with a soft wobble.
 */
class HeroPager(c: Context, private val mode: Mode, private val onOpen: (Item) -> Unit, private val onPage: (Int) -> Unit) : RecyclerView(c) {
    private var items: List<Item> = emptyList()
    private val snap = PagerSnapHelper()
    init {
        layoutManager = LinearLayoutManager(c, HORIZONTAL, false); clipToPadding = false
        val side = c.px(22f); setPadding(side, 0, side, 0); overScrollMode = OVER_SCROLL_NEVER; itemAnimator = null
        snap.attachToRecyclerView(this)
        adapter = object : Adapter<ViewHolder>() {
            override fun getItemCount() = items.size
            override fun onCreateViewHolder(p: ViewGroup, t: Int) = object : ViewHolder(HeroCard(c, mode)) {}
            override fun onBindViewHolder(h: ViewHolder, i: Int) { val card = h.itemView as HeroCard; card.bind(items[i], i, items.size); card.setOnClickListener { onOpen(items[i]) } }
        }
        addOnScrollListener(object : OnScrollListener() {
            override fun onScrollStateChanged(rv: RecyclerView, state: Int) {
                if (state != SCROLL_STATE_IDLE) return
                val v = snap.findSnapView(layoutManager) ?: return
                (v as? HeroCard)?.settle(); onPage(getChildAdapterPosition(v))
            }
        })
    }
    @SuppressLint("NotifyDataSetChanged") fun set(l: List<Item>) { items = l; adapter?.notifyDataSetChanged(); scrollToPosition(0) }
}

@SuppressLint("ViewConstructor")
class HeroCard(c: Context, private val mode: Mode) : GooPanel(c, c.dp(24f), GooPanel.Kind.Sheet) {
    val art: View = if (mode == Mode.LIVE) LiveArt(c) else RoundImage(c, c.dp(18f)).apply { scaleType = ImageView.ScaleType.CENTER_CROP; setBackgroundColor(Theme.hsv(Theme.pondHue, .5f, .16f)) }
    private val eyebrow = text(c, 13f, Theme.GOO, Fonts.mono).apply { letterSpacing = .22f }
    private val counter = text(c, 13f, Theme.MUTED, Fonts.mono).apply { letterSpacing = .18f }
    private val title = text(c, 27f, Theme.TEXT, Fonts.display, 2).apply { setLineSpacing(0f, 1.02f) }
    private val meta = text(c, 14f, Theme.MUTED, Fonts.body)
    private val jelly = Jelly(this, stiffness = 300f, damping = 10f) { j -> scaleX = j.sx; scaleY = j.sy }
    init {
        orientation = VERTICAL; isClickable = true; isFocusable = true; bubbles = 0
        setPadding(c.px(8f), c.px(8f), c.px(8f), c.px(16f))
        val dm = c.resources.displayMetrics
        val w = dm.widthPixels - c.px(60f)
        val artH = min(((w - c.px(16f)) * mode.posterRatio()).toInt(), (dm.heightPixels * .5f).toInt())
        layoutParams = RecyclerView.LayoutParams(w, -2).apply { marginEnd = c.px(10f) }
        addView(art, lp(-1, artH))
        addView(LinearLayout(c).apply {
            gravity = Gravity.CENTER_VERTICAL; setPadding(c.px(14f), c.px(14f), c.px(14f), 0)
            addView(eyebrow, lp(0, -2, 1f)); addView(counter)
        })
        addView(title, lp(-1, -2, l = c.px(14f), t = c.px(8f), r = c.px(14f)))
        addView(LinearLayout(c).apply {
            gravity = Gravity.CENTER_VERTICAL; setPadding(c.px(14f), c.px(10f), c.px(8f), 0)
            addView(meta, lp(0, -2, 1f))
            addView(IconButton(c, "arrow").apply { isClickable = false; isFocusable = false; checked = true }, lp(c.px(32f), c.px(32f)))
        })
    }
    fun bind(i: Item, pos: Int, total: Int) {
        eyebrow.text = "——  ${mode.eyebrow}"; counter.text = "${pos + 1}  /  $total"; title.text = i.title; meta.text = i.metaLine(); contentDescription = i.title
        loadArt(art, i)
    }
    fun settle() = jelly.poke(1.6f)
    override fun onSizeChanged(w: Int, h: Int, ow: Int, oh: Int) { super.onSizeChanged(w, h, ow, oh); pivotX = w / 2f; pivotY = h / 2f }
    override fun retint() { super.retint(); eyebrow.setTextColor(Theme.GOO) }
}

/** Page dots as goo beads: the current one stretches into a capsule. */
class PageBeads(c: Context) : View(c), Tinted {
    var count = 0; set(v) { field = v; requestLayout(); invalidate() }
    private var pos = 0f
    private val on = Paint(Paint.ANTI_ALIAS_FLAG); private val off = Paint(Paint.ANTI_ALIAS_FLAG)
    private var anim: ValueAnimator? = null
    fun select(i: Int) { anim?.cancel(); anim = ValueAnimator.ofFloat(pos, i.toFloat()).apply { duration = 260; addUpdateListener { pos = it.animatedValue as Float; invalidate() }; start() } }
    override fun retint() { invalidate() }
    override fun onMeasure(w: Int, h: Int) = setMeasuredDimension(MeasureSpec.getSize(w), context.px(12f))
    override fun onDraw(c: Canvas) {
        on.color = Theme.GOO; off.color = withAlpha(Theme.GOO, .25f)
        val n = min(count, 14); val step = dp(13f); val r = dp(3.2f); val cy = height / 2f
        for (i in 0 until n) c.drawRoundRect(dp(20f) + i * step - r, cy - r, dp(20f) + i * step + r, cy + r, dp(1.5f), dp(1.5f), off)
        val x = dp(20f) + (pos.coerceAtMost(n - 1f)) * step
        val stretch = 1f - abs(pos - Math.round(pos)) * 2f
        c.drawRoundRect(x - r - dp(3f) * (1 - stretch), cy - r, x + r + dp(6f) * stretch, cy + r, dp(1.5f), dp(1.5f), on)
    }
}

/**
 * The floating dock: Home, Search, Downloads, Library, Settings.  The current tab is a
 * solid drop of goo with its name; switching makes the drop flow across.
 */
class Dock(c: Context, private val onTab: (Int) -> Unit) : GooPanel(c, c.dp(30f), GooPanel.Kind.Solid) {
    val tabs = listOf("home" to "Home", "search" to "Search", "download" to "Downloads", "library" to "Library", "settings" to "Settings")
    private val slots = ArrayList<FrameLayout>()
    var current = 0; private set
    private var weights = FloatArray(tabs.size) { if (it == 0) 2.4f else 1f }
    private var anim: ValueAnimator? = null
    init {
        orientation = HORIZONTAL; gravity = Gravity.CENTER_VERTICAL; bubbles = 0
        setPadding(c.px(10f), c.px(8f), c.px(10f), c.px(8f))
        tabs.forEachIndexed { i, (icon, label) ->
            val slot = FrameLayout(c).apply { isClickable = true; isFocusable = true; contentDescription = label; setOnClickListener { select(i, true) } }
            slots += slot; addView(slot, LayoutParams(0, c.px(52f), weights[i]))
            fill(i)
        }
    }
    private fun fill(i: Int) {
        val slot = slots[i]; slot.removeAllViews()
        val (icon, label) = tabs[i]
        if (i == current) {
            slot.addView(GooButton(context, label, primary = true) { }.apply {
                isClickable = false; isFocusable = false; label.let { this.label.typeface = Fonts.title; this.label.textSize = 15f }
            }, FrameLayout.LayoutParams(-1, -1).apply { setMargins(context.px(2f), 0, context.px(2f), 0) })
        } else slot.addView(IconButton(context, icon).apply { isClickable = false; isFocusable = false; isDuplicateParentStateEnabled = true },
            FrameLayout.LayoutParams(context.px(46f), context.px(46f), Gravity.CENTER))
    }
    fun select(i: Int, user: Boolean = false) {
        if (i == current) { if (user) onTab(i); return }
        val old = current; current = i
        fill(old); fill(i)
        val from = weights.copyOf(); val to = FloatArray(tabs.size) { if (it == i) 2.4f else 1f }
        anim?.cancel()
        anim = ValueAnimator.ofFloat(0f, 1f).apply {
            duration = if (ValueAnimator.areAnimatorsEnabled()) 300 else 0
            interpolator = android.view.animation.OvershootInterpolator(1.6f)
            addUpdateListener { a -> val t = a.animatedValue as Float
                for (k in slots.indices) { weights[k] = from[k] + (to[k] - from[k]) * t; (slots[k].layoutParams as LayoutParams).weight = weights[k] }
                requestLayout() }
            start()
        }
        pokeAt(slots[i].left + slots[i].width / 2f, height / 2f, dp(220f))
        if (user) onTab(i)
    }
}

/** A big "SETTINGS"-style page title with a goo underline. */
fun pageTitle(c: Context, t: String): View = LinearLayout(c).apply {
    orientation = LinearLayout.VERTICAL; setPadding(c.px(20f), c.px(26f), c.px(20f), c.px(10f))
    addView(text(c, 40f, Theme.TEXT, Fonts.display).apply { text = t.uppercase(); letterSpacing = .02f })
    addView(LinearLayout(c).apply {
        addView(GooBar(c).apply { rotation = 0f }, lp(c.px(80f), c.px(5f), t = c.px(8f)))
        addView(View(c).apply { background = GradientDrawable().apply { setColor(withAlpha(Theme.GLINT, .7f)); cornerRadius = c.dp(3f) } }, lp(c.px(32f), c.px(5f), l = c.px(8f), t = c.px(8f)))
    })
}

/** A squishy touch for any view (cards, rows). */
@SuppressLint("ClickableViewAccessibility")
fun View.squish() {
    val j = Jelly(this, stiffness = 400f, damping = 12f) { jj -> scaleX = jj.sx; scaleY = jj.sy }
    setOnTouchListener { v, e ->
        when (e.actionMasked) { MotionEvent.ACTION_DOWN -> j.hold(.03f); MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> { j.release(); j.poke(1f) } }
        false
    }
}

