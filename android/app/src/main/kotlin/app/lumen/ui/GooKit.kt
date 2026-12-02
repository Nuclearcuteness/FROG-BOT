package app.lumen.ui

import android.app.Activity
import android.app.AlertDialog
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Path
import android.graphics.drawable.ColorDrawable
import android.text.InputType
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.view.inputmethod.EditorInfo
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.PopupWindow
import android.widget.ScrollView
import android.widget.TextView
import kotlin.math.max
import kotlin.math.min

/**
 * A layout whose background is a living sheet of goo.  Touching it – or anything sitting
 * in it – dents and ripples the surface; it re-tints with the colour wheel.  The goo is
 * inset a little so ripples that bulge outward never get cut off by the view's edge.
 * With [glassOver] the highlight and rim are painted *over* the children (a lens over a
 * thumbnail) instead of under them.
 */
open class GooPanel(ctx: Context, private val radius: Float = ctx.dp(20f), private val kind: Kind = Kind.Sheet,
                    private val glassOver: Boolean = false) : LinearLayout(ctx), GooHost, Tinted {
    enum class Kind { Sheet, Clear, Solid, Primary }

    private val inset = ctx.dp(3f)
    private var body: GooBody? = null
    private val outline = Path()
    private val mat = when (kind) {
        Kind.Sheet -> GooMaterial({ Theme.hsv(Theme.pondHue, .62f, .16f) }, center = .7f, edge = .84f, causticAlpha = 0f, rimDp = 1.3f, edgeLight = .3f, specMaxDp = 30f, specAlpha = .6f)
        Kind.Solid -> GooMaterial({ Theme.hsv(Theme.pondHue, .6f, .12f) }, center = .92f, edge = .96f, causticAlpha = 0f, rimDp = 1.3f, edgeLight = .28f, specMaxDp = 30f, specAlpha = .6f)
        Kind.Clear -> GooMaterial({ Theme.GOO }, center = .12f, edge = .32f, causticAlpha = .22f, rimDp = 1.2f, edgeLight = .7f, specMaxDp = 30f)
        Kind.Primary -> GooMaterial({ Theme.GOO }, center = .72f, edge = .92f, causticAlpha = .45f, rimDp = 1.3f, edgeLight = .6f, specMaxDp = 30f)
    }
    private val over = if (glassOver) GooMaterial({ Color.WHITE }, center = 0f, edge = .1f, causticAlpha = 0f, rimDp = 1.4f, edgeLight = 1f, specMaxDp = 22f) else null
    var bubbles = 0
    private var downX = -1f; private var downY = -1f

    init { setWillNotDraw(false); clipToPadding = false; clipChildren = false }

    override fun retint() { mat.relayout(); over?.relayout(); invalidate() }

    override fun onSizeChanged(w: Int, h: Int, ow: Int, oh: Int) {
        val l = inset; val t = inset; val r = w - inset; val b = h - inset
        if (r <= l || b <= t) return
        val per = 2 * (r - l + b - t)
        val n = (per / dp(9f)).toInt().coerceIn(28, 140)
        val g = body?.takeIf { it.nodes == n } ?: GooBody(this, n)
        body = g.apply {
            irregularity = .004f; stiffness = 300f; damping = 9f; tension = 2200f; bubbleCount = bubbles
            layout(l, t, r, b, min(radius, (b - t) / 2)); maxOut = inset * .85f
        }
        mat.layout(this, l, t, r, b)
        over?.layout(this, l, t, r, b)
    }

    override fun onDraw(c: Canvas) {
        val g = body ?: return
        g.path(outline)
        if (over == null) mat.draw(c, outline, g) else mat.draw(c, outline, null)
    }

    override fun dispatchDraw(c: Canvas) {
        super.dispatchDraw(c)
        val g = body ?: return
        over?.draw(c, outline.also { g.path(it) }, g)
    }

    override fun pokeAt(x: Float, y: Float, speed: Float) { body?.poke(x, y, -speed * .6f, spread = .08f) }

    override fun dispatchTouchEvent(e: MotionEvent): Boolean {
        val g = body
        if (g != null) when (e.actionMasked) {
            MotionEvent.ACTION_DOWN -> { downX = e.x; downY = e.y; g.press(e.x, e.y, dp(2.5f), spread = .07f) }
            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> { g.release(); g.poke(downX, downY, dp(70f), spread = .08f) }
        }
        return super.dispatchTouchEvent(e)
    }
}

/** A goo button: a drop of goo with a label.  Primary = filled goo with dark ink; otherwise clear goo. */
class GooButton(ctx: Context, label: String, primary: Boolean = false, private val onTap: () -> Unit) :
    GooPanel(ctx, ctx.dp(26f), if (primary) Kind.Primary else Kind.Clear) {
    val label = TextView(ctx).apply {
        text = label; textSize = 15f; typeface = UI_BOLD; gravity = Gravity.CENTER; includeFontPadding = false
        setTextColor(if (primary) Theme.INK else Theme.TEXT)
        if (!primary) setShadowLayer(ctx.dp(2f), 0f, 0f, withAlpha(Color.BLACK, .5f))
    }
    private val jelly = Jelly(this, stiffness = 420f, damping = 11f) { j -> scaleX = j.sx; scaleY = j.sy }
    init {
        gravity = Gravity.CENTER; minimumHeight = ctx.dp(50f).toInt()
        setPadding(ctx.dp(22f).toInt(), 0, ctx.dp(22f).toInt(), 0)
        addView(this.label)
        isClickable = true; isFocusable = true; contentDescription = label
        setOnClickListener { onTap() }
    }
    override fun setPressed(pressed: Boolean) {
        if (pressed != isPressed) { if (pressed) jelly.hold(.04f) else { jelly.release(); jelly.poke(1f) } }
        super.setPressed(pressed)
    }
    override fun onFocusChanged(gain: Boolean, direction: Int, prev: android.graphics.Rect?) {
        super.onFocusChanged(gain, direction, prev); if (gain) jelly.poke(1.6f); invalidate()
    }
    private val ring = android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG).apply { style = android.graphics.Paint.Style.STROKE; color = Theme.TEXT }
    override fun dispatchDraw(c: Canvas) {
        super.dispatchDraw(c)
        if (isFocused && !isInTouchMode) { ring.strokeWidth = dp(2f); val r = height / 2f - dp(1f); c.drawRoundRect(dp(1f), dp(1f), width - dp(1f), height - dp(1f), r, r, ring) }
    }
}

/**
 * Goo replacement for the system popup menu: a floating sheet of goo with section
 * headers, rows that ripple the sheet when touched, and goo beads marking the current
 * choice.  It swells in from where it was opened and scrolls when long.
 */
class GooMenu(private val anchor: View) {
    private val ctx = anchor.context
    private val sheet = GooPanel(ctx, ctx.dp(22f), GooPanel.Kind.Solid).apply {
        orientation = LinearLayout.VERTICAL; bubbles = 0
        setPadding(ctx.dp(8f).toInt(), ctx.dp(10f).toInt(), ctx.dp(8f).toInt(), ctx.dp(10f).toInt())
    }
    private val list = LinearLayout(ctx).apply { orientation = LinearLayout.VERTICAL }
    private var popup: PopupWindow? = null

    fun header(title: String) = apply {
        list.addView(TextView(ctx).apply {
            text = title.uppercase(); textSize = 11f; letterSpacing = .1f; typeface = UI_BOLD; setTextColor(Theme.MUTED)
            setPadding(ctx.dp(14f).toInt(), ctx.dp(if (list.childCount == 0) 4f else 14f).toInt(), ctx.dp(14f).toInt(), ctx.dp(4f).toInt())
        })
    }

    fun item(title: String, checked: Boolean? = null, detail: String? = null, onClick: () -> Unit) = apply {
        list.addView(Row(ctx, title, checked, detail) { popup?.dismiss(); onClick() })
    }

    fun show() {
        val dm = ctx.resources.displayMetrics
        val w = min(ctx.dp(320f).toInt(), dm.widthPixels - ctx.dp(24f).toInt())
        val scroll = object : ScrollView(ctx) {
            override fun onMeasure(ws: Int, hs: Int) = super.onMeasure(ws, MeasureSpec.makeMeasureSpec((dm.heightPixels * .7f).toInt(), MeasureSpec.AT_MOST))
        }.apply { isVerticalScrollBarEnabled = false; overScrollMode = View.OVER_SCROLL_NEVER; isVerticalFadingEdgeEnabled = true; setFadingEdgeLength(ctx.dp(28f).toInt()); addView(list) }
        sheet.addView(scroll, LinearLayout.LayoutParams(-1, -2))
        val frame = FrameLayout(ctx).apply { addView(sheet, FrameLayout.LayoutParams(w, -2)) }
        frame.measure(View.MeasureSpec.makeMeasureSpec(w, View.MeasureSpec.EXACTLY), View.MeasureSpec.makeMeasureSpec(dm.heightPixels, View.MeasureSpec.AT_MOST))
        val h = frame.measuredHeight
        val loc = IntArray(2); anchor.getLocationInWindow(loc)
        val margin = ctx.dp(12f).toInt()
        val x = (loc[0] + anchor.width - w).coerceIn(margin, max(margin, dm.widthPixels - w - margin))
        val below = loc[1] + anchor.height
        val y = if (below + h + margin <= dm.heightPixels) below else (loc[1] - h).coerceAtLeast(margin)
        sheet.pivotX = (loc[0] + anchor.width / 2f - x).coerceIn(0f, w.toFloat()); sheet.pivotY = if (y >= below) 0f else h.toFloat()
        popup = PopupWindow(frame, w, h, true).apply {
            setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT)); isOutsideTouchable = true; animationStyle = 0
            showAtLocation(anchor.rootView, Gravity.TOP or Gravity.START, x, y)
        }
        sheet.alpha = 0f; sheet.scaleX = .82f; sheet.scaleY = .82f
        sheet.animate().alpha(1f).setDuration(110).start()
        val j = Jelly(sheet, stiffness = 340f, damping = 13f) { jj -> sheet.scaleX = 1f + (jj.x); sheet.scaleY = 1f + (jj.x) }
        j.snap(-.18f); j.release()
        sheet.post { sheet.pokeAt(sheet.pivotX, sheet.pivotY, ctx.dp(260f)) }
    }

    /** One choice: a goo bead (filled = current), the title, optional detail on the right. */
    private class Row(ctx: Context, title: String, checked: Boolean?, detail: String?, onTap: () -> Unit) : LinearLayout(ctx) {
        private val bg = GooDrawable(ctx.dp(14f), { withAlpha(Theme.GLINT, .12f) }, { withAlpha(Theme.GLINT, .22f) }, ctx.dp(1f)).apply { alpha = 0 }
        init {
            gravity = Gravity.CENTER_VERTICAL; minimumHeight = ctx.dp(48f).toInt()
            setPadding(ctx.dp(12f).toInt(), 0, ctx.dp(14f).toInt(), 0)
            background = bg; isClickable = true; isFocusable = true
            if (checked != null) addView(Bead(ctx, checked), LayoutParams(ctx.dp(22f).toInt(), ctx.dp(22f).toInt()).apply { marginEnd = ctx.dp(10f).toInt() })
            addView(TextView(ctx).apply { text = title; textSize = 15f; setTextColor(Theme.TEXT); typeface = if (checked == true) UI_BOLD else UI_FONT; maxLines = 2 },
                LayoutParams(0, -2, 1f))
            if (detail != null) addView(TextView(ctx).apply { text = detail; textSize = 12.5f; setTextColor(Theme.MUTED); typeface = MONO })
            setOnClickListener { onTap() }
            contentDescription = title + if (checked == true) ", selected" else ""
        }
        private var anim: android.animation.ValueAnimator? = null
        override fun setPressed(pressed: Boolean) {
            if (pressed != isPressed) {
                anim?.cancel(); anim = android.animation.ValueAnimator.ofInt(bg.alpha, if (pressed) 255 else 0).apply { duration = if (pressed) 60 else 220; addUpdateListener { bg.alpha = it.animatedValue as Int }; start() }
                if (pressed) rippleHost(dp(200f))
            }
            super.setPressed(pressed)
        }
        override fun onFocusChanged(gain: Boolean, direction: Int, prev: android.graphics.Rect?) { super.onFocusChanged(gain, direction, prev); bg.alpha = if (gain) 200 else 0 }
    }

    /** Selection mark: a filled goo bead when chosen, a faint empty ring otherwise. */
    private class Bead(ctx: Context, private val on: Boolean) : View(ctx) {
        private val mat = GooMaterial({ Theme.GOO }, center = .5f, edge = .92f, causticAlpha = .6f, rimDp = 1f, edgeLight = .6f)
        private val path = Path()
        private val ring = android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG).apply { style = android.graphics.Paint.Style.STROKE; color = withAlpha(Theme.GLINT, .35f) }
        override fun onSizeChanged(w: Int, h: Int, ow: Int, oh: Int) {
            val r = min(w, h) / 2f - dp(3f); path.reset(); path.addCircle(w / 2f, h / 2f, r, Path.Direction.CW)
            mat.layout(this, w / 2f - r, h / 2f - r, w / 2f + r, h / 2f + r); ring.strokeWidth = dp(1.3f)
        }
        override fun onDraw(c: Canvas) { if (on) mat.draw(c, path) else c.drawCircle(width / 2f, height / 2f, min(width, height) / 2f - dp(4f), ring) }
    }
}

/** An image with rounded corners that clips itself (works with any renderer, so corners never poke out of the goo). */
class RoundImage(ctx: Context, private val radius: Float) : android.widget.ImageView(ctx) {
    private val clip = Path()
    override fun onSizeChanged(w: Int, h: Int, ow: Int, oh: Int) { clip.reset(); clip.addRoundRect(0f, 0f, w.toFloat(), h.toFloat(), radius, radius, Path.Direction.CW) }
    override fun onDraw(c: Canvas) { c.save(); c.clipPath(clip); super.onDraw(c); c.restore() }
}

/** Rounded clip for images sitting in goo (thumbnails, previews). */
fun roundOutline(r: Float) = object : android.view.ViewOutlineProvider() {
    override fun getOutline(v: View, o: android.graphics.Outline) = o.setRoundRect(0, 0, v.width, v.height, r)
}

/** A goo sheet dialog shell: transparent window, goo sheet content, opens with a gentle swell. */
fun gooDialog(a: Activity, build: (sheet: GooPanel, close: () -> Unit) -> Unit): AlertDialog {
    val sheet = GooPanel(a, a.dp(30f), GooPanel.Kind.Solid).apply {
        orientation = LinearLayout.VERTICAL
        val p = a.dp(22f).toInt(); setPadding(p, p, p, a.dp(18f).toInt())
    }
    lateinit var d: AlertDialog
    build(sheet) { d.dismiss() }
    d = AlertDialog.Builder(a).setView(sheet).create()
    d.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
    d.setOnShowListener {
        sheet.scaleX = .9f; sheet.scaleY = .9f
        val j = Jelly(sheet, stiffness = 320f, damping = 12f) { jj -> sheet.scaleX = 1f + jj.x; sheet.scaleY = 1f + jj.x }
        j.snap(-.1f); j.release()
        sheet.pokeAt(sheet.width / 2f, 0f, a.dp(240f))
    }
    return d
}

fun gooTitle(ctx: Context, title: String, subtitle: String? = null) = LinearLayout(ctx).apply {
    orientation = LinearLayout.VERTICAL
    addView(TextView(ctx).apply { text = title; textSize = 20f; typeface = UI_BOLD; setTextColor(Theme.TEXT) })
    if (subtitle != null) addView(TextView(ctx).apply { text = subtitle; textSize = 13f; setTextColor(Theme.MUTED); setPadding(0, ctx.dp(4f).toInt(), 0, 0) })
}

/** A row of goo buttons, right-aligned, last one primary. */
fun gooButtons(ctx: Context, vararg buttons: Pair<String, () -> Unit>) = LinearLayout(ctx).apply {
    gravity = Gravity.END or Gravity.CENTER_VERTICAL
    setPadding(0, ctx.dp(16f).toInt(), 0, 0)
    buttons.forEachIndexed { i, (label, act) ->
        if (i > 0) addView(View(ctx), LinearLayout.LayoutParams(ctx.dp(10f).toInt(), 1))
        addView(GooButton(ctx, label, primary = i == buttons.lastIndex, onTap = act))
    }
}

/** Text prompt in goo (open URL…).  [onOk] gets the trimmed text when it isn't blank. */
fun gooPrompt(a: Activity, title: String, hint: String, action: String, onOk: (String) -> Unit) {
    lateinit var field: EditText
    val d = gooDialog(a) { sheet, close ->
        sheet.addView(gooTitle(a, title))
        field = EditText(a).apply {
            this.hint = hint; setSingleLine(); textSize = 15f; setTextColor(Theme.TEXT); setHintTextColor(withAlpha(Theme.MUTED, .8f))
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_URI; imeOptions = EditorInfo.IME_ACTION_GO
            background = GooDrawable(a.dp(18f), { withAlpha(Theme.GLINT, .08f) }, { withAlpha(Theme.GOO, .45f) }, a.dp(1.5f))
            setPadding(a.dp(16f).toInt(), a.dp(14f).toInt(), a.dp(16f).toInt(), a.dp(14f).toInt())
            setOnEditorActionListener { _, _, _ -> text.toString().trim().takeIf { it.isNotEmpty() }?.let { close(); onOk(it) }; true }
        }
        sheet.addView(field, LinearLayout.LayoutParams(-1, -2).apply { topMargin = a.dp(16f).toInt() })
        sheet.addView(gooButtons(a, "Cancel" to close, action to { field.text.toString().trim().takeIf { it.isNotEmpty() }?.let { close(); onOk(it) } }),
            LinearLayout.LayoutParams(-1, -2))
    }
    d.window?.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE)
    d.show()
    field.requestFocus()
}

