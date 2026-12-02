package app.lumen.ui

import android.app.Activity
import android.app.AlertDialog
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RadialGradient
import android.graphics.Shader
import android.graphics.SweepGradient
import android.view.Gravity
import android.view.KeyEvent
import android.view.MotionEvent
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.edit
import app.lumen.LumenApp
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.min
import kotlin.math.sin

/**
 * Colour wheel seen through a lens of clear goo: angle picks the hue, distance from the
 * centre picks how vivid the goo is (centre = almost clear).  The handle is a goo bead
 * that swells while dragged.  D-pad: left/right turn the hue, up/down change vividness.
 */
class ColorWheel(ctx: Context) : View(ctx), Tinted {
    var hue = Theme.hue; private set
    var sat = Theme.sat; private set
    /** (hue, sat, finished) */
    var onChange: ((Float, Float, Boolean) -> Unit)? = null

    private val wheel = Paint(Paint.ANTI_ALIAS_FLAG)
    private val whiten = Paint(Paint.ANTI_ALIAS_FLAG)
    private val lens = GooMaterial({ Color.WHITE }, center = .0f, edge = .22f, causticAlpha = .25f, rimDp = 1.5f, edgeLight = 1f)
    private val lensPath = Path()
    private val bead = GooMaterial({ Theme.gooFor(hue, sat) }, center = .55f, edge = .95f, causticAlpha = .6f, rimDp = 1.4f, halo = .3f, edgeLight = .6f)
    private val beadPath = Path()
    private val jelly = Jelly(this, stiffness = 380f, damping = 10f)
    private var cx = 0f; private var cy = 0f; private var rad = 0f; private var beadR = 0f

    init { isFocusable = true; isClickable = true; contentDescription = "Goo colour wheel" }

    fun set(h: Float, s: Float) { hue = ((h % 360f) + 360f) % 360f; sat = s.coerceIn(0f, 1f); bead.relayout(); invalidate() }
    override fun retint() { bead.relayout(); invalidate() }

    override fun onSizeChanged(w: Int, h: Int, ow: Int, oh: Int) {
        cx = w / 2f; cy = h / 2f; beadR = dp(15f); rad = min(w, h) / 2f - beadR - dp(4f)
        val cols = IntArray(13) { Theme.gooFor(it * 30f, 1f) }
        wheel.shader = SweepGradient(cx, cy, cols, null)
        whiten.shader = RadialGradient(cx, cy, rad, intArrayOf(Theme.gooFor(0f, 0f), Color.argb(150, 255, 255, 255), Color.TRANSPARENT), floatArrayOf(0f, .35f, 1f), Shader.TileMode.CLAMP)
        lensPath.reset(); lensPath.addCircle(cx, cy, rad, Path.Direction.CW)
        lens.layout(this, cx - rad, cy - rad, cx + rad, cy + rad)
        beadPath.reset(); beadPath.addCircle(0f, 0f, beadR, Path.Direction.CW)
        bead.layout(this, -beadR, -beadR, beadR, beadR)
    }

    override fun onDraw(c: Canvas) {
        c.drawCircle(cx, cy, rad, wheel)
        c.drawCircle(cx, cy, rad, whiten)
        lens.draw(c, lensPath)
        val a = Math.toRadians(hue.toDouble()); val r = rad * sat
        c.save(); c.translate(cx + (cos(a) * r).toFloat(), cy + (sin(a) * r).toFloat()); c.scale(jelly.sx, jelly.sy)
        bead.drawHalo(c); bead.draw(c, beadPath)
        c.restore()
    }

    private fun pick(x: Float, y: Float, done: Boolean) {
        val dx = x - cx; val dy = y - cy
        hue = ((Math.toDegrees(atan2(dy, dx).toDouble()).toFloat()) + 360f) % 360f
        sat = (hypot(dx, dy) / rad).coerceIn(0f, 1f)
        bead.relayout(); invalidate()
        onChange?.invoke(hue, sat, done)
    }

    override fun onTouchEvent(e: MotionEvent): Boolean {
        when (e.actionMasked) {
            MotionEvent.ACTION_DOWN -> { parent?.requestDisallowInterceptTouchEvent(true); jelly.hold(.18f); pick(e.x, e.y, false) }
            MotionEvent.ACTION_MOVE -> pick(e.x, e.y, false)
            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> { jelly.release(); jelly.poke(3f); pick(e.x, e.y, true); if (e.actionMasked == MotionEvent.ACTION_UP) performClick() }
        }
        return true
    }

    override fun performClick(): Boolean = super.performClick()

    override fun onKeyDown(keyCode: Int, event: KeyEvent): Boolean {
        when (keyCode) {
            KeyEvent.KEYCODE_DPAD_LEFT -> set(hue - 10f, sat)
            KeyEvent.KEYCODE_DPAD_RIGHT -> set(hue + 10f, sat)
            KeyEvent.KEYCODE_DPAD_UP -> set(hue, sat + .1f)
            KeyEvent.KEYCODE_DPAD_DOWN -> set(hue, sat - .1f)
            else -> return super.onKeyDown(keyCode, event)
        }
        jelly.poke(2f); onChange?.invoke(hue, sat, true); return true
    }
}

/** Preset goo: name, hue, vividness. */
val GOO_PRESETS = listOf(
    Triple("Mint", Theme.DEFAULT_HUE, Theme.DEFAULT_SAT), Triple("Lime", 92f, .62f), Triple("Aqua", 178f, .55f),
    Triple("Ice", 205f, .38f), Triple("Grape", 272f, .5f), Triple("Bubblegum", 330f, .48f), Triple("Peach", 22f, .5f), Triple("Honey", 45f, .62f))

/**
 * The goo colour setting.  Everything behind the sheet re-tints live while the wheel
 * turns (the player keeps playing); Cancel puts the old colour back.
 */
fun showGooPicker(a: Activity, after: () -> Unit = {}) {
    val app = LumenApp.of(a)
    fun dp(v: Float) = a.dp(v)
    val startH = Theme.hue; val startS = Theme.sat
    var h = startH; var s = startS
    var lastRetint = 0L
    fun apply(force: Boolean) {
        Theme.setGoo(h, s)
        val now = System.nanoTime()
        if (force || now - lastRetint > 12_000_000) { after(); a.window.decorView.retintTree(); lastRetint = now }
    }

    val sheet = LinearLayout(a).apply {
        orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER_HORIZONTAL
        val p = dp(22f).toInt(); setPadding(p, p, p, dp(16f).toInt())
        background = GooDrawable(dp(30f), { Theme.hsv(Theme.pondHue, .62f, .12f, .97f) }, { withAlpha(Theme.GLINT, .35f) }, dp(1.5f))
    }
    sheet.addView(TextView(a).apply { text = "Goo colour"; textSize = 20f; typeface = UI_BOLD; setTextColor(Theme.TEXT) })
    sheet.addView(TextView(a).apply { text = "Turn for colour. Toward the middle is clearer."; textSize = 13f; setTextColor(Theme.MUTED); setPadding(0, dp(4f).toInt(), 0, dp(6f).toInt()) })
    val preview = SlimeLoader(a, morph = .06f, speed = 1.6f, idleSeconds = 8f).apply { contentDescription = "Preview"; isClickable = true; setOnClickListener { jiggle() } }
    sheet.addView(preview, LinearLayout.LayoutParams(dp(96f).toInt(), dp(96f).toInt()))
    val wheel = ColorWheel(a)
    sheet.addView(wheel, LinearLayout.LayoutParams(dp(250f).toInt(), dp(250f).toInt()))

    val swatches = LinearLayout(a).apply { gravity = Gravity.CENTER; setPadding(0, dp(10f).toInt(), 0, dp(6f).toInt()) }
    for ((name, ph, ps) in GOO_PRESETS) {
        swatches.addView(Swatch(a, ph, ps).apply {
            contentDescription = name
            setOnClickListener { h = ph; s = ps; wheel.set(ph, ps); apply(true); preview.jiggle() }
        }, LinearLayout.LayoutParams(dp(34f).toInt(), dp(34f).toInt()).apply { marginStart = dp(3f).toInt(); marginEnd = dp(3f).toInt() })
    }
    sheet.addView(swatches)

    lateinit var dialog: AlertDialog
    fun button(label: String, strong: Boolean, click: () -> Unit) = TextView(a).apply {
        text = label; textSize = 15f; typeface = UI_BOLD; gravity = Gravity.CENTER; isClickable = true; isFocusable = true
        setTextColor(if (strong) Theme.INK else Theme.TEXT); minHeight = dp(48f).toInt(); setPadding(dp(20f).toInt(), 0, dp(20f).toInt(), 0)
        background = if (strong) GooDrawable(dp(24f), { Theme.GOO }, { Color.WHITE }, dp(1.5f)) else GooDrawable(dp(24f), { withAlpha(Theme.GLINT, .1f) }, { withAlpha(Theme.GLINT, .3f) }, dp(1f))
        setOnClickListener { click() }
    }
    val row = LinearLayout(a).apply { gravity = Gravity.CENTER; setPadding(0, dp(8f).toInt(), 0, 0) }
    row.addView(button("Reset", false) { h = Theme.DEFAULT_HUE; s = Theme.DEFAULT_SAT; wheel.set(h, s); apply(true); preview.jiggle() })
    row.addView(View(a), LinearLayout.LayoutParams(dp(10f).toInt(), 1))
    row.addView(button("Cancel", false) { h = startH; s = startS; apply(true); dialog.dismiss() })
    row.addView(View(a), LinearLayout.LayoutParams(dp(10f).toInt(), 1))
    val done = button("Use colour", true) {
        app.prefs.edit { putFloat("goo_hue", h); putFloat("goo_sat", s) }
        apply(true); dialog.dismiss()
    }
    row.addView(done)
    sheet.addView(row)

    wheel.onChange = { nh, ns, fin -> h = nh; s = ns; apply(fin); preview.retint(); if (fin) preview.jiggle() }

    dialog = AlertDialog.Builder(a).setView(sheet).setOnCancelListener { h = startH; s = startS; apply(true) }.create()
    dialog.window?.setBackgroundDrawable(android.graphics.drawable.ColorDrawable(Color.TRANSPARENT))
    dialog.setOnShowListener { wheel.requestFocus() }
    dialog.show()
}

/** One preset: a small clear bead of that goo. */
private class Swatch(ctx: Context, hue: Float, sat: Float) : View(ctx) {
    private val mat = GooMaterial({ Theme.gooFor(hue, sat) }, center = .45f, edge = .9f, causticAlpha = .6f, rimDp = 1.2f, edgeLight = .6f)
    private val path = Path()
    init { isClickable = true; isFocusable = true }
    override fun onSizeChanged(w: Int, h: Int, ow: Int, oh: Int) {
        val r = min(w, h) / 2f - dp(3f); path.reset(); path.addCircle(w / 2f, h / 2f, r, Path.Direction.CW)
        mat.layout(this, w / 2f - r, h / 2f - r, w / 2f + r, h / 2f + r)
    }
    override fun onDraw(c: Canvas) {
        mat.draw(c, path)
        if (isFocused && !isInTouchMode) { focus.strokeWidth = dp(2f); c.drawCircle(width / 2f, height / 2f, min(width, height) / 2f - dp(1f), focus) }
    }
    private val focus = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE; color = Theme.TEXT }
}
