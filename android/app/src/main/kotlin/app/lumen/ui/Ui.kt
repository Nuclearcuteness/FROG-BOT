package app.lumen.ui

import android.animation.ValueAnimator
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Matrix
import android.graphics.PixelFormat
import android.graphics.RadialGradient
import android.graphics.ColorFilter
import android.graphics.drawable.Drawable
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
    // Slime palette: a dark pond, one living green goo, a cool mint glint, dark ink on goo.
    const val ACCENT = 0xFFA7F76A.toInt()      // goo
    const val ACCENT2 = 0xFF5CE1C6.toInt()     // aqua goo (secondary / checked)
    const val GEL_TOP = 0xFFC6FC98.toInt()
    const val GEL_LOW = 0xFF8EE256.toInt()
    const val SEAM = 0xFF4FA332.toInt()        // the richer, thicker lower edge
    const val SHOULDER = 0xFF2F6B4A.toInt()
    const val GLINT = 0xFFBFFFD8.toInt()
    const val INK = 0xFF102012.toInt()
    const val TEXT = 0xFFECF5F0.toInt()
    const val MUTED = 0xFFA8BBB5.toInt()
    const val GLASS = 0xE40E1C1F.toInt()       // dark pond goo, readable over any video
    const val EDGE = 0x33BFFFD8
    const val TRACK = 0x3A6E8C84
    const val BUFFER = 0x55BFFFD8
    const val GOOD = 0xFF6FE08A.toInt()
    const val WARN = 0xFFFFBE3C.toInt()
    const val BAD = 0xFFFF6B7A.toInt()
    const val BG = 0xFF071014.toInt()
    val BADGES = mapOf("8K" to 0xFFFF7AB6, "4K" to 0xFFFF9466, "1440p" to 0xFFFFC266, "1080p" to 0xFFA7F76A,
        "720p" to 0xFF5CE1C6, "HDR10" to 0xFFFFDF5C, "HLG" to 0xFFFFD27A, "Dolby Vision" to 0xFFD9A8FF,
        "Dolby Atmos" to 0xFFA8D1FF, "Embedded" to 0xFF5CF2C1, "Web" to 0xFF5CE1C6, "DVD-Video" to 0xFFD9A8FF).mapValues { it.value.toInt() }
}

fun withAlpha(c: Int, a: Float) = (c and 0x00FFFFFF) or ((a.coerceIn(0f, 1f) * 255).toInt() shl 24)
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

// ============================================================== slime kit ==

/**
 * Jelly physics: one under-damped spring for squash & stretch.  [x] > 0 squashes
 * (wider, shorter), x < 0 stretches; volume is preserved (sy = 1 / sx).  It only asks
 * for frames while it is moving, so a resting slime costs nothing.  With system
 * animations off it snaps straight to its target.
 */
class Jelly(private val view: View, private val stiffness: Float = 420f, private val damping: Float = 12f,
            private val onFrame: (Jelly) -> Unit = { view.invalidate() }) {
    var x = 0f; private set
    private var v = 0f
    private var target = 0f
    private var running = false
    private var last = 0L
    val sx get() = 1f + x
    val sy get() = 1f / (1f + x)
    val moving get() = running

    /** Hold a deformation (e.g. while pressed). */
    fun hold(amount: Float) { target = amount; kick() }
    /** Let go: springs back to rest with a few wobbles. */
    fun release() { target = 0f; kick() }
    /** Add velocity (a flick, a landing). */
    fun poke(velocity: Float) { v += velocity; kick() }
    fun snap(to: Float = 0f) { target = to; x = to; v = 0f; onFrame(this) }

    private val tick = object : Runnable {
        override fun run() {
            val now = System.nanoTime()
            var dt = if (last == 0L) 1f / 60 else ((now - last) / 1e9f).coerceAtMost(1f / 20)
            last = now
            while (dt > 0f) {                                       // fixed 4 ms substeps: stable at any refresh rate
                val h = minOf(dt, 0.004f); dt -= h
                v += (-(x - target) * stiffness - v * damping) * h
                x += v * h
            }
            x = x.coerceIn(-0.45f, 0.6f)
            if (kotlin.math.abs(x - target) < 0.0015f && kotlin.math.abs(v) < 0.02f) { x = target; v = 0f; running = false }
            onFrame(this@Jelly)
            if (running) view.postOnAnimation(this)
        }
    }

    private fun kick() {
        if (!ValueAnimator.areAnimatorsEnabled()) { x = target; v = 0f; running = false; onFrame(this); return }
        if (!running) { running = true; last = 0L; view.postOnAnimation(tick) }
    }
}

/** A slime body: rounded dome, wider and heavier at the bottom (built once per size). */
fun slimePath(out: Path, l: Float, t: Float, r: Float, b: Float): Path {
    val w = r - l; val h = b - t; val cx = (l + r) / 2
    out.reset()
    out.moveTo(cx, t)
    out.cubicTo(cx + w * .36f, t, r, t + h * .38f, r, t + h * .66f)
    out.cubicTo(r, b - h * .04f, cx + w * .32f, b, cx, b)
    out.cubicTo(cx - w * .32f, b, l, b - h * .04f, l, t + h * .66f)
    out.cubicTo(l, t + h * .38f, cx - w * .36f, t, cx, t)
    out.close()
    return out
}

/**
 * Gel material: lighter cap, rich body, thicker darker edge (subsurface depth),
 * one feathered mint glint top-left with a tiny sparkle, and a soft contact shadow.
 * Shaders are built in [layout] only; [draw] never allocates.
 */
class Gel(private val top: Int = Theme.GEL_TOP, private val mid: Int = Theme.ACCENT, private val low: Int = Theme.GEL_LOW,
          private val seam: Int = Theme.SEAM, private val edge: Int = Theme.SHOULDER, private val glintAlpha: Float = .95f) {
    private val body = Paint(Paint.ANTI_ALIAS_FLAG)
    private val depth = Paint(Paint.ANTI_ALIAS_FLAG)
    private val glint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val spark = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = withAlpha(Color.WHITE, .85f) }
    private val shadow = Paint(Paint.ANTI_ALIAS_FLAG)
    private val glintOval = RectF(); private val shadowOval = RectF()
    private var sparkX = 0f; private var sparkY = 0f; private var sparkR = 0f
    private val m = Matrix()

    fun layout(l: Float, t: Float, r: Float, b: Float) {
        val w = r - l; val h = b - t; val cx = (l + r) / 2
        body.shader = LinearGradient(0f, t, 0f, b, intArrayOf(top, mid, low, seam), floatArrayOf(0f, .42f, .84f, 1f), Shader.TileMode.CLAMP)
        val rr = max(w, h) * .72f
        depth.shader = RadialGradient(cx, t + h * .38f, rr, intArrayOf(0, 0, withAlpha(edge, .55f)), floatArrayOf(0f, .62f, 1f), Shader.TileMode.CLAMP)
        val gw = min(w * .4f, h * 1.1f); val gh = min(h * .3f, gw * .62f)
        glintOval.set(l + min(w * .14f, h * .3f), t + h * .09f, l + min(w * .14f, h * .3f) + gw, t + h * .09f + gh)
        glint.shader = RadialGradient(glintOval.centerX(), glintOval.centerY(), gw / 2,
            intArrayOf(withAlpha(Theme.GLINT, glintAlpha), withAlpha(Theme.GLINT, glintAlpha * .32f), 0), floatArrayOf(0f, .5f, 1f), Shader.TileMode.CLAMP)
            .also { m.setScale(1f, gh / gw, glintOval.centerX(), glintOval.centerY()); it.setLocalMatrix(m) }
        sparkX = glintOval.left + gw * .3f; sparkY = glintOval.top + gh * .38f; sparkR = max(1f, min(w, h) * .035f)
        shadowOval.set(l + w * .06f, b - h * .06f, r - w * .06f, b + h * .1f)
        shadow.shader = RadialGradient(cx, shadowOval.centerY(), w * .48f, intArrayOf(0x70000000, 0), null, Shader.TileMode.CLAMP)
            .also { val k = Matrix(); k.setScale(1f, shadowOval.height() / shadowOval.width(), cx, shadowOval.centerY()); it.setLocalMatrix(k) }
    }

    fun drawShadow(c: Canvas) = c.drawOval(shadowOval, shadow)

    fun draw(c: Canvas, path: Path, sparkle: Boolean = true) {
        c.drawPath(path, body)
        c.drawPath(path, depth)
        c.drawOval(glintOval, glint)
        if (sparkle) c.drawCircle(sparkX, sparkY, sparkR, spark)
    }
}

/** Dark pond-goo surface for panels, sheets, chips and cards: thick, translucent, with a mint rim. */
class GooDrawable(private val radius: Float, private val fill: Int = Theme.GLASS, private val rim: Int = Theme.EDGE,
                  private val rimWidth: Float = 1.5f) : Drawable() {
    private val body = Paint(Paint.ANTI_ALIAS_FLAG)
    private val edge = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE; strokeWidth = rimWidth }
    private val r = RectF(); private val e = RectF()
    private var alpha = 255

    override fun onBoundsChange(b: android.graphics.Rect) {
        r.set(b); e.set(b); e.inset(rimWidth / 2, rimWidth / 2)
        val lift = withAlpha(blend(fill, Theme.GLINT, .08f), Color.alpha(fill) / 255f)
        body.shader = LinearGradient(0f, r.top, 0f, r.bottom, intArrayOf(lift, fill, blend(fill, Theme.SHOULDER, .25f)), floatArrayOf(0f, .55f, 1f), Shader.TileMode.CLAMP)
        edge.shader = LinearGradient(0f, r.top, 0f, r.bottom, intArrayOf(rim, withAlpha(rim, Color.alpha(rim) / 255f * .2f), withAlpha(Theme.ACCENT2, .22f)),
            floatArrayOf(0f, .5f, 1f), Shader.TileMode.CLAMP)
    }

    override fun draw(c: Canvas) {
        body.alpha = alpha; edge.alpha = alpha
        val rad = min(radius, r.height() / 2)
        c.drawRoundRect(r, rad, rad, body)
        c.drawRoundRect(e, rad, rad, edge)
    }

    override fun setAlpha(a: Int) { alpha = a; invalidateSelf() }
    override fun setColorFilter(cf: ColorFilter?) { body.colorFilter = cf; edge.colorFilter = cf }
    @Deprecated("Drawable API") override fun getOpacity() = PixelFormat.TRANSLUCENT

    companion object {
        fun blend(a: Int, b: Int, t: Float) = Color.argb(
            (Color.alpha(a) + (Color.alpha(b) - Color.alpha(a)) * t).toInt(), (Color.red(a) + (Color.red(b) - Color.red(a)) * t).toInt(),
            (Color.green(a) + (Color.green(b) - Color.green(a)) * t).toInt(), (Color.blue(a) + (Color.blue(b) - Color.blue(a)) * t).toInt())
    }
}

/**
 * Vector icon on a slime: the primary action is a fat green goo blob that squashes when
 * pressed and wobbles back; other buttons grow a translucent goo bubble under the finger.
 */
@android.annotation.SuppressLint("ViewConstructor")   // created in code, never inflated
class IconButton(ctx: Context, icon: String, private val primary: Boolean = false, private val resting: Float = 0f) : View(ctx) {
    var icon: String = icon
        set(v) { if (v != field) { field = v; contentDescription = v; rebuild(); jelly.poke(if (primary) 3.5f else 2f); invalidate() } }
    private val p = Paint(Paint.ANTI_ALIAS_FLAG)
    private var bubble = resting                                    // 0..1 goo bubble behind a secondary icon
    var checked = false
        set(v) { if (v != field) { field = v; jelly.poke(2.5f) }; invalidate() }
    private val jelly = Jelly(this)
    init { isClickable = true; isFocusable = true; contentDescription = icon }

    // feel from the framework's pressed state: View keeps all click/accessibility handling
    override fun setPressed(pressed: Boolean) {
        if (pressed != isPressed) {
            if (pressed) jelly.hold(if (primary) .16f else .12f) else jelly.release()
            animateBubble(if (pressed) 1f else if (isFocused) .7f else resting)
        }
        super.setPressed(pressed)
    }

    override fun onFocusChanged(gain: Boolean, direction: Int, prev: android.graphics.Rect?) {
        super.onFocusChanged(gain, direction, prev)
        animateBubble(if (gain) .7f else resting); if (gain) jelly.poke(2.2f)                // TV / keyboard focus
    }

    private var bubbleAnim: ValueAnimator? = null
    private fun animateBubble(to: Float) {
        bubbleAnim?.cancel()
        bubbleAnim = ValueAnimator.ofFloat(bubble, to).apply {
            duration = 140; addUpdateListener { bubble = it.animatedValue as Float; invalidate() }; start()
        }
    }

    // geometry and shaders are rebuilt only when size or icon changes: onDraw never allocates
    private val fillPath = Path()
    private val strokePath = Path()
    private val blob = Path()
    private val bubblePath = Path()
    private val tmp = RectF()
    private val gel = Gel()
    private val goo = Gel(withAlpha(Theme.GLINT, .32f), withAlpha(Theme.ACCENT2, .2f), withAlpha(Theme.ACCENT2, .26f),
        withAlpha(Theme.SEAM, .45f), Theme.SHOULDER, glintAlpha = .55f)
    private val ring = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE; color = Theme.TEXT }

    override fun onSizeChanged(w: Int, h: Int, ow: Int, oh: Int) {
        val r = min(w, h) / 2f; val cx = w / 2f; val cy = h / 2f
        slimePath(blob, cx - r * .78f, cy - r * .62f, cx + r * .78f, cy + r * .82f)
        gel.layout(cx - r * .78f, cy - r * .62f, cx + r * .78f, cy + r * .82f)
        slimePath(bubblePath, cx - r * .86f, cy - r * .8f, cx + r * .86f, cy + r * .82f)
        goo.layout(cx - r * .86f, cy - r * .8f, cx + r * .86f, cy + r * .82f)
        ring.strokeWidth = dp(2f)
        rebuild()
    }

    private fun rebuild() {
        fillPath.reset(); strokePath.reset()
        val w = width.toFloat(); val h = height.toFloat(); if (w <= 0f) return
        val r = min(w, h) / 2; val cx = w / 2; val cy = h / 2 + if (primary) r * .12f else 0f
        val s = r * (if (primary) 0.36f else 0.5f)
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
        p.strokeWidth = max(dp(2f), s * 0.17f); p.strokeCap = Paint.Cap.ROUND; p.strokeJoin = Paint.Join.ROUND
    }

    override fun onDraw(c: Canvas) {
        val r = min(width, height) / 2f; val cx = width / 2f; val cy = height / 2f
        val base = cy + r * .82f                                  // slimes squash onto the ground they sit on
        c.save()
        c.scale(jelly.sx, jelly.sy, cx, if (primary) base else cy)
        p.style = Paint.Style.FILL
        if (primary) {
            gel.drawShadow(c); gel.draw(c, blob)
            p.color = Theme.INK
        } else {
            val gooAmt = max(bubble, if (checked) .8f else 0f)
            if (gooAmt > 0.01f) {
                c.save(); val k = .55f + .45f * gooAmt; c.scale(k, k, cx, cy)
                val sl = c.saveLayerAlpha(null, (255 * gooAmt).toInt())
                goo.draw(c, bubblePath, sparkle = false); c.restoreToCount(sl); c.restore()
            }
            p.color = if (checked) Theme.ACCENT else Theme.TEXT
        }
        c.drawPath(fillPath, p)
        p.style = Paint.Style.STROKE; c.drawPath(strokePath, p)
        c.restore()
        if (isFocused && !isInTouchMode) c.drawCircle(cx, cy, r - ring.strokeWidth, ring)   // crisp TV focus rim, never wobbles
    }
}

/**
 * Goo timeline: a translucent gel tube that fills with living green goo.  The playhead
 * is a slime droplet joined to the goo by a meniscus neck; it stretches with drag speed
 * and wobbles when let go.  Buffered goo, chapter gaps and amber ad/sponsor ranges sit in
 * the tube.  Repaints only when the playhead moves ≥ ½ device pixel (or while wobbling).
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
    private val shine = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = withAlpha(Theme.GLINT, .7f); strokeCap = Paint.Cap.ROUND; style = Paint.Style.STROKE }
    private val goo = Paint(Paint.ANTI_ALIAS_FLAG)
    private val rect = RectF()
    private val neck = Path()
    private val drop = Path()
    private val dropGel = Gel()
    private val stretch = Jelly(this, stiffness = 360f, damping = 10f)
    private var lastX = 0f; private var lastT = 0L

    private fun px(t: Double) = if (duration > 0) (width - 2 * pad()) * (t / duration).coerceIn(0.0, 1.0) else 0.0
    private fun pad() = dp(14f)
    private fun maxR() = dp(13f)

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
            MotionEvent.ACTION_DOWN -> { parent?.requestDisallowInterceptTouchEvent(true); dragging = true; animGrow(1f)
                stretch.hold(.12f)                                          // the droplet squashes under the finger
                lastX = e.x; lastT = e.eventTime; pos = t(e.x); onScrub?.invoke(pos, false); invalidate() }
            MotionEvent.ACTION_MOVE -> {
                val dt = (e.eventTime - lastT).coerceAtLeast(1)
                val speed = abs(e.x - lastX) / dt / dp(1f)                   // dp per ms
                stretch.hold((.12f + speed * .16f).coerceAtMost(.5f))        // fast drags smear it along the tube
                lastX = e.x; lastT = e.eventTime
                pos = t(e.x); onScrub?.invoke(pos, false); invalidate() }
            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> { pos = t(e.x); dragging = false; animGrow(0f); stretch.release(); stretch.poke(4f)
                onScrub?.invoke(pos, true); invalidate()
                if (e.actionMasked == MotionEvent.ACTION_UP) performClick() }
        }
        return true
    }

    override fun performClick(): Boolean = super.performClick()

    private var growAnim: ValueAnimator? = null
    private fun animGrow(to: Float) { growAnim?.cancel(); growAnim = ValueAnimator.ofFloat(grow, to).apply { duration = 180; interpolator = DecelerateInterpolator(); addUpdateListener { grow = it.animatedValue as Float; invalidate() }; start() } }

    // segment edges (chapter gaps) and shaders are rebuilt only when width/chapters/duration change
    private var segs = FloatArray(0)
    private var segKey = Triple(-1, emptyList<Double>(), -1.0)

    override fun onSizeChanged(w: Int, h: Int, ow: Int, oh: Int) {
        val cy = h / 2f; val r = maxR()
        goo.shader = LinearGradient(0f, cy - r, 0f, cy + r, intArrayOf(Theme.GEL_TOP, Theme.ACCENT, Theme.GEL_LOW, Theme.SEAM),
            floatArrayOf(.2f, .45f, .68f, .85f), Shader.TileMode.CLAMP)
        slimePath(drop, -r, -r, r, r * .98f)                       // droplet built at max size around (0,0)
        dropGel.layout(-r, -r, r, r * .98f)
        shine.strokeWidth = dp(1.3f)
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

    private fun fill(c: Canvas, sg: FloatArray, upto: Float, cy: Float, th: Float, paint: Paint) {
        var i = 0
        while (i < sg.size) { val a = sg[i]; val b = sg[i + 1]; if (upto <= a) break
            rect.set(a, cy - th / 2, min(b, upto), cy + th / 2); c.drawRoundRect(rect, th / 2, th / 2, paint); i += 2 }
    }

    override fun onDraw(c: Canvas) {
        val x0 = pad(); val x1 = width - pad(); val cy = height / 2f
        val th = dp(6f) + dp(3f) * grow
        val d = if (duration > 0) duration else 1.0
        val sg = segments(x0, x1, d)
        p.shader = null; p.style = Paint.Style.FILL
        p.color = Theme.TRACK; fill(c, sg, x1, cy, th, p)
        if (buffered > 0) { p.color = Theme.BUFFER; fill(c, sg, x0 + (x1 - x0) * (buffered / d).toFloat().coerceIn(0f, 1f), cy, th, p) }
        if (skipRanges.isNotEmpty() && duration > 0) {
            p.color = withAlpha(Theme.WARN, .8f)
            for ((a, b) in skipRanges) {
                val xa = x0 + (x1 - x0) * (a / d).toFloat().coerceIn(0f, 1f); val xb = x0 + (x1 - x0) * (b / d).toFloat().coerceIn(0f, 1f)
                rect.set(xa, cy - th / 2, max(xa + dp(2f), xb), cy + th / 2); c.drawRoundRect(rect, th / 2, th / 2, p)
            }
        }
        val xp = x0 + (x1 - x0) * (pos / d).toFloat().coerceIn(0f, 1f)
        fill(c, sg, xp, cy, th, goo)
        if (xp - x0 > th) c.drawLine(x0 + th / 2, cy - th * .22f, max(x0 + th / 2, xp - dp(10f)), cy - th * .22f, shine)
        if (duration <= 0) return
        // droplet + meniscus: the goo visibly pulls into the playhead
        val k = (dp(8f) + dp(5f) * grow) / maxR()
        val r = maxR() * k
        val sx = stretch.sx; val sy = stretch.sy
        if (xp - x0 > r * 1.6f) {
            val a = xp - r * 1.7f; val nx = xp - r * .5f * sx; val ny = r * .62f * sy
            neck.reset()
            neck.moveTo(a, cy - th / 2); neck.quadTo(xp - r * .95f, cy - th / 2, nx, cy - ny)
            neck.lineTo(nx, cy + ny); neck.quadTo(xp - r * .95f, cy + th / 2, a, cy + th / 2); neck.close()
            c.drawPath(neck, goo)
        }
        c.save()
        c.translate(xp, cy)
        c.scale(k * sx, k * sy)
        dropGel.draw(c, drop)
        c.restore()
    }
}

/**
 * Message toast as a dollop of goo (volume, speed, skipped ads…): it splats in, wobbles,
 * then plops away.
 */
class Pill(ctx: Context) : View(ctx) {
    private val tp = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Theme.TEXT; textSize = ctx.dp(15f); typeface = UI_BOLD; textAlign = Paint.Align.CENTER }
    private var text = ""
    private var bg: GooDrawable? = null
    private val dot = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Theme.ACCENT }
    private val jelly = Jelly(this, stiffness = 380f, damping = 9f) { j -> scaleX = j.sx; scaleY = j.sy }
    private val hide = Runnable {
        animate().alpha(0f).scaleX(1.18f).scaleY(.7f).translationY(dp(10f)).setDuration(200).start()
    }
    init { alpha = 0f }

    fun show(t: String, ms: Long = 1300) {
        val fresh = alpha < .05f
        text = t; requestLayout(); invalidate()
        animate().cancel(); translationY = 0f
        animate().alpha(1f).setDuration(120).start()
        if (fresh) { jelly.snap(-.3f); jelly.release() } else jelly.poke(3f)
        removeCallbacks(hide); postDelayed(hide, ms)
    }

    override fun onMeasure(w: Int, h: Int) = setMeasuredDimension((tp.measureText(text) + dp(56f)).toInt(), (tp.textSize + dp(28f)).toInt())
    override fun onSizeChanged(w: Int, h: Int, ow: Int, oh: Int) {
        pivotX = w / 2f; pivotY = h.toFloat()
        bg = GooDrawable(h / 2f, rim = withAlpha(Theme.ACCENT, .55f), rimWidth = dp(1.5f)).apply { setBounds(0, 0, w, h) }
    }
    override fun onDraw(c: Canvas) {
        bg?.draw(c)
        c.drawCircle(dp(20f), height / 2f, dp(4f), dot)
        c.drawText(text, width / 2f + dp(6f), height / 2f - (tp.descent() + tp.ascent()) / 2, tp)
    }
}

/**
 * The loading / buffering slime: hops, squashes on landing, stretches on take-off and
 * blinks.  It animates only while shown; [asleep] makes a calm, eyes-closed idle slime
 * for empty states and the logo.
 */
class SlimeLoader(ctx: Context, var asleep: Boolean = false, private val bounce: Boolean = true) : View(ctx) {
    private val body = Path()
    private val gel = Gel()
    private val ink = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Theme.INK; strokeCap = Paint.Cap.ROUND }
    private val eyeHi = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.WHITE }
    private val shadow = Paint(Paint.ANTI_ALIAS_FLAG)
    private val eye = RectF(); private val mouth = RectF(); private val sh = RectF()
    private var start = 0L
    private var bl = 0f; private var bt = 0f; private var br = 0f; private var bb = 0f
    private val poke = Jelly(this)
    /** Seconds into the animation to draw, for deterministic snapshots; null = live. */
    var frozenTime: Float? = null

    private val frame = object : Runnable {
        override fun run() { invalidate(); if (animating()) postOnAnimation(this) }
    }
    private fun animating() = isShown && isAttachedToWindow && ValueAnimator.areAnimatorsEnabled() && (bounce || asleep)

    init { isClickable = false }
    /** A friendly prod: the slime wobbles. */
    fun jiggle() = poke.poke(5f)

    override fun onVisibilityChanged(v: View, visibility: Int) {
        super.onVisibilityChanged(v, visibility)
        if (animating()) { start = System.nanoTime(); removeCallbacks(frame); postOnAnimation(frame) }
    }
    override fun onAttachedToWindow() { super.onAttachedToWindow(); if (animating()) postOnAnimation(frame) }
    override fun onDetachedFromWindow() { removeCallbacks(frame); super.onDetachedFromWindow() }

    override fun onSizeChanged(w: Int, h: Int, ow: Int, oh: Int) {
        val s = if (bounce) min(w * .78f, h * .6f) else min(w * .8f, h * .88f)
        bl = (w - s) / 2; br = bl + s; bb = h - s * .12f; bt = bb - s * .8f
        slimePath(body, bl, bt, br, bb); gel.layout(bl, bt, br, bb)
        sh.set(bl + s * .1f, bb - s * .05f, br - s * .1f, bb + s * .08f)
        shadow.shader = RadialGradient(sh.centerX(), sh.centerY(), s * .42f, intArrayOf(0x66000000, 0), null, Shader.TileMode.CLAMP)
            .also { val m = Matrix(); m.setScale(1f, sh.height() / sh.width(), sh.centerX(), sh.centerY()); it.setLocalMatrix(m) }
        ink.strokeWidth = s * .045f
    }

    override fun onDraw(c: Canvas) {
        val s = br - bl; if (s <= 0f) return
        val t = frozenTime ?: if (start == 0L) 0f else ((System.nanoTime() - start) / 1e9f)
        var lift = 0f; var squash = 0f
        if (bounce && !asleep && (frozenTime != null || ValueAnimator.areAnimatorsEnabled())) {
            val u = (t % .95f) / .95f
            if (u < .68f) { val a = u / .68f; lift = s * .32f * kotlin.math.sin(Math.PI * a).toFloat(); squash = -.1f * abs(kotlin.math.cos(Math.PI * a)).toFloat() }
            else squash = .22f * kotlin.math.sin(Math.PI * (u - .68f) / .32f).toFloat()
        } else if (asleep && ValueAnimator.areAnimatorsEnabled()) squash = .03f * kotlin.math.sin(t * 2.4f)     // slow breathing
        squash += poke.x
        val sx = 1f + squash; val sy = 1f / sx
        val k = 1f - lift / (s * .9f)                                  // shadow shrinks as it leaves the ground
        c.save(); c.scale(k, k, sh.centerX(), sh.centerY()); c.drawOval(sh, shadow); c.restore()
        c.save()
        c.translate(0f, -lift)
        c.scale(sx, sy, (bl + br) / 2, bb)
        gel.draw(c, body)
        // face: two glossy eyes and a small smile (eyes close to sleep or blink)
        val cx = (bl + br) / 2; val ey = bt + s * .46f; val dx = s * .17f
        val blink = asleep || (t % 3.1f) in 2.95f..3.1f
        for (side in intArrayOf(-1, 1)) {
            val ex = cx + side * dx
            if (blink) { ink.style = Paint.Style.STROKE; eye.set(ex - s * .06f, ey - s * .03f, ex + s * .06f, ey + s * .05f); c.drawArc(eye, 20f, 140f, false, ink) }
            else {
                ink.style = Paint.Style.FILL; eye.set(ex - s * .05f, ey - s * .085f, ex + s * .05f, ey + s * .085f); c.drawOval(eye, ink)
                c.drawCircle(ex - s * .018f, ey - s * .04f, s * .02f, eyeHi)
            }
        }
        ink.style = Paint.Style.STROKE
        mouth.set(cx - s * .07f, ey + s * .03f, cx + s * .07f, ey + s * .13f); c.drawArc(mouth, 25f, 130f, false, ink)
        c.restore()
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
        p.color = 0x14BFFFD8; c.drawRoundRect(0f, 0f, w, h, dp(8f), dp(8f), p)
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
                    p.color = Color.argb(glowAlpha[i], 167, 247, 106); p.strokeWidth = dp(2f + i * 3)
                    glow.set(br.left - i * dp(2f), br.top - i * dp(2f), br.right + i * dp(2f), br.bottom + i * dp(2f))
                    c.drawRoundRect(glow, dp(10f), dp(10f), p)
                }
                p.style = Paint.Style.FILL; p.color = 0x33A7F76A; c.drawRoundRect(br, dp(10f), dp(10f), p)
                p.style = Paint.Style.STROKE; p.color = Theme.TEXT; p.strokeWidth = dp(2f); c.drawRoundRect(br, dp(10f), dp(10f), p)
            } else { p.color = 0x40FFFFFF; p.strokeWidth = dp(1f); c.drawRoundRect(br, dp(10f), dp(10f), p) }
        }
    }
}
