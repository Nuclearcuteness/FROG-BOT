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
class IconButton(ctx: Context, var icon: String, private val primary: Boolean = false) : View(ctx) {
    private val p = Paint(Paint.ANTI_ALIAS_FLAG)
    private var pressedAmt = 0f
    var checked = false
        set(v) { field = v; invalidate() }
    init { isClickable = true; isFocusable = true; contentDescription = icon }

    fun setIcon(i: String) { if (i != icon) { icon = i; contentDescription = i; invalidate() } }

    override fun onTouchEvent(e: MotionEvent): Boolean {
        when (e.actionMasked) { MotionEvent.ACTION_DOWN -> animatePress(1f); MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> animatePress(0f) }
        return super.onTouchEvent(e)
    }

    override fun onFocusChanged(gain: Boolean, direction: Int, prev: android.graphics.Rect?) {
        super.onFocusChanged(gain, direction, prev); animatePress(if (gain) 0.7f else 0f)            // TV / keyboard focus
    }

    private fun animatePress(to: Float) = ValueAnimator.ofFloat(pressedAmt, to).apply {
        duration = 120; addUpdateListener { pressedAmt = it.animatedValue as Float; invalidate() }; start()
    }

    override fun onDraw(c: Canvas) {
        val w = width.toFloat(); val h = height.toFloat(); val r = min(w, h) / 2
        val cx = w / 2; val cy = h / 2
        if (primary) {
            p.shader = LinearGradient(0f, 0f, w, h, Theme.ACCENT, Theme.ACCENT2, Shader.TileMode.CLAMP)
            p.style = Paint.Style.FILL; c.drawCircle(cx, cy, r * (0.92f - 0.06f * pressedAmt), p); p.shader = null
        } else if (pressedAmt > 0 || checked) {
            p.shader = null; p.style = Paint.Style.FILL
            p.color = Color.argb((46 * max(pressedAmt, if (checked) 0.8f else 0f)).toInt(), 255, 255, 255)
            c.drawCircle(cx, cy, r * 0.92f, p)
        }
        val s = r * (if (primary) 0.42f else 0.5f)
        p.color = if (checked && !primary) Theme.ACCENT2 else Theme.TEXT
        p.strokeWidth = max(dp(2f), s * 0.16f); p.strokeCap = Paint.Cap.ROUND; p.strokeJoin = Paint.Join.ROUND
        val path = Path()
        fun box(x0: Float, y0: Float, x1: Float, y1: Float) = RectF(cx + x0 * s, cy + y0 * s, cx + x1 * s, cy + y1 * s)
        when (icon) {
            "play" -> { path.moveTo(cx - 0.45f * s, cy - 0.75f * s); path.lineTo(cx + 0.8f * s, cy); path.lineTo(cx - 0.45f * s, cy + 0.75f * s); path.close(); fill(c, path) }
            "pause" -> { p.style = Paint.Style.FILL; c.drawRoundRect(box(-0.6f, -0.7f, -0.15f, 0.7f), 3f, 3f, p); c.drawRoundRect(box(0.15f, -0.7f, 0.6f, 0.7f), 3f, 3f, p) }
            "back", "fwd" -> {
                val d = if (icon == "back") -1 else 1
                for (o in listOf(-0.35f, 0.35f)) { path.moveTo(cx + (o - 0.35f * d) * s, cy - 0.55f * s); path.lineTo(cx + (o + 0.35f * d) * s, cy); path.lineTo(cx + (o - 0.35f * d) * s, cy + 0.55f * s); path.close() }
                fill(c, path)
            }
            "close" -> { stroke(c) { it.moveTo(cx - .55f * s, cy - .55f * s); it.lineTo(cx + .55f * s, cy + .55f * s); it.moveTo(cx + .55f * s, cy - .55f * s); it.lineTo(cx - .55f * s, cy + .55f * s) } }
            "info" -> { stroke(c) { it.addCircle(cx, cy, .8f * s, Path.Direction.CW); it.moveTo(cx, cy - .05f * s); it.lineTo(cx, cy + .4f * s) }; p.style = Paint.Style.FILL; c.drawCircle(cx, cy - .35f * s, s * .09f, p) }
            "tracks" -> stroke(c) { for ((i, l) in listOf(1.3f, 0.9f, 1.1f).withIndex()) { val y = cy + (i - 1) * .5f * s; it.moveTo(cx - .65f * s, y); it.lineTo(cx - .65f * s + l * s, y) } }
            "lock", "unlock" -> {
                p.style = Paint.Style.FILL; c.drawRoundRect(box(-.6f, -.05f, .6f, .8f), 4f, 4f, p)
                stroke(c) { it.addArc(box(-.38f, -.75f, .38f, .2f), 180f, if (icon == "lock") 180f else 150f) }
            }
            "pip" -> { stroke(c) { it.addRoundRect(box(-.8f, -.6f, .8f, .6f), 4f, 4f, Path.Direction.CW) }; p.style = Paint.Style.FILL; c.drawRoundRect(box(0f, 0f, .6f, .42f), 3f, 3f, p) }
            "fit" -> stroke(c) { val k = .35f; for ((x, y) in listOf(-1 to -1, 1 to -1, -1 to 1, 1 to 1)) { it.moveTo(cx + x * .75f * s, cy + y * (.75f - k) * s); it.lineTo(cx + x * .75f * s, cy + y * .75f * s); it.lineTo(cx + x * (.75f - k) * s, cy + y * .75f * s) } }
            "speed" -> { stroke(c) { it.addArc(box(-.8f, -.8f, .8f, .8f), 150f, 240f); it.moveTo(cx, cy); it.lineTo(cx + .45f * s, cy - .4f * s) } }
            "menu" -> { p.style = Paint.Style.FILL; for (i in -1..1) c.drawCircle(cx, cy + i * .55f * s, s * .12f, p) }
            "dvdmenu" -> stroke(c) { val g = .1f; val q = .6f; for (i in 0..1) for (j in 0..1) it.addRoundRect(box(-.7f + i * (q + g), -.7f + j * (q + g), -.7f + i * (q + g) + q, -.7f + j * (q + g) + q), 3f, 3f, Path.Direction.CW) }
            "open" -> stroke(c) { it.moveTo(cx - .8f * s, cy - .45f * s); it.lineTo(cx - .25f * s, cy - .45f * s); it.lineTo(cx - .1f * s, cy - .25f * s); it.lineTo(cx + .8f * s, cy - .25f * s); it.lineTo(cx + .8f * s, cy + .6f * s); it.lineTo(cx - .8f * s, cy + .6f * s); it.close() }
            "link" -> stroke(c) { it.addRoundRect(box(-.85f, -.25f, .15f, .25f), .25f * s, .25f * s, Path.Direction.CW); it.addRoundRect(box(-.15f, -.25f, .85f, .25f), .25f * s, .25f * s, Path.Direction.CW) }
            "disc" -> { stroke(c) { it.addCircle(cx, cy, .8f * s, Path.Direction.CW) }; p.style = Paint.Style.FILL; c.drawCircle(cx, cy, s * .2f, p) }
            "shield" -> stroke(c) { it.moveTo(cx, cy - .8f * s); it.lineTo(cx + .7f * s, cy - .5f * s); it.lineTo(cx + .6f * s, cy + .3f * s); it.lineTo(cx, cy + .8f * s); it.lineTo(cx - .6f * s, cy + .3f * s); it.lineTo(cx - .7f * s, cy - .5f * s); it.close() }
            "save" -> stroke(c) { it.moveTo(cx, cy - .8f * s); it.lineTo(cx, cy + .3f * s); it.moveTo(cx - .4f * s, cy - .1f * s); it.lineTo(cx, cy + .3f * s); it.lineTo(cx + .4f * s, cy - .1f * s); it.moveTo(cx - .8f * s, cy + .75f * s); it.lineTo(cx + .8f * s, cy + .75f * s) }
        }
    }

    private fun fill(c: Canvas, path: Path) { p.style = Paint.Style.FILL; c.drawPath(path, p) }
    private fun stroke(c: Canvas, build: (Path) -> Unit) { val path = Path(); build(path); p.style = Paint.Style.STROKE; c.drawPath(path, p) }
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
            MotionEvent.ACTION_DOWN -> { parent.requestDisallowInterceptTouchEvent(true); dragging = true; animGrow(1f); pos = t(e.x); onScrub?.invoke(pos, false); invalidate() }
            MotionEvent.ACTION_MOVE -> { pos = t(e.x); onScrub?.invoke(pos, false); invalidate() }
            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> { pos = t(e.x); dragging = false; animGrow(0f); onScrub?.invoke(pos, true); invalidate() }
        }
        return true
    }

    private fun animGrow(to: Float) = ValueAnimator.ofFloat(grow, to).apply { duration = 160; interpolator = DecelerateInterpolator(); addUpdateListener { grow = it.animatedValue as Float; invalidate() }; start() }

    override fun onDraw(c: Canvas) {
        val x0 = pad(); val x1 = width - pad(); val cy = height / 2f
        val th = dp(3f) + dp(3f) * grow
        val d = if (duration > 0) duration else 1.0
        // chapter gaps carve the bar into segments
        val cuts = chapters.filter { it > 0 && it < d }.map { x0 + (x1 - x0) * (it / d).toFloat() }.sorted()
        val segs = ArrayList<Pair<Float, Float>>(); var last = x0
        for (cx in cuts) { segs += last to cx - dp(1.5f); last = cx + dp(1.5f) }
        segs += last to x1
        fun fill(upto: Float, color: Int? = null, shader: Shader? = null) {
            p.style = Paint.Style.FILL; p.shader = shader; if (color != null) p.color = color
            for ((a, b) in segs) { if (upto <= a) break; rect.set(a, cy - th / 2, min(b, upto), cy + th / 2); c.drawRoundRect(rect, th / 2, th / 2, p) }
            p.shader = null
        }
        fill(x1, Theme.TRACK)
        if (buffered > 0) fill(x0 + (x1 - x0) * (buffered / d).toFloat().coerceIn(0f, 1f), Theme.BUFFER)
        if (skipRanges.isNotEmpty() && duration > 0) {
            p.color = (Theme.WARN and 0x00FFFFFF) or (0xC8 shl 24)
            for ((a, b) in skipRanges) {
                val xa = x0 + (x1 - x0) * (a / d).toFloat().coerceIn(0f, 1f); val xb = x0 + (x1 - x0) * (b / d).toFloat().coerceIn(0f, 1f)
                rect.set(xa, cy - th / 2, max(xa + dp(2f), xb), cy + th / 2); c.drawRoundRect(rect, th / 2, th / 2, p)
            }
        }
        val xp = x0 + (x1 - x0) * (pos / d).toFloat().coerceIn(0f, 1f)
        fill(xp, null, LinearGradient(x0, 0f, x1, 0f, Theme.ACCENT, Theme.ACCENT2, Shader.TileMode.CLAMP))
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
    override fun onDraw(c: Canvas) {
        val r = RectF(0f, 0f, width.toFloat(), height.toFloat())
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

    fun videoRect(): RectF {
        val w = width.toFloat(); val h = height.toFloat()
        val (vw, vh) = if (w / max(h, 1f) > aspect) h * aspect to h else w to w / aspect
        return RectF((w - vw) / 2, (h - vh) / 2, (w + vw) / 2, (h + vh) / 2)
    }

    fun toDvd(x: Float, y: Float): Pair<Int, Int>? {
        val r = videoRect(); if (!r.contains(x, y)) return null
        return ((x - r.left) / r.width() * frameW).toInt() to ((y - r.top) / r.height() * frameH).toInt()
    }

    override fun onDraw(c: Canvas) {
        val r = videoRect(); val sx = r.width() / frameW; val sy = r.height() / frameH
        for (b in buttons) {
            val br = RectF(r.left + b.x0 * sx - dp(4f), r.top + b.y0 * sy - dp(4f), r.left + b.x1 * sx + dp(4f), r.top + b.y1 * sy + dp(4f))
            p.style = Paint.Style.STROKE
            if (b.n == selected) {
                for ((i, a) in listOf(90, 45, 20).withIndex()) {
                    p.color = Color.argb(a, 56, 205, 255); p.strokeWidth = dp(2f + i * 3)
                    c.drawRoundRect(RectF(br.left - i * dp(2f), br.top - i * dp(2f), br.right + i * dp(2f), br.bottom + i * dp(2f)), dp(10f), dp(10f), p)
                }
                p.style = Paint.Style.FILL; p.color = 0x2E7C5CFF; c.drawRoundRect(br, dp(10f), dp(10f), p)
                p.style = Paint.Style.STROKE; p.color = Theme.TEXT; p.strokeWidth = dp(2f); c.drawRoundRect(br, dp(10f), dp(10f), p)
            } else { p.color = 0x40FFFFFF; p.strokeWidth = dp(1f); c.drawRoundRect(br, dp(10f), dp(10f), p) }
        }
    }
}
