package app.lumen.ui

import android.animation.ValueAnimator
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import android.util.TypedValue
import android.view.MotionEvent
import android.view.View
import android.view.animation.DecelerateInterpolator
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min

object Theme {
    const val ACCENT = 0xFF7C5CFF.toInt()
    const val ACCENT2 = 0xFF38CDFF.toInt()
    const val TEXT = 0xFFF2F2F7.toInt()
    const val MUTED = 0xFFA0A0AF.toInt()
    const val GLASS = 0xC4121218.toInt()
    const val EDGE = 0x1CFFFFFF
    const val TRACK = 0x2EFFFFFF
    const val BUFFER = 0x50FFFFFF
    const val GOOD = 0xFF40DC8C.toInt()
    const val WARN = 0xFFFFBE3C.toInt()
    const val BAD = 0xFFFF5468.toInt()
    const val BG = 0xFF06060A.toInt()
    val BADGES = mapOf("8K" to 0xFFFF5C8A, "4K" to 0xFFFF7A59, "1440p" to 0xFFFFB35C, "1080p" to 0xFF8FD16A,
        "720p" to 0xFF5CC8FF, "HDR10" to 0xFFFFD34D, "HLG" to 0xFFFFCF70, "Dolby Vision" to 0xFFD8A6FF,
        "Dolby Atmos" to 0xFFA6C8FF, "Embedded" to 0xFF5CF2C1, "Web" to 0xFF5CC8FF, "DVD-Video" to 0xFFD8A6FF).mapValues { it.value.toInt() }
}

fun Context.dp(v: Float) = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, v, resources.displayMetrics)
fun View.dp(v: Float) = context.dp(v)
val UI_FONT: Typeface = Typeface.create("sans-serif", Typeface.NORMAL)
val UI_BOLD: Typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
val MONO: Typeface = Typeface.MONOSPACE

fun fmtTime(t: Double?, hours: Boolean = false): String {
    val s = if (t == null || t.isNaN() || t < 0) 0 else t.toInt()
    val h = s / 3600; val m = s % 3600 / 60; val sec = s % 60
    return if (h > 0 || hours) "%d:%02d:%02d".format(h, m, sec) else "%d:%02d".format(m, sec)
}

/** Vector icon button (no bitmaps: razor sharp at any density). */
@android.annotation.SuppressLint("ViewConstructor")   // created in code, never inflated
class IconButton(ctx: Context, icon: String, private val primary: Boolean = false) : View(ctx) {
    var icon: String = icon
        set(v) { if (v != field) { field = v; contentDescription = v; rebuild(); invalidate() } }
    private val p = Paint(Paint.ANTI_ALIAS_FLAG)
    private var pressedAmt = 0f
    var checked = false
        set(v) { field = v; invalidate() }
    init { isClickable = true; isFocusable = true; contentDescription = icon }

    // animate from the framework's pressed state: View keeps all click/accessibility handling
    override fun setPressed(pressed: Boolean) {
        if (pressed != isPressed) animatePress(if (pressed) 1f else 0f)
        super.setPressed(pressed)
    }

    override fun onFocusChanged(gain: Boolean, direction: Int, prev: android.graphics.Rect?) {
        super.onFocusChanged(gain, direction, prev); animatePress(if (gain) 0.7f else 0f)            // TV / keyboard focus
    }

    private fun animatePress(to: Float) = ValueAnimator.ofFloat(pressedAmt, to).apply {
        duration = 120; addUpdateListener { pressedAmt = it.animatedValue as Float; invalidate() }; start()
    }

    // geometry is rebuilt only when size or icon changes: onDraw never allocates
    private val fillPath = Path()
    private val strokePath = Path()
    private val tmp = RectF()
    private var gradient: Shader? = null

    override fun onSizeChanged(w: Int, h: Int, ow: Int, oh: Int) {
        gradient = LinearGradient(0f, 0f, w.toFloat(), h.toFloat(), Theme.ACCENT, Theme.ACCENT2, Shader.TileMode.CLAMP)
        rebuild()
    }

    private fun rebuild() {
        fillPath.reset(); strokePath.reset()
        val w = width.toFloat(); val h = height.toFloat(); if (w <= 0f) return
        val r = min(w, h) / 2; val cx = w / 2; val cy = h / 2
        val s = r * (if (primary) 0.42f else 0.5f)
        fun box(x0: Float, y0: Float, x1: Float, y1: Float): RectF { tmp.set(cx + x0 * s, cy + y0 * s, cx + x1 * s, cy + y1 * s); return tmp }
        val f = fillPath; val k = strokePath
        when (icon) {
            "play" -> { f.moveTo(cx - .45f * s, cy - .75f * s); f.lineTo(cx + .8f * s, cy); f.lineTo(cx - .45f * s, cy + .75f * s); f.close() }
            "pause" -> { f.addRoundRect(box(-.6f, -.7f, -.15f, .7f), 3f, 3f, Path.Direction.CW); f.addRoundRect(box(.15f, -.7f, .6f, .7f), 3f, 3f, Path.Direction.CW) }
            "back", "fwd" -> { val d = if (icon == "back") -1 else 1
                for (o in floatArrayOf(-.35f, .35f)) { f.moveTo(cx + (o - .35f * d) * s, cy - .55f * s); f.lineTo(cx + (o + .35f * d) * s, cy); f.lineTo(cx + (o - .35f * d) * s, cy + .55f * s); f.close() } }
            "close" -> { k.moveTo(cx - .55f * s, cy - .55f * s); k.lineTo(cx + .55f * s, cy + .55f * s); k.moveTo(cx + .55f * s, cy - .55f * s); k.lineTo(cx - .55f * s, cy + .55f * s) }
            "info" -> { k.addCircle(cx, cy, .8f * s, Path.Direction.CW); k.moveTo(cx, cy - .05f * s); k.lineTo(cx, cy + .4f * s); f.addCircle(cx, cy - .35f * s, s * .09f, Path.Direction.CW) }
            "tracks" -> { val ls = floatArrayOf(1.3f, .9f, 1.1f); for (i in 0..2) { val y = cy + (i - 1) * .5f * s; k.moveTo(cx - .65f * s, y); k.lineTo(cx - .65f * s + ls[i] * s, y) } }
            "lock", "unlock" -> { f.addRoundRect(box(-.6f, -.05f, .6f, .8f), 4f, 4f, Path.Direction.CW); k.addArc(box(-.38f, -.75f, .38f, .2f), 180f, if (icon == "lock") 180f else 150f) }
            "pip" -> { k.addRoundRect(box(-.8f, -.6f, .8f, .6f), 4f, 4f, Path.Direction.CW); f.addRoundRect(box(0f, 0f, .6f, .42f), 3f, 3f, Path.Direction.CW) }
            "fit" -> { val q = .35f; for (x in intArrayOf(-1, 1)) for (y in intArrayOf(-1, 1)) { k.moveTo(cx + x * .75f * s, cy + y * (.75f - q) * s); k.lineTo(cx + x * .75f * s, cy + y * .75f * s); k.lineTo(cx + x * (.75f - q) * s, cy + y * .75f * s) } }
            "speed" -> { k.addArc(box(-.8f, -.8f, .8f, .8f), 150f, 240f); k.moveTo(cx, cy); k.lineTo(cx + .45f * s, cy - .4f * s) }
            "menu" -> for (i in -1..1) f.addCircle(cx, cy + i * .55f * s, s * .12f, Path.Direction.CW)
            "dvdmenu" -> { val g = .1f; val q = .6f; for (i in 0..1) for (j in 0..1) k.addRoundRect(box(-.7f + i * (q + g), -.7f + j * (q + g), -.7f + i * (q + g) + q, -.7f + j * (q + g) + q), 3f, 3f, Path.Direction.CW) }
            "open" -> { k.moveTo(cx - .8f * s, cy - .45f * s); k.lineTo(cx - .25f * s, cy - .45f * s); k.lineTo(cx - .1f * s, cy - .25f * s); k.lineTo(cx + .8f * s, cy - .25f * s); k.lineTo(cx + .8f * s, cy + .6f * s); k.lineTo(cx - .8f * s, cy + .6f * s); k.close() }
            "link" -> { k.addRoundRect(box(-.85f, -.25f, .15f, .25f), .25f * s, .25f * s, Path.Direction.CW); k.addRoundRect(box(-.15f, -.25f, .85f, .25f), .25f * s, .25f * s, Path.Direction.CW) }
            "disc" -> { k.addCircle(cx, cy, .8f * s, Path.Direction.CW); f.addCircle(cx, cy, s * .2f, Path.Direction.CW) }
            "shield" -> { k.moveTo(cx, cy - .8f * s); k.lineTo(cx + .7f * s, cy - .5f * s); k.lineTo(cx + .6f * s, cy + .3f * s); k.lineTo(cx, cy + .8f * s); k.lineTo(cx - .6f * s, cy + .3f * s); k.lineTo(cx - .7f * s, cy - .5f * s); k.close() }
            "save" -> { k.moveTo(cx, cy - .8f * s); k.lineTo(cx, cy + .3f * s); k.moveTo(cx - .4f * s, cy - .1f * s); k.lineTo(cx, cy + .3f * s); k.lineTo(cx + .4f * s, cy - .1f * s); k.moveTo(cx - .8f * s, cy + .75f * s); k.lineTo(cx + .8f * s, cy + .75f * s) }
        }
        p.strokeWidth = max(dp(2f), s * 0.16f); p.strokeCap = Paint.Cap.ROUND; p.strokeJoin = Paint.Join.ROUND
    }

    override fun onDraw(c: Canvas) {
        val r = min(width, height) / 2f; val cx = width / 2f; val cy = height / 2f
        p.style = Paint.Style.FILL
        if (primary) { p.shader = gradient; c.drawCircle(cx, cy, r * (0.92f - 0.06f * pressedAmt), p); p.shader = null }
        else if (pressedAmt > 0 || checked) { p.color = Color.argb((46 * max(pressedAmt, if (checked) 0.8f else 0f)).toInt(), 255, 255, 255); c.drawCircle(cx, cy, r * 0.92f, p) }
        p.color = if (checked && !primary) Theme.ACCENT2 else Theme.TEXT
        c.drawPath(fillPath, p)
        p.style = Paint.Style.STROKE; c.drawPath(strokePath, p)
    }
}

/**
 * Timeline: buffered range, chapter gaps, amber skip ranges, thumb that grows
 * while scrubbing.  Repaints only when the playhead moves ≥ ½ device pixel.
 */
class SeekBar(ctx: Context) : View(ctx) {
    var duration = 0.0; private set
    var pos = 0.0; private set
    private var buffered = 0.0
    var chapters: List<Double> = emptyList(); set(v) { field = v; invalidate() }
    var skipRanges: List<Pair<Double, Double>> = emptyList(); set(v) { field = v; invalidate() }
    var onScrub: ((t: Double, done: Boolean) -> Unit)? = null
    var dragging = false; private set
    private var grow = 0f
    private val p = Paint(Paint.ANTI_ALIAS_FLAG)
    private val rect = RectF()

    private fun px(t: Double) = if (duration > 0) (width - 2 * pad()) * (t / duration).coerceIn(0.0, 1.0) else 0.0
    private fun pad() = dp(10f)

    fun set(pos: Double? = null, duration: Double? = null, buffered: Double? = null) {
        var dirty = false
        duration?.let { if (abs(it - this.duration) > 1e-3) { this.duration = it; dirty = true } }
        pos?.let { if (!dragging) { if (abs(px(it) - px(this.pos)) >= 0.5) dirty = true; this.pos = it } }
        buffered?.let { if (abs(px(it) - px(this.buffered)) >= 0.5) dirty = true; this.buffered = it }
        if (dirty) invalidate()
    }

    private fun t(x: Float) = ((x - pad()) / (width - 2 * pad())).coerceIn(0f, 1f) * duration

    override fun onTouchEvent(e: MotionEvent): Boolean {
        if (duration <= 0) return false
        when (e.actionMasked) {
            MotionEvent.ACTION_DOWN -> { parent?.requestDisallowInterceptTouchEvent(true); dragging = true; animGrow(1f); pos = t(e.x); onScrub?.invoke(pos, false); invalidate() }
            MotionEvent.ACTION_MOVE -> { pos = t(e.x); onScrub?.invoke(pos, false); invalidate() }
            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> { pos = t(e.x); dragging = false; animGrow(0f); onScrub?.invoke(pos, true); invalidate()
                if (e.actionMasked == MotionEvent.ACTION_UP) performClick() }
        }
        return true
    }

    override fun performClick(): Boolean = super.performClick()

    private fun animGrow(to: Float) = ValueAnimator.ofFloat(grow, to).apply { duration = 160; interpolator = DecelerateInterpolator(); addUpdateListener { grow = it.animatedValue as Float; invalidate() }; start() }

    // segment edges (chapter gaps) and the gradient are rebuilt only when width/chapters/duration change
    private var segs = FloatArray(0)
    private var segKey = Triple(-1, emptyList<Double>(), -1.0)
    private var gradient: Shader? = null

    override fun onSizeChanged(w: Int, h: Int, ow: Int, oh: Int) {
        gradient = LinearGradient(pad(), 0f, w - pad(), 0f, Theme.ACCENT, Theme.ACCENT2, Shader.TileMode.CLAMP)
    }

    private fun segments(x0: Float, x1: Float, d: Double): FloatArray {
        val key = Triple(width, chapters, d)
        if (key == segKey) return segs
        segKey = key
        val cuts = chapters.filter { it > 0 && it < d }.map { x0 + (x1 - x0) * (it / d).toFloat() }.sorted()
        val out = FloatArray((cuts.size + 1) * 2); var last = x0
        cuts.forEachIndexed { i, cx -> out[2 * i] = last; out[2 * i + 1] = cx - dp(1.5f); last = cx + dp(1.5f) }
        out[2 * cuts.size] = last; out[2 * cuts.size + 1] = x1
        segs = out
        return out
    }

    private fun fill(c: Canvas, sg: FloatArray, upto: Float, cy: Float, th: Float, color: Int, shader: Shader? = null) {
        p.style = Paint.Style.FILL; p.shader = shader; p.color = color
        var i = 0
        while (i < sg.size) { val a = sg[i]; val b = sg[i + 1]; if (upto <= a) break
            rect.set(a, cy - th / 2, min(b, upto), cy + th / 2); c.drawRoundRect(rect, th / 2, th / 2, p); i += 2 }
        p.shader = null
    }

    override fun onDraw(c: Canvas) {
        val x0 = pad(); val x1 = width - pad(); val cy = height / 2f
        val th = dp(3f) + dp(3f) * grow
        val d = if (duration > 0) duration else 1.0
        val sg = segments(x0, x1, d)
        fill(c, sg, x1, cy, th, Theme.TRACK)
        if (buffered > 0) fill(c, sg, x0 + (x1 - x0) * (buffered / d).toFloat().coerceIn(0f, 1f), cy, th, Theme.BUFFER)
        if (skipRanges.isNotEmpty() && duration > 0) {
            p.color = (Theme.WARN and 0x00FFFFFF) or (0xC8 shl 24)
            for ((a, b) in skipRanges) {
                val xa = x0 + (x1 - x0) * (a / d).toFloat().coerceIn(0f, 1f); val xb = x0 + (x1 - x0) * (b / d).toFloat().coerceIn(0f, 1f)
                rect.set(xa, cy - th / 2, max(xa + dp(2f), xb), cy + th / 2); c.drawRoundRect(rect, th / 2, th / 2, p)
            }
        }
        val xp = x0 + (x1 - x0) * (pos / d).toFloat().coerceIn(0f, 1f)
        fill(c, sg, xp, cy, th, Theme.TEXT, gradient)
        if (duration > 0) { p.color = Theme.TEXT; c.drawCircle(xp, cy, dp(6f) + dp(5f) * grow, p) }
    }
}

/** Centered pill message (volume, speed, skipped ads…). */
class Pill(ctx: Context) : View(ctx) {
    private val p = Paint(Paint.ANTI_ALIAS_FLAG)
    private val tp = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Theme.TEXT; textSize = ctx.dp(15f); typeface = UI_BOLD; textAlign = Paint.Align.CENTER }
    private var text = ""
    private val hide = Runnable { animate().alpha(0f).setDuration(220).start() }
    init { alpha = 0f }

    fun show(t: String, ms: Long = 1300) {
        text = t; requestLayout(); invalidate()
        animate().cancel(); animate().alpha(1f).setDuration(160).start()
        removeCallbacks(hide); postDelayed(hide, ms)
    }

    override fun onMeasure(w: Int, h: Int) = setMeasuredDimension((tp.measureText(text) + dp(44f)).toInt(), (tp.textSize + dp(26f)).toInt())
    private val r = RectF()
    override fun onDraw(c: Canvas) {
        r.set(0f, 0f, width.toFloat(), height.toFloat())
        p.color = Theme.GLASS; c.drawRoundRect(r, height / 2f, height / 2f, p)
        c.drawText(text, width / 2f, height / 2f - (tp.descent() + tp.ascent()) / 2, tp)
    }
}

/** Presentation-interval graph: one bar per displayed frame, coloured by deviation from the ideal. */
class FrameGraph(ctx: Context) : View(ctx) {
    private val samples = FloatArray(240); private var n = 0; private var head = 0
    var targetMs = 1000f / 60
    private val p = Paint(Paint.ANTI_ALIAS_FLAG)

    fun push(ms: Float) { samples[head] = ms; head = (head + 1) % samples.size; n = min(n + 1, samples.size) }
    fun stats(): Triple<Float, Float, Float> {
        if (n == 0) return Triple(0f, 0f, 0f)
        val v = (0 until n).map { samples[(head - 1 - it + samples.size) % samples.size] }.sorted()
        val avg = v.average().toFloat(); val p99 = v[min(v.size - 1, (v.size * 0.99).toInt())]
        val jit = kotlin.math.sqrt(v.sumOf { ((it - avg) * (it - avg)).toDouble() } / v.size).toFloat()
        return Triple(avg, p99, jit)
    }

    override fun onDraw(c: Canvas) {
        val w = width.toFloat(); val h = height.toFloat()
        p.color = 0x10FFFFFF; c.drawRoundRect(0f, 0f, w, h, dp(8f), dp(8f), p)
        if (n == 0) return
        val top = targetMs * 3; val bw = w / samples.size
        val ty = h - h * (targetMs / top)
        p.color = 0x40FFFFFF; c.drawRect(0f, ty, w, ty + 1, p)
        for (i in 0 until n) {
            val v = samples[(head - n + i + samples.size) % samples.size]
            val dev = abs(v - targetMs) / targetMs
            p.color = if (dev < .25f) Theme.GOOD else if (dev < .6f) Theme.WARN else Theme.BAD
            val bh = h * min(v, top) / top; val x = w - bw * (n - i)
            c.drawRect(x, h - bh, x + max(bw - 0.5f, 0.5f), h, p)
        }
    }
}

/** DVD menu button highlights over the video. */
class DvdHighlights(ctx: Context) : View(ctx) {
    data class Btn(val n: Int, val x0: Int, val y0: Int, val x1: Int, val y1: Int)
    var buttons: List<Btn> = emptyList(); var selected = 0; var frameW = 720; var frameH = 480; var aspect = 4f / 3
    private val p = Paint(Paint.ANTI_ALIAS_FLAG)

    fun videoRect(out: RectF = RectF()): RectF {
        val w = width.toFloat(); val h = height.toFloat()
        val wide = w / max(h, 1f) > aspect
        val vw = if (wide) h * aspect else w; val vh = if (wide) h else w / aspect
        out.set((w - vw) / 2, (h - vh) / 2, (w + vw) / 2, (h + vh) / 2)
        return out
    }

    fun toDvd(x: Float, y: Float): Pair<Int, Int>? {
        val r = videoRect(); if (!r.contains(x, y)) return null
        return ((x - r.left) / r.width() * frameW).toInt() to ((y - r.top) / r.height() * frameH).toInt()
    }

    private val br = RectF()
    private val glow = RectF()
    private val vr = RectF()
    private val glowAlpha = intArrayOf(90, 45, 20)

    override fun onDraw(c: Canvas) {
        val r = videoRect(vr); val sx = r.width() / frameW; val sy = r.height() / frameH
        for (b in buttons) {
            br.set(r.left + b.x0 * sx - dp(4f), r.top + b.y0 * sy - dp(4f), r.left + b.x1 * sx + dp(4f), r.top + b.y1 * sy + dp(4f))
            p.style = Paint.Style.STROKE
            if (b.n == selected) {
                for (i in 0..2) {
                    p.color = Color.argb(glowAlpha[i], 56, 205, 255); p.strokeWidth = dp(2f + i * 3)
                    glow.set(br.left - i * dp(2f), br.top - i * dp(2f), br.right + i * dp(2f), br.bottom + i * dp(2f))
                    c.drawRoundRect(glow, dp(10f), dp(10f), p)
                }
                p.style = Paint.Style.FILL; p.color = 0x2E7C5CFF; c.drawRoundRect(br, dp(10f), dp(10f), p)
                p.style = Paint.Style.STROKE; p.color = Theme.TEXT; p.strokeWidth = dp(2f); c.drawRoundRect(br, dp(10f), dp(10f), p)
            } else { p.color = 0x40FFFFFF; p.strokeWidth = dp(1f); c.drawRoundRect(br, dp(10f), dp(10f), p) }
        }
    }
}
