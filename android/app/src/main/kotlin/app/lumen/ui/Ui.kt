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
    // Goo palette: one living goo colour (chosen on the colour wheel), its cool glints, a pond to float in.
    const val DEFAULT_HUE = 145f
    const val DEFAULT_SAT = .43f
    var hue = DEFAULT_HUE; private set
    var sat = DEFAULT_SAT; private set
    /** Hue of the dark pond behind the goo: teal under mint, and closer to the goo's own hue the further it turns (plum under pink). */
    var pondHue = DEFAULT_HUE + 44f; private set
    @JvmField var GOO = 0                     // the see-through goo body
    @JvmField var GOO_HI = 0                  // near-white highlight of the same goo
    @JvmField var GLINT = 0
    @JvmField var ACCENT = 0                  // richer goo for small marks (checked icons, dots)
    @JvmField var ACCENT2 = 0
    @JvmField var GLASS = 0                   // clear tinted goo panels: video shows through, text stays readable
    @JvmField var EDGE = 0
    @JvmField var BUFFER = 0
    @JvmField var POND = intArrayOf(0, 0, 0)
    @JvmField var POND_GLOW = 0
    const val SHOULDER = 0xFF2F6B4A.toInt()
    const val INK = 0xFF102012.toInt()
    const val TEXT = 0xFFECF5F0.toInt()
    const val MUTED = 0xFFA8BBB5.toInt()
    const val TRACK = 0x3A6E8C84
    const val GOOD = 0xFF6FE08A.toInt()
    const val WARN = 0xFFFFBE3C.toInt()
    const val BAD = 0xFFFF6B7A.toInt()
    const val BG = 0xFF071014.toInt()
    val BADGES = mapOf("8K" to 0xFFFF7AB6, "4K" to 0xFFFF9466, "1440p" to 0xFFFFC266, "1080p" to 0xFFA7F76A,
        "720p" to 0xFF5CE1C6, "HDR10" to 0xFFFFDF5C, "HLG" to 0xFFFFD27A, "Dolby Vision" to 0xFFD9A8FF,
        "Dolby Atmos" to 0xFFA8D1FF, "Embedded" to 0xFF5CF2C1, "Web" to 0xFF5CE1C6, "DVD-Video" to 0xFFD9A8FF).mapValues { it.value.toInt() }

    private val hsv = FloatArray(3)
    fun hsv(h: Float, s: Float, v: Float, a: Float = 1f): Int {
        hsv[0] = ((h % 360f) + 360f) % 360f; hsv[1] = if (mono && h == pondHue) 0f else s.coerceIn(0f, 1f); hsv[2] = v.coerceIn(0f, 1f)
        return withAlpha(Color.HSVToColor(hsv), a)
    }

    /** The goo colour as the wheel shows it (hue, saturation at full brightness). */
    fun gooFor(h: Float, s: Float) = hsv(h, .1f + .9f * s, .97f)

    /** Re-tint everything: [h] hue in degrees, [s] wheel radius 0..1 (centre = clear, edge = vivid). */
    /** True while the palette is the black style: white goo on a black pond. */
    var mono = false; private set

    fun setGoo(h: Float, s: Float, pond: Float? = null, mono: Boolean = false) {
        hue = h; sat = s.coerceIn(0f, 1f); this.mono = mono
        if (mono) { setMono(); return }
        val gs = .1f + .9f * sat
        val dist = abs(((h - DEFAULT_HUE) % 360f + 540f) % 360f - 180f)          // 0 at mint … 180 opposite
        pondHue = pond ?: (h + 44f * (1f - dist / 180f))
        GOO = hsv(h, gs, .97f)
        GOO_HI = hsv(h, gs * .26f, 1f)
        GLINT = hsv(h, gs * .58f, 1f)
        ACCENT = hsv(h - 18f, (gs * 1.3f).coerceAtMost(1f), .97f)
        ACCENT2 = hsv(h + 22f, (gs * 1.3f).coerceAtMost(1f), .88f)
        GLASS = hsv(pondHue, .68f, .15f, .58f)
        EDGE = withAlpha(GLINT, .2f)
        BUFFER = withAlpha(GLINT, .33f)
        POND = intArrayOf(hsv(pondHue, .74f, .21f), hsv(pondHue, .7f, .12f), hsv(pondHue, .66f, .086f))
        POND_GLOW = hsv(h + 22f, .6f, .88f, .3f)
    }

    /** White goo on black: every surface keeps its goo, only the colour drains out of it. */
    private fun setMono() {
        pondHue = -1000f                                   // sentinel: anything tinted "by the pond" turns grey
        GOO = 0xFFF2F4F3.toInt(); GOO_HI = Color.WHITE; GLINT = Color.WHITE
        ACCENT = Color.WHITE; ACCENT2 = 0xFFC9CDCB.toInt()
        GLASS = hsv(0f, 0f, .12f, .62f); EDGE = withAlpha(Color.WHITE, .22f); BUFFER = withAlpha(Color.WHITE, .3f)
        POND = intArrayOf(hsv(0f, 0f, .1f), hsv(0f, 0f, .05f), hsv(0f, 0f, .02f))
        POND_GLOW = withAlpha(Color.WHITE, .1f)
    }

    init { setGoo(DEFAULT_HUE, DEFAULT_SAT) }
}

/** Cool pond backdrop: deep teal water lit from the top-left, so clear goo has colour to show through. */
fun pondBackground(): android.graphics.drawable.Drawable = android.graphics.drawable.LayerDrawable(arrayOf(
    android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM, Theme.POND),
    android.graphics.drawable.GradientDrawable().apply {
        gradientType = android.graphics.drawable.GradientDrawable.RADIAL_GRADIENT; setGradientCenter(.15f, .05f); gradientRadius = 1400f
        colors = intArrayOf(Theme.POND_GLOW, withAlpha(Theme.POND_GLOW, .06f), 0)
    }))

/** A goo surface other views sit in: touching anything on it sends a ripple through it. */
interface GooHost { fun pokeAt(x: Float, y: Float, speed: Float) }

/** Ripple the nearest goo surface this view sits in, at this view's centre. */
fun View.rippleHost(speed: Float) {
    var p = parent; var x = width / 2f; var y = height / 2f; var v: View = this
    while (p is View) {
        x += v.left - p.scrollX + v.translationX; y += v.top - p.scrollY + v.translationY
        if (p is GooHost) { p.pokeAt(x, y, speed); return }
        v = p; p = p.parent
    }
}

/** A view whose goo follows [Theme]: [retint] rebuilds its shaders from the current colours. */
interface Tinted { fun retint() }

/** Re-tint a whole view tree in place (live colour-wheel changes; no activity restart, playback untouched). */
fun View.retintTree() {
    if (this is Tinted) retint()
    (background as? GooDrawable)?.retint()
    if (this is android.widget.AbsListView) (selector as? GooDrawable)?.retint()
    if (this is android.view.ViewGroup) for (i in 0 until childCount) getChildAt(i).retintTree()
    invalidate()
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

// =============================================================== goo kit ==
//
// "Liquid glass, but slime": clear, lit-through goo.  Nothing has weight or falls –
// shapes float centred and only behave like slime: the surface dents where it's
// touched, ripples travel around it, and it settles viscously.  All shaders are built
// per size; per frame only node positions change, and frames are requested only while
// something is actually moving.

/** Spring + damping + viscosity simulation shared by the goo views. */
private fun animOn() = ValueAnimator.areAnimatorsEnabled()

/**
 * Isotropic jelly pulse: [x] > 0 swells wide, < 0 tall, volume kept (sy = 1/sx).
 * Always pivots on the centre: goo here has no "down".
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

    fun hold(amount: Float) { target = amount; kick() }
    fun release() { target = 0f; kick() }
    fun poke(velocity: Float) { v += velocity; kick() }
    fun snap(to: Float = 0f) { target = to; x = to; v = 0f; onFrame(this) }

    private val tick = object : Runnable {
        override fun run() {
            val now = System.nanoTime()
            var dt = if (last == 0L) 1f / 60 else ((now - last) / 1e9f).coerceAtMost(1f / 20)
            last = now
            while (dt > 0f) { val h = minOf(dt, 0.004f); dt -= h; v += (-(x - target) * stiffness - v * damping) * h; x += v * h }
            x = x.coerceIn(-0.4f, 0.5f)
            if (abs(x - target) < 0.0015f && abs(v) < 0.02f) { x = target; v = 0f; running = false }
            onFrame(this@Jelly)
            if (running) view.postOnAnimation(this)
        }
    }

    private fun kick() {
        if (!animOn()) { x = target; v = 0f; running = false; onFrame(this); return }
        if (!running) { running = true; last = 0L; view.postOnAnimation(tick) }
    }
}

/**
 * A goo surface: [n] nodes around a rounded rectangle (or circle), each displaced along
 * its normal by a damped spring and coupled to its neighbours by surface tension, so a
 * poke makes a dent that ripples round the edge and then settles.  An optional ambient
 * morph keeps a free blob gently alive.
 */
class GooBody(private val view: View, private val n: Int = 40) {
    private val rx = FloatArray(n); private val ry = FloatArray(n)
    private val nx = FloatArray(n); private val ny = FloatArray(n)
    private val ang = FloatArray(n)
    private val d = FloatArray(n); private val v = FloatArray(n); private val hold = FloatArray(n)
    val nodes get() = n
    private val rest = FloatArray(n)                  // this goo's own resting irregularity: no two drops are the same shape
    private var cx = 0f; private var cy = 0f; private var size = 1f; private var hw = 1f; private var hh = 1f
    private val rnd = java.util.Random(System.identityHashCode(view).toLong() * 31 + n)
    /** How lumpy the resting shape is, as a fraction of size. */
    var irregularity = .012f
    /** Furthest the surface may bulge outward (px) – keeps the goo inside its view, so nothing clips. */
    var maxOut = Float.MAX_VALUE

    // ---- suspended bubbles: they drift while the goo moves, get pushed by touches, and settle when it rests
    var bubbleCount = 0
        set(v) { field = v.coerceIn(0, 6); seedBubbles() }
    val bx = FloatArray(6); val by = FloatArray(6); val br = FloatArray(6)
    private val bvx = FloatArray(6); private val bvy = FloatArray(6); private val bPhase = FloatArray(6)
    private fun seedBubbles() {
        for (k in 0 until bubbleCount) {
            val a = rnd.nextFloat() * 6.283f; val r = .15f + rnd.nextFloat() * .5f
            bx[k] = kotlin.math.cos(a) * r; by[k] = kotlin.math.sin(a) * r            // normalised: ±1 = inner edge
            br[k] = .025f + rnd.nextFloat() * rnd.nextFloat() * .06f
            bvx[k] = 0f; bvy[k] = 0f; bPhase[k] = rnd.nextFloat() * 100f
        }
    }
    /** Bubble k in view coordinates. */
    fun bubbleX(k: Int) = cx + bx[k] * hw * .72f
    fun bubbleY(k: Int) = cy + by[k] * hh * .72f
    fun bubbleR(k: Int) = max(view.dp(1.1f), size * br[k])

    /** How far the surface near angle [a] has moved, as a vector (for highlights that ride the surface). */
    fun shift(a: Float, out: android.graphics.PointF): android.graphics.PointF {
        var sx = 0f; var sy = 0f; var wsum = 0f
        for (i in 0 until n) { val w = kotlin.math.cos(ang[i] - a).coerceAtLeast(0f).let { it * it * it }; sx += nx[i] * d[i] * w; sy += ny[i] * d[i] * w; wsum += w }
        out.set(if (wsum > 0f) sx / wsum else 0f, if (wsum > 0f) sy / wsum else 0f); return out
    }
    private var running = false; private var last = 0L
    var stiffness = 240f; var damping = 7.5f; var tension = 1400f
    /** Idle morph amplitude as a fraction of the body's size (0 = still). */
    var ambient = 0f; set(v) { field = v; if (v > 0f) kick() }
    var ambientSpeed = 1f
    /** Frames of idle morph left (-1 = forever while shown).  Keeps a resting screen at zero frames. */
    var ambientFrames = -1
    private var budget = -1
    /** Give the idle morph another [frames] frames (on attach, or when touched). */
    fun wake(frames: Int) { budget = frames; kick() }
    /** Seconds into the ambient morph, for deterministic snapshots; null = live clock. */
    var frozenTime: Float? = null
    private var t = 0f

    fun layout(l: Float, t: Float, r: Float, b: Float, radius: Float) {
        val w = r - l; val h = b - t; val rad = min(radius, min(w, h) / 2)
        cx = (l + r) / 2; cy = (t + b) / 2; size = min(w, h); hw = w / 2; hh = h / 2
        val sw = w - 2 * rad; val sh = h - 2 * rad; val arc = (Math.PI * rad / 2).toFloat()
        val total = 2 * sw + 2 * sh + 4 * arc
        // clockwise: top edge, TR arc, right edge, BR arc, bottom edge, BL arc, left edge, TL arc
        val lens = floatArrayOf(sw, arc, sh, arc, sw, arc, sh, arc)
        for (i in 0 until n) {
            var s = total * i / n
            var seg = 0
            while (seg < 7 && s >= lens[seg]) { s -= lens[seg]; seg++ }
            val f = if (lens[seg] > 0f) (s / lens[seg]).coerceIn(0f, 1f) else 0f
            var px: Float; var py: Float; var ox: Float; var oy: Float
            when (seg) {
                0 -> { px = l + rad + s; py = t; ox = 0f; oy = -1f }
                2 -> { px = r; py = t + rad + s; ox = 1f; oy = 0f }
                4 -> { px = r - rad - s; py = b; ox = 0f; oy = 1f }
                6 -> { px = l; py = b - rad - s; ox = -1f; oy = 0f }
                else -> {
                    val ccx = if (seg == 1 || seg == 3) r - rad else l + rad
                    val ccy = if (seg == 1 || seg == 7) t + rad else b - rad
                    val a0 = when (seg) { 1 -> -Math.PI / 2; 3 -> 0.0; 5 -> Math.PI / 2; else -> Math.PI }
                    val an = a0 + f * Math.PI / 2
                    ox = kotlin.math.cos(an).toFloat(); oy = kotlin.math.sin(an).toFloat(); px = ccx + ox * rad; py = ccy + oy * rad
                }
            }
            rx[i] = px; ry[i] = py; nx[i] = ox; ny[i] = oy
            ang[i] = kotlin.math.atan2(py - cy, px - cx)
        }
        // seeded low harmonics: a gently lumpy, one-of-a-kind resting outline
        val r2 = java.util.Random(System.identityHashCode(view).toLong())
        val ph = FloatArray(4) { r2.nextFloat() * 6.283f }; val am = FloatArray(4) { .4f + r2.nextFloat() * .6f }
        for (i in 0 until n) { var o = 0f; for (k in 0 until 4) o += am[k] * kotlin.math.sin((k + 2) * ang[i] + ph[k]) / (k + 2); rest[i] = o * size * irregularity }
        if (!animOn()) settleAmbient()
    }

    private fun ambientAt(i: Int, time: Float): Float {
        if (ambient <= 0f) return 0f
        val a = ang[i]; val tt = time * ambientSpeed
        val fade = if (budget < 0 || !animOn()) 1f else (budget / 60f).coerceAtMost(1f)          // eases to rest over the last second
        return size * ambient * fade * (.55f * kotlin.math.sin(2 * a + 1.3f * tt) + .3f * kotlin.math.sin(3 * a - .9f * tt + 1f) + .15f * kotlin.math.sin(5 * a + 2.1f * tt))
    }

    private fun settleAmbient() { val tt = frozenTime ?: 0f; for (i in 0 until n) { d[i] = min(maxOut, rest[i] + hold[i] + ambientAt(i, tt)); v[i] = 0f } }

    /** Dent the surface at (x, y) and keep it pressed in until [release]. */
    fun press(x: Float, y: Float, depth: Float, spread: Float = .22f) {
        val sg = size * spread
        for (i in 0 until n) { val dx = rx[i] - x; val dy = ry[i] - y; hold[i] = -depth * kotlin.math.exp(-(dx * dx + dy * dy) / (2 * sg * sg)) }
        nudgeBubbles(x, y, depth * 6f)
        kick()
    }
    /** Squeeze evenly all round (keyboard / D-pad press). */
    fun squeeze(depth: Float) { for (i in 0 until n) hold[i] = -depth; kick() }
    fun release() { java.util.Arrays.fill(hold, 0f); kick() }
    /** Flick the surface at (x, y): an outward/inward impulse that ripples away. */
    fun poke(x: Float, y: Float, speed: Float, spread: Float = .25f) {
        val sg = size * spread
        for (i in 0 until n) { val dx = rx[i] - x; val dy = ry[i] - y; v[i] += speed * kotlin.math.exp(-(dx * dx + dy * dy) / (2 * sg * sg)) }
        nudgeBubbles(x, y, abs(speed) * .5f)
        kick()
    }

    /** Push bubbles away from (x, y), stronger the closer they are. */
    private fun nudgeBubbles(x: Float, y: Float, strength: Float) {
        for (k in 0 until bubbleCount) {
            val dx = bubbleX(k) - x; val dy = bubbleY(k) - y; val dist = max(1f, kotlin.math.hypot(dx, dy))
            val f = strength / size * kotlin.math.exp(-dist / size)
            bvx[k] += dx / dist * f; bvy[k] += dy / dist * f
        }
    }
    fun pokeCenter(speed: Float) = poke(cx, cy, speed, spread = 4f)

    private val tick = object : Runnable {
        override fun run() {
            val now = System.nanoTime()
            var dt = if (last == 0L) 1f / 60 else ((now - last) / 1e9f).coerceAtMost(1f / 20)
            last = now; t += dt
            if (budget > 0) budget--
            var moving = ambient > 0f && view.isShown && budget != 0
            while (dt > 0f) {
                val h = minOf(dt, 0.004f); dt -= h
                for (i in 0 until n) {
                    val target = rest[i] + hold[i] + ambientAt(i, t)
                    val lap = d[(i + n - 1) % n] + d[(i + 1) % n] - 2 * d[i]
                    v[i] += (-(d[i] - target) * stiffness - v[i] * damping + lap * tension) * h
                }
                for (i in 0 until n) { d[i] += v[i] * h; if (d[i] > maxOut) { d[i] = maxOut; if (v[i] > 0f) v[i] = 0f } }
                stepBubbles(h, moving)
            }
            if (!moving) for (i in 0 until n) if (abs(d[i] - rest[i] - hold[i]) > .05f || abs(v[i]) > 1f) { moving = true; break }
            if (!moving) for (k in 0 until bubbleCount) if (abs(bvx[k]) + abs(bvy[k]) > .004f) { moving = true; break }
            view.invalidate()
            running = moving
            if (running) view.postOnAnimation(this) else { for (i in 0 until n) { d[i] = min(maxOut, rest[i] + hold[i]); v[i] = 0f }; java.util.Arrays.fill(bvx, 0f); java.util.Arrays.fill(bvy, 0f) }
        }
    }

    /** Bubbles: wander gently while the goo is alive, carried by the surface's motion, kept inside, damped by viscosity. */
    private fun stepBubbles(h: Float, alive: Boolean) {
        if (bubbleCount == 0) return
        var energy = 0f
        for (i in 0 until n) energy += abs(v[i])
        energy = energy / n / max(1f, size)                                  // surface activity, per size
        for (k in 0 until bubbleCount) {
            bPhase[k] += h
            val wander = (if (alive) .55f else 0f) + energy * 4f
            bvx[k] += (kotlin.math.sin(bPhase[k] * 1.7f + k * 2.1f) * .9f + kotlin.math.sin(bPhase[k] * .63f + k)) * wander * h
            bvy[k] += (kotlin.math.cos(bPhase[k] * 1.3f + k * 1.4f) * .9f + kotlin.math.sin(bPhase[k] * .81f + k * 3f)) * wander * h
            bvx[k] -= bvx[k] * 2.6f * h; bvy[k] -= bvy[k] * 2.6f * h              // thick goo
            bx[k] += bvx[k] * h; by[k] += bvy[k] * h
            val rr = kotlin.math.hypot(bx[k], by[k]); val lim = 1f - br[k] * 3f
            if (rr > lim) { bx[k] *= lim / rr; by[k] *= lim / rr; val dot = (bvx[k] * bx[k] + bvy[k] * by[k]) / max(rr, 1e-3f); if (dot > 0f) { bvx[k] -= dot * bx[k] / rr * 1.6f; bvy[k] -= dot * by[k] / rr * 1.6f } }
        }
    }

    fun kick() {
        if (!animOn()) { settleAmbient(); view.invalidate(); return }
        if (!running && view.isAttachedToWindow) { if (budget == 0 && ambient > 0f && ambientFrames > 0) budget = ambientFrames; running = true; last = 0L; view.postOnAnimation(tick) }
    }

    /** Smooth closed outline through the displaced nodes (quadratic splines through midpoints). */
    fun path(out: Path): Path {
        out.reset()
        fun x(i: Int) = rx[i] + nx[i] * d[i]
        fun y(i: Int) = ry[i] + ny[i] * d[i]
        out.moveTo((x(n - 1) + x(0)) / 2, (y(n - 1) + y(0)) / 2)
        for (i in 0 until n) { val j = (i + 1) % n; out.quadTo(x(i), y(i), (x(i) + x(j)) / 2, (y(i) + y(j)) / 2) }
        out.close()
        return out
    }
}

/**
 * Clear goo material, lit from the top-left: a thin body tint that thickens toward the
 * edge (fresnel), light focused through the volume onto the far side (caustic), a bright
 * rim catching the light, and one feathered specular highlight.  No contact shadow –
 * only a faint even halo so it reads over bright video.
 */
class GooMaterial(private val tintOf: () -> Int = { Theme.GOO }, private val center: Float = .1f, private val edge: Float = .48f,
                  private val causticAlpha: Float = .5f, private val rimDp: Float = 1.3f, private val halo: Float = .0f,
                  private val edgeLight: Float = .5f, private val bubbles: Boolean = false,
                  private val specMaxDp: Float = 0f, private val specAlpha: Float = 1f) {
    private val exit = Paint(Paint.ANTI_ALIAS_FLAG)
    private val exitOval = RectF()
    private val bubbleFill = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = withAlpha(Color.WHITE, .1f) }
    private val bubbleRim = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE }
    private val bubbleDot = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = withAlpha(Color.WHITE, .85f) }
    private val sh = android.graphics.PointF()
    private var haloRoom = 0f
    private val body = Paint(Paint.ANTI_ALIAS_FLAG)
    private val caustic = Paint(Paint.ANTI_ALIAS_FLAG)
    private val rim = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE }
    private val spec = Paint(Paint.ANTI_ALIAS_FLAG)
    private val sheen = Paint(Paint.ANTI_ALIAS_FLAG)
    private val glow = Paint(Paint.ANTI_ALIAS_FLAG)
    private val specOval = RectF(); private val sheenOval = RectF(); private val glowRect = RectF()
    private var glowR = 0f

    private var lv: View? = null; private val lb = RectF()
    /** Rebuild with the current tint (after a colour change). */
    fun relayout() { lv?.let { layout(it, lb.left, lb.top, lb.right, lb.bottom) } }

    fun layout(view: View, l: Float, t: Float, r: Float, b: Float) {
        lv = view; lb.set(l, t, r, b); val tint = tintOf()
        val w = r - l; val h = b - t; val cx = (l + r) / 2; val cy = (t + b) / 2; val m = min(w, h)
        // fresnel: thin and clear in the middle, thicker and lit at the edge
        body.shader = RadialGradient(cx - w * .08f, cy - h * .1f, max(w, h) * .6f,
            intArrayOf(withAlpha(GooDrawable.blend(tint, Theme.GLINT, edgeLight * .5f), center), withAlpha(GooDrawable.blend(tint, Theme.GLINT, edgeLight * .62f), (center + edge) / 2),
                withAlpha(GooDrawable.blend(tint, Theme.GLINT, edgeLight), edge)),
            floatArrayOf(0f, .74f, 1f), Shader.TileMode.CLAMP)
        caustic.shader = RadialGradient(cx + w * .2f, cy + h * .26f, m * .5f, intArrayOf(withAlpha(Theme.GLINT, causticAlpha), withAlpha(tint, causticAlpha * .3f), 0),
            floatArrayOf(0f, .45f, 1f), Shader.TileMode.CLAMP)
        rim.strokeWidth = view.dp(rimDp)
        rim.shader = LinearGradient(l, t, r, b, intArrayOf(withAlpha(Color.WHITE, .95f), withAlpha(Theme.GOO_HI, .2f), withAlpha(tint, .15f), withAlpha(Theme.GOO_HI, .85f)),
            floatArrayOf(0f, .38f, .7f, 1f), Shader.TileMode.CLAMP)
        var sw = min(w * .34f, m * .62f); if (specMaxDp > 0f) sw = min(sw, view.dp(specMaxDp))         // a small glint, never a blob over text
        val sh = min(h * .16f, sw * .38f)
        val sy = if (specMaxDp > 0f) min(h * .09f, view.dp(4f)) else h * .12f            // on panels the glint hugs the rim, clear of text
        specOval.set(l + min(w * .16f, m * .22f), t + sy, l + min(w * .16f, m * .22f) + sw, t + sy + sh)
        spec.shader = RadialGradient(specOval.centerX(), specOval.centerY(), sw / 2, intArrayOf(withAlpha(Color.WHITE, specAlpha), withAlpha(Color.WHITE, .85f * specAlpha), withAlpha(Theme.GOO_HI, .25f * specAlpha), 0),
            floatArrayOf(0f, .35f, .62f, 1f), Shader.TileMode.CLAMP).also { val k = Matrix(); k.setScale(1f, sh / sw, specOval.centerX(), specOval.centerY()); it.setLocalMatrix(k) }
        // light scattered inside the volume: a soft glow that sits low and centred
        sheenOval.set(cx - w * .42f, cy - h * .2f, cx + w * .42f, cy + h * .46f)
        sheen.shader = RadialGradient(cx, cy + h * .14f, m * .46f, intArrayOf(withAlpha(GooDrawable.blend(tint, Theme.GLINT, .4f), causticAlpha * .55f), 0),
            null, Shader.TileMode.CLAMP).also { val k = Matrix(); k.setScale(w / m, h / m, cx, cy + h * .14f); it.setLocalMatrix(k) }
        // where the light leaves the drop: a small cool highlight just inside the bottom-right edge
        exitOval.set(cx + w * .1f, b - h * .2f, cx + w * .36f, b - h * .08f)
        exit.shader = RadialGradient(exitOval.centerX(), exitOval.centerY(), exitOval.width() / 2, intArrayOf(withAlpha(Theme.GOO_HI, .75f), 0), null, Shader.TileMode.CLAMP)
            .also { val k = Matrix(); k.setScale(1f, exitOval.height() / exitOval.width(), exitOval.centerX(), exitOval.centerY()); it.setLocalMatrix(k) }
        bubbleRim.strokeWidth = max(1f, view.dp(.8f)); bubbleRim.color = withAlpha(Theme.GOO_HI, .55f)
        // the halo must end inside the view: a halo cut by the view's edge is what makes goo look "clipped"
        val room = if (view.width > 0 && l >= 0f && t >= 0f) min(min(l, t), min(view.width - r, view.height - b)) else 0f
        haloRoom = (room * .9f).coerceIn(0f, view.dp(10f))
        val ext = haloRoom
        glowR = m * .5f + ext
        glowRect.set(l - ext, t - ext, r + ext, b + ext)
        if (ext > 0.5f) glow.shader = RadialGradient(cx, cy, max(w, h) / 2 + ext, intArrayOf(withAlpha(Color.BLACK, halo), withAlpha(Color.BLACK, halo), 0),
            floatArrayOf(0f, (max(w, h) / 2) / (max(w, h) / 2 + ext), 1f), Shader.TileMode.CLAMP)
            .also { val k = Matrix(); k.setScale(1f, (h + 2 * ext) / (w + 2 * ext), cx, cy); it.setLocalMatrix(k) }
    }

    fun drawHalo(c: Canvas) { if (halo > 0f && haloRoom > .5f) c.drawOval(glowRect, glow) }

    /**
     * Paint the goo inside [path].  With a [goo] body, the specular highlight and the caustic ride
     * the surface as it deforms and its bubbles are drawn where they have drifted to.
     * Everything inside is clipped to the outline, so nothing ever pokes out of the goo.
     */
    fun draw(c: Canvas, path: Path, goo: GooBody? = null) {
        c.drawPath(path, body)
        c.save(); c.clipPath(path)
        if (causticAlpha > 0f) {
            if (goo != null) goo.shift(.9f, sh) else sh.set(0f, 0f)
            c.save(); c.translate(sh.x * .8f, sh.y * .8f)
            c.drawPath(path, caustic); c.drawPath(path, sheen); c.drawOval(exitOval, exit)
            c.restore()
        }
        if (goo != null) for (k in 0 until goo.bubbleCount) {
            val x = goo.bubbleX(k); val y = goo.bubbleY(k); val r = goo.bubbleR(k)
            c.drawCircle(x, y, r, bubbleFill); c.drawCircle(x, y, r, bubbleRim); c.drawCircle(x - r * .35f, y - r * .35f, r * .28f, bubbleDot)
        }
        if (goo != null) goo.shift(-2.2f, sh) else sh.set(0f, 0f)
        c.save(); c.translate(sh.x * .9f, sh.y * .9f); c.drawOval(specOval, spec); c.restore()
        c.restore()
        c.drawPath(path, rim)
    }
}

/** Static goo-glass surface for panels, sheets, chips and cards: translucent tint, lit rim, inner sheen. */
class GooDrawable(private val radius: Float, private val fillOf: () -> Int = { Theme.GLASS }, private val rimOf: () -> Int = { Theme.EDGE },
                  private val rimWidth: Float = 1.5f) : Drawable() {
    fun retint() { onBoundsChange(bounds); invalidateSelf() }
    private val body = Paint(Paint.ANTI_ALIAS_FLAG)
    private val edge = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE; strokeWidth = rimWidth }
    private val sheen = Paint(Paint.ANTI_ALIAS_FLAG)
    private val r = RectF(); private val e = RectF(); private val s = RectF()
    private var alpha = 255

    override fun onBoundsChange(b: android.graphics.Rect) {
        r.set(b); e.set(b); e.inset(rimWidth / 2, rimWidth / 2)
        val fill = fillOf(); val rim = rimOf()
        val a = Color.alpha(fill) / 255f
        body.shader = LinearGradient(r.left, r.top, r.right, r.bottom,
            intArrayOf(withAlpha(blend(fill, Theme.GLINT, .1f), a), fill, withAlpha(blend(fill, Theme.ACCENT, .14f), min(1f, a * 1.08f))),
            floatArrayOf(0f, .5f, 1f), Shader.TileMode.CLAMP)
        edge.shader = LinearGradient(r.left, r.top, r.right, r.bottom,
            intArrayOf(withAlpha(Color.WHITE, Color.alpha(rim) / 255f * 1.6f), withAlpha(rim, Color.alpha(rim) / 255f * .25f), withAlpha(Theme.GLINT, Color.alpha(rim) / 255f * 1.1f)),
            floatArrayOf(0f, .5f, 1f), Shader.TileMode.CLAMP)
        s.set(r.left + rimWidth, r.top + rimWidth, r.right - rimWidth, r.top + min(r.height() * .45f, radius * 1.4f))
        sheen.shader = LinearGradient(0f, s.top, 0f, s.bottom, intArrayOf(withAlpha(Color.WHITE, .07f), 0), null, Shader.TileMode.CLAMP)
    }

    override fun draw(c: Canvas) {
        body.alpha = alpha; edge.alpha = alpha; sheen.alpha = alpha
        val rad = min(radius, r.height() / 2)
        c.drawRoundRect(r, rad, rad, body)
        if (rad > 0f) c.drawRoundRect(s, rad, rad, sheen) else c.drawRect(s, sheen)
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
 * Vector icon in a drop of goo.  The primary action is a clear green goo orb; other
 * buttons grow a clear goo bubble under the finger.  Touching dents the surface right
 * where the finger is; letting go ripples it back.
 */
@android.annotation.SuppressLint("ViewConstructor")   // created in code, never inflated
class IconButton(ctx: Context, icon: String, private val primary: Boolean = false, private val resting: Float = 0f) : View(ctx), Tinted {
    override fun retint() { orb.relayout(); clear.relayout(); invalidate() }
    var icon: String = icon
        set(v) { if (v != field) { field = v; contentDescription = v; rebuild(); goo.pokeCenter(if (primary) 260f else 160f); invalidate() } }
    private val p = Paint(Paint.ANTI_ALIAS_FLAG)
    private var bubble = resting
    var checked = false
        set(v) { if (v != field) { field = v; goo.pokeCenter(180f) }; invalidate() }
    private val goo = GooBody(this, if (primary) 44 else 36).apply {
        irregularity = if (primary) .018f else .014f
        if (primary) bubbleCount = 2 + (System.identityHashCode(this@IconButton) and 1)
    }
    private val jelly = Jelly(this, stiffness = 380f, damping = 10f)
    private var touchX = -1f; private var touchY = -1f
    init { isClickable = true; isFocusable = true; contentDescription = icon }

    @android.annotation.SuppressLint("ClickableViewAccessibility")   // only records where the finger is; super handles the click
    override fun onTouchEvent(e: MotionEvent): Boolean {
        if (e.actionMasked == MotionEvent.ACTION_DOWN) { touchX = e.x; touchY = e.y }
        return super.onTouchEvent(e)
    }

    override fun setPressed(pressed: Boolean) {
        if (pressed != isPressed) {
            val r = min(width, height) / 2f
            if (pressed) {
                if (touchX >= 0f) goo.press(touchX, touchY, r * .2f) else goo.squeeze(r * .08f)
                jelly.hold(.03f); rippleHost(dp(120f))
            } else { goo.release(); jelly.release(); jelly.poke(.9f) }
            animateBubble(if (pressed) 1f else if (isFocused) .7f else resting)
            if (!pressed) { touchX = -1f; touchY = -1f }
        }
        super.setPressed(pressed)
    }

    override fun onFocusChanged(gain: Boolean, direction: Int, prev: android.graphics.Rect?) {
        super.onFocusChanged(gain, direction, prev)
        animateBubble(if (gain) .7f else resting); if (gain) goo.pokeCenter(140f)               // TV / keyboard focus
    }

    private var bubbleAnim: ValueAnimator? = null
    private fun animateBubble(to: Float) {
        bubbleAnim?.cancel()
        bubbleAnim = ValueAnimator.ofFloat(bubble, to).apply { duration = 160; addUpdateListener { bubble = it.animatedValue as Float; invalidate() }; start() }
    }

    // geometry and shaders are rebuilt only when size or icon changes; per frame only the outline moves
    private val fillPath = Path()
    private val strokePath = Path()
    private val outline = Path()
    private val tmp = RectF()
    private val orb = GooMaterial({ Theme.GOO }, center = .16f, edge = .74f, causticAlpha = .6f, halo = .12f, edgeLight = .7f)
    private val clear = GooMaterial({ Theme.GOO_HI }, center = .05f, edge = .3f, causticAlpha = .35f, rimDp = 1.1f, edgeLight = .7f)
    private val ring = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE; color = Theme.TEXT }

    override fun onSizeChanged(w: Int, h: Int, ow: Int, oh: Int) {
        val r = min(w, h) / 2f; val cx = w / 2f; val cy = h / 2f; val k = if (primary) .82f else .8f
        goo.layout(cx - r * k, cy - r * k, cx + r * k, cy + r * k, r * k)
        goo.maxOut = r * (1f - k * 1.035f) * .85f                             // bulges stay inside the view: nothing clips
        orb.layout(this, cx - r * k, cy - r * k, cx + r * k, cy + r * k)
        clear.layout(this, cx - r * k, cy - r * k, cx + r * k, cy + r * k)
        ring.strokeWidth = dp(2f)
        p.setShadowLayer(dp(2f), 0f, 0f, withAlpha(Color.BLACK, .55f))       // glyph stays crisp over any video
        rebuild()
    }

    private fun rebuild() {
        fillPath.reset(); strokePath.reset()
        val w = width.toFloat(); val h = height.toFloat(); if (w <= 0f) return
        val r = min(w, h) / 2; val cx = w / 2; val cy = h / 2
        val s = r * (if (primary) 0.4f else 0.5f)
        fun box(x0: Float, y0: Float, x1: Float, y1: Float): RectF { tmp.set(cx + x0 * s, cy + y0 * s, cx + x1 * s, cy + y1 * s); return tmp }
        val f = fillPath; val k = strokePath
        when (icon) {
            "play" -> { f.moveTo(cx - .4f * s, cy - .75f * s); f.lineTo(cx + .85f * s, cy); f.lineTo(cx - .4f * s, cy + .75f * s); f.close() }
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
            "palette" -> { k.addCircle(cx, cy, .8f * s, Path.Direction.CW); for ((dx, dy) in listOf(-.35f to -.2f, .1f to -.42f, .4f to -.02f)) f.addCircle(cx + dx * s, cy + dy * s, s * .15f, Path.Direction.CW); f.addCircle(cx - .05f * s, cy + .38f * s, s * .2f, Path.Direction.CW) }
            "bell" -> { k.moveTo(cx - .5f * s, cy + .36f * s); k.cubicTo(cx - .5f * s, cy - .1f * s, cx - .5f * s, cy - .72f * s, cx, cy - .72f * s)
                k.cubicTo(cx + .5f * s, cy - .72f * s, cx + .5f * s, cy - .1f * s, cx + .5f * s, cy + .36f * s); k.lineTo(cx + .7f * s, cy + .5f * s); k.lineTo(cx - .7f * s, cy + .5f * s); k.close()
                f.addCircle(cx, cy + .74f * s, .15f * s, Path.Direction.CW) }
            "dice" -> { k.addRoundRect(box(-.75f, -.75f, .75f, .75f), .28f * s, .28f * s, Path.Direction.CW)
                for ((dx, dy) in listOf(-.36f to -.36f, .36f to .36f, 0f to 0f, .36f to -.36f, -.36f to .36f)) f.addCircle(cx + dx * s, cy + dy * s, .12f * s, Path.Direction.CW) }
            "calendar" -> { k.addRoundRect(box(-.75f, -.6f, .75f, .75f), .2f * s, .2f * s, Path.Direction.CW); k.moveTo(cx - .75f * s, cy - .2f * s); k.lineTo(cx + .75f * s, cy - .2f * s)
                for (x in floatArrayOf(-.38f, .38f)) { k.moveTo(cx + x * s, cy - .85f * s); k.lineTo(cx + x * s, cy - .45f * s) }
                for (x in floatArrayOf(-.38f, 0f, .38f)) f.addCircle(cx + x * s, cy + .25f * s, .09f * s, Path.Direction.CW) }
            "home" -> { k.moveTo(cx - .8f * s, cy - .02f * s); k.lineTo(cx, cy - .75f * s); k.lineTo(cx + .8f * s, cy - .02f * s)
                k.moveTo(cx - .55f * s, cy - .22f * s); k.lineTo(cx - .55f * s, cy + .72f * s); k.lineTo(cx + .55f * s, cy + .72f * s); k.lineTo(cx + .55f * s, cy - .22f * s)
                k.moveTo(cx - .15f * s, cy + .72f * s); k.lineTo(cx - .15f * s, cy + .3f * s); k.lineTo(cx + .15f * s, cy + .3f * s); k.lineTo(cx + .15f * s, cy + .72f * s) }
            "search" -> { k.addCircle(cx - .15f * s, cy - .15f * s, .5f * s, Path.Direction.CW); k.moveTo(cx + .22f * s, cy + .22f * s); k.lineTo(cx + .72f * s, cy + .72f * s) }
            "download" -> { k.moveTo(cx, cy - .78f * s); k.lineTo(cx, cy + .22f * s); k.moveTo(cx - .42f * s, cy - .2f * s); k.lineTo(cx, cy + .22f * s); k.lineTo(cx + .42f * s, cy - .2f * s)
                k.moveTo(cx - .72f * s, cy + .72f * s); k.lineTo(cx + .72f * s, cy + .72f * s) }
            "library" -> { k.addRoundRect(box(-.5f, -.62f, .75f, .75f), .14f * s, .14f * s, Path.Direction.CW); k.moveTo(cx - .78f * s, cy - .35f * s); k.lineTo(cx - .78f * s, cy + .75f * s); k.lineTo(cx + .45f * s, cy + .75f * s)
                f.moveTo(cx + .02f * s, cy - .62f * s); f.lineTo(cx + .45f * s, cy - .62f * s); f.lineTo(cx + .45f * s, cy + .12f * s); f.lineTo(cx + .235f * s, cy - .05f * s); f.lineTo(cx + .02f * s, cy + .12f * s); f.close() }
            "settings" -> { k.addCircle(cx, cy, .26f * s, Path.Direction.CW); k.addCircle(cx, cy, .56f * s, Path.Direction.CW)
                for (i in 0 until 8) { val a = i * Math.PI / 4; val c0 = kotlin.math.cos(a).toFloat(); val s0 = kotlin.math.sin(a).toFloat(); k.moveTo(cx + c0 * .58f * s, cy + s0 * .58f * s); k.lineTo(cx + c0 * .82f * s, cy + s0 * .82f * s) } }
            "heart", "heart-o" -> { val h = if (icon == "heart") f else k; h.moveTo(cx, cy + .7f * s); h.cubicTo(cx - .95f * s, cy + .02f * s, cx - .72f * s, cy - .8f * s, cx, cy - .32f * s); h.cubicTo(cx + .72f * s, cy - .8f * s, cx + .95f * s, cy + .02f * s, cx, cy + .7f * s); h.close() }
            "plus" -> { k.moveTo(cx, cy - .7f * s); k.lineTo(cx, cy + .7f * s); k.moveTo(cx - .7f * s, cy); k.lineTo(cx + .7f * s, cy) }
            "wrench" -> { k.moveTo(cx - .68f * s, cy + .68f * s); k.lineTo(cx + .02f * s, cy - .02f * s); k.addArc(box(-.1f, -.85f, .85f, .1f), 120f, 300f) }
            "arrow" -> { k.moveTo(cx - .55f * s, cy + .55f * s); k.lineTo(cx + .55f * s, cy - .55f * s); k.moveTo(cx - .12f * s, cy - .55f * s); k.lineTo(cx + .55f * s, cy - .55f * s); k.lineTo(cx + .55f * s, cy + .12f * s) }
            "grid" -> for ((x, y) in listOf(-.72f to -.72f, .12f to -.72f, -.72f to .12f, .12f to .12f)) k.addRoundRect(box(x, y, x + .6f, y + .6f), .12f * s, .12f * s, Path.Direction.CW)
            "film" -> { k.addRoundRect(box(-.8f, -.58f, .8f, .58f), .18f * s, .18f * s, Path.Direction.CW); f.moveTo(cx - .2f * s, cy - .28f * s); f.lineTo(cx + .32f * s, cy); f.lineTo(cx - .2f * s, cy + .28f * s); f.close() }
            "external" -> { k.moveTo(cx + .1f * s, cy - .7f * s); k.lineTo(cx + .7f * s, cy - .7f * s); k.lineTo(cx + .7f * s, cy - .1f * s); k.moveTo(cx + .7f * s, cy - .7f * s); k.lineTo(cx - .05f * s, cy + .05f * s)
                k.moveTo(cx + .45f * s, cy + .2f * s); k.lineTo(cx + .45f * s, cy + .7f * s); k.lineTo(cx - .7f * s, cy + .7f * s); k.lineTo(cx - .7f * s, cy - .45f * s); k.lineTo(cx - .2f * s, cy - .45f * s) }
            "trash" -> { k.moveTo(cx - .7f * s, cy - .5f * s); k.lineTo(cx + .7f * s, cy - .5f * s); k.moveTo(cx - .25f * s, cy - .5f * s); k.lineTo(cx - .2f * s, cy - .75f * s); k.lineTo(cx + .2f * s, cy - .75f * s); k.lineTo(cx + .25f * s, cy - .5f * s)
                k.moveTo(cx - .52f * s, cy - .5f * s); k.lineTo(cx - .42f * s, cy + .75f * s); k.lineTo(cx + .42f * s, cy + .75f * s); k.lineTo(cx + .52f * s, cy - .5f * s) }
            "chevron" -> { k.moveTo(cx + .25f * s, cy - .62f * s); k.lineTo(cx - .35f * s, cy); k.lineTo(cx + .25f * s, cy + .62f * s) }
            "check" -> { k.moveTo(cx - .6f * s, cy + .02f * s); k.lineTo(cx - .15f * s, cy + .45f * s); k.lineTo(cx + .62f * s, cy - .45f * s) }
            "music" -> { k.moveTo(cx - .2f * s, cy + .5f * s); k.lineTo(cx - .2f * s, cy - .72f * s); k.lineTo(cx + .6f * s, cy - .5f * s); f.addCircle(cx - .42f * s, cy + .5f * s, .24f * s, Path.Direction.CW) }
            "save" -> { k.moveTo(cx, cy - .8f * s); k.lineTo(cx, cy + .3f * s); k.moveTo(cx - .4f * s, cy - .1f * s); k.lineTo(cx, cy + .3f * s); k.lineTo(cx + .4f * s, cy - .1f * s); k.moveTo(cx - .8f * s, cy + .75f * s); k.lineTo(cx + .8f * s, cy + .75f * s) }
        }
        p.strokeWidth = max(dp(2f), s * 0.17f); p.strokeCap = Paint.Cap.ROUND; p.strokeJoin = Paint.Join.ROUND
    }

    override fun onDraw(c: Canvas) {
        val r = min(width, height) / 2f; val cx = width / 2f; val cy = height / 2f
        c.save(); c.scale(jelly.sx, jelly.sy, cx, cy)
        if (primary) { orb.drawHalo(c); orb.draw(c, goo.path(outline), goo) }
        else {
            val amt = max(bubble, if (checked) .85f else 0f)
            if (amt > 0.01f) {
                c.save(); val k = .6f + .4f * amt; c.scale(k, k, cx, cy)
                val sl = c.saveLayerAlpha(null, (255 * amt).toInt()); clear.draw(c, goo.path(outline), goo); c.restoreToCount(sl)
                c.restore()
            }
        }
        p.color = if (checked && !primary) Theme.GOO else Theme.TEXT
        p.style = Paint.Style.FILL; c.drawPath(fillPath, p)
        p.style = Paint.Style.STROKE; c.drawPath(strokePath, p)
        c.restore()
        if (isFocused && !isInTouchMode) c.drawCircle(cx, cy, r - ring.strokeWidth, ring)   // crisp TV focus rim, never wobbles
    }
}

/**
 * Goo timeline: a clear glass tube that fills with translucent green goo.  The playhead
 * is a goo bead the fill flows into through a cohesive neck; it smears along the tube with
 * drag speed and ripples back when let go.  Buffered range, chapter gaps and amber
 * skip ranges sit in the tube.  Repaints only when the playhead moves ≥ ½ device pixel
 * (or while the bead is still settling).
 */
class SeekBar(ctx: Context) : View(ctx), Tinted {
    override fun retint() { onSizeChanged(width, height, width, height); invalidate() }
    var duration = 0.0; private set
    var pos = 0.0; private set
    private var buffered = 0.0
    var chapters: List<Double> = emptyList(); set(v) { field = v; invalidate() }
    var skipRanges: List<Pair<Double, Double>> = emptyList(); set(v) { field = v; invalidate() }
    var onScrub: ((t: Double, done: Boolean) -> Unit)? = null
    var dragging = false; private set
    private var grow = 0f
    private val p = Paint(Paint.ANTI_ALIAS_FLAG)
    private val tubeRim = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE }
    private val shine = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = withAlpha(Color.WHITE, .75f); strokeCap = Paint.Cap.ROUND; style = Paint.Style.STROKE }
    private val goo = Paint(Paint.ANTI_ALIAS_FLAG)
    private val rect = RectF()
    private val neck = Path()
    private val bead = Path()
    private val beadMat = GooMaterial({ Theme.GOO }, center = .3f, edge = .85f, causticAlpha = .7f, rimDp = 1.2f, edgeLight = .7f)
    private val stretch = Jelly(this, stiffness = 300f, damping = 8f)
    private var lastX = 0f; private var lastT = 0L

    private fun px(t: Double) = if (duration > 0) (width - 2 * pad()) * (t / duration).coerceIn(0.0, 1.0) else 0.0
    private fun pad() = dp(14f)
    private fun maxR() = dp(12f)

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
            MotionEvent.ACTION_DOWN -> { parent?.requestDisallowInterceptTouchEvent(true); dragging = true; animGrow(1f); stretch.hold(.1f)
                lastX = e.x; lastT = e.eventTime; pos = t(e.x); onScrub?.invoke(pos, false); invalidate() }
            MotionEvent.ACTION_MOVE -> {
                val dt = (e.eventTime - lastT).coerceAtLeast(1)
                val speed = abs(e.x - lastX) / dt / dp(1f)                   // dp per ms
                stretch.hold((.1f + speed * .16f).coerceAtMost(.45f))        // fast drags smear the bead along the tube
                lastX = e.x; lastT = e.eventTime
                pos = t(e.x); onScrub?.invoke(pos, false); invalidate() }
            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> { pos = t(e.x); dragging = false; animGrow(0f); stretch.release(); stretch.poke(3f)
                onScrub?.invoke(pos, true); invalidate()
                if (e.actionMasked == MotionEvent.ACTION_UP) performClick() }
        }
        return true
    }

    override fun performClick(): Boolean = super.performClick()

    private var growAnim: ValueAnimator? = null
    private fun animGrow(to: Float) { growAnim?.cancel(); growAnim = ValueAnimator.ofFloat(grow, to).apply { duration = 180; interpolator = DecelerateInterpolator(); addUpdateListener { grow = it.animatedValue as Float; invalidate() }; start() } }

    private var segs = FloatArray(0)
    private var segKey = Triple(-1, emptyList<Double>(), -1.0)

    override fun onSizeChanged(w: Int, h: Int, ow: Int, oh: Int) {
        val cy = h / 2f; val r = maxR()
        goo.shader = LinearGradient(0f, cy - dp(5f), 0f, cy + dp(5f),
            intArrayOf(withAlpha(Theme.GOO_HI, .95f), withAlpha(Theme.GOO, .62f), withAlpha(Theme.GOO, .85f)), floatArrayOf(0f, .5f, 1f), Shader.TileMode.CLAMP)
        tubeRim.strokeWidth = dp(1f)
        tubeRim.shader = LinearGradient(0f, cy - dp(5f), 0f, cy + dp(5f), intArrayOf(withAlpha(Color.WHITE, .45f), withAlpha(Color.WHITE, .05f), withAlpha(Theme.GLINT, .3f)),
            floatArrayOf(0f, .5f, 1f), Shader.TileMode.CLAMP)
        bead.reset(); bead.addCircle(0f, 0f, r, Path.Direction.CW)
        beadMat.layout(this, -r, -r, r, r)
        shine.strokeWidth = dp(1.2f)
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
        p.style = Paint.Style.FILL
        p.color = withAlpha(Color.WHITE, .1f); fill(c, sg, x1, cy, th, p)                 // the clear tube
        fill(c, sg, x1, cy, th, tubeRim)
        if (buffered > 0) { p.color = withAlpha(Theme.GLINT, .22f); fill(c, sg, x0 + (x1 - x0) * (buffered / d).toFloat().coerceIn(0f, 1f), cy, th, p) }
        if (skipRanges.isNotEmpty() && duration > 0) {
            p.color = withAlpha(Theme.WARN, .8f)
            for ((a, b) in skipRanges) {
                val xa = x0 + (x1 - x0) * (a / d).toFloat().coerceIn(0f, 1f); val xb = x0 + (x1 - x0) * (b / d).toFloat().coerceIn(0f, 1f)
                rect.set(xa, cy - th / 2, max(xa + dp(2f), xb), cy + th / 2); c.drawRoundRect(rect, th / 2, th / 2, p)
            }
        }
        val xp = x0 + (x1 - x0) * (pos / d).toFloat().coerceIn(0f, 1f)
        fill(c, sg, xp, cy, th, goo)
        if (xp - x0 > th) c.drawLine(x0 + th / 2, cy - th * .2f, max(x0 + th / 2, xp - dp(12f)), cy - th * .2f, shine)
        if (duration <= 0) return
        val k = (dp(7f) + dp(5f) * grow) / maxR()
        val r = maxR() * k
        val sx = stretch.sx; val sy = stretch.sy
        if (xp - x0 > r * 1.6f) {                                         // cohesive neck: the fill flows into the bead
            val a = xp - r * 1.8f; val nx = xp - r * .5f * sx; val ny = r * .6f * sy
            neck.reset()
            neck.moveTo(a, cy - th / 2); neck.quadTo(xp - r * .95f, cy - th / 2, nx, cy - ny)
            neck.lineTo(nx, cy + ny); neck.quadTo(xp - r * .95f, cy + th / 2, a, cy + th / 2); neck.close()
            c.drawPath(neck, goo)
        }
        c.save(); c.translate(xp, cy); c.scale(k * sx, k * sy)
        beadMat.drawHalo(c); beadMat.draw(c, bead)
        c.restore()
    }
}

/** Toast as a floating drop of dark goo: it swells in with a ripple and dissolves away. */
class Pill(ctx: Context) : View(ctx), Tinted {
    override fun retint() { mat.relayout(); dot.color = Theme.GOO; invalidate() }
    private val tp = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Theme.TEXT; textSize = ctx.dp(15f); typeface = UI_BOLD; textAlign = Paint.Align.CENTER }
    private var text = ""
    private val dot = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Theme.GOO }
    private val goo = GooBody(this, 64).apply { irregularity = .01f; bubbleCount = 2 }
    private val outline = Path()
    private val mat = GooMaterial({ Theme.hsv(Theme.pondHue, .66f, .16f) }, center = .6f, edge = .8f, causticAlpha = 0f, rimDp = 1.4f, edgeLight = .2f)
    private val jelly = Jelly(this, stiffness = 360f, damping = 10f) { j -> scaleX = j.sx; scaleY = j.sy }
    private val hide = Runnable { animate().alpha(0f).scaleX(1.06f).scaleY(1.06f).setDuration(220).start() }
    init { alpha = 0f }

    fun show(t: String, ms: Long = 1300) {
        val fresh = alpha < .05f
        text = t; requestLayout(); invalidate()
        animate().cancel()
        animate().alpha(1f).setDuration(120).start()
        if (fresh) { jelly.snap(-.12f); jelly.release() } else jelly.poke(2f)
        goo.poke(width * .25f, 0f, dp(260f)); goo.poke(width * .75f, height.toFloat(), -dp(200f))
        removeCallbacks(hide); postDelayed(hide, ms)
    }

    override fun onMeasure(w: Int, h: Int) = setMeasuredDimension((tp.measureText(text) + dp(64f)).toInt(), (tp.textSize + dp(36f)).toInt())
    override fun onSizeChanged(w: Int, h: Int, ow: Int, oh: Int) {
        pivotX = w / 2f; pivotY = h / 2f
        val m = dp(4f)
        goo.layout(m, m, w - m, h - m, (h - 2 * m) / 2f); goo.maxOut = m * .85f
        mat.layout(this, m, m, w - m, h - m)
    }
    override fun onDraw(c: Canvas) {
        mat.draw(c, goo.path(outline), goo)
        c.drawCircle(dp(24f), height / 2f, dp(4f), dot)
        c.drawText(text, width / 2f + dp(6f), height / 2f - (tp.descent() + tp.ascent()) / 2, tp)
    }
}

/**
 * A free-floating blob of clear goo that slowly morphs in place (loading, buffering,
 * the logo, empty states).  Tap it and it ripples.  It animates only while shown.
 */
/** [idleSeconds]: how long the free morph runs after it appears or is touched (null = whenever shown, e.g. while loading). */
class SlimeLoader(ctx: Context, morph: Float = .07f, speed: Float = 2.2f, tint: () -> Int = { Theme.GOO }, idleSeconds: Float? = null) : View(ctx), Tinted {
    override fun retint() { mat.relayout(); invalidate() }
    private val frames = idleSeconds?.let { (it * 60).toInt() } ?: -1
    private val goo = GooBody(this, 48).apply { ambient = morph; ambientSpeed = speed; tension = 900f; ambientFrames = frames; irregularity = .03f
        bubbleCount = 3 + (System.identityHashCode(this@SlimeLoader) and 3); if (frames > 0) wake(frames) }
    private val mat = GooMaterial(tint, center = .1f, edge = .66f, causticAlpha = .6f, rimDp = 1.4f, edgeLight = .75f, bubbles = true)
    private val outline = Path()
    var frozenTime: Float? = null
        set(v) { field = v; goo.frozenTime = v; goo.kick() }

    fun jiggle() { if (frames > 0) goo.wake(frames); goo.pokeCenter(dp(240f)) }

    override fun onVisibilityChanged(v: View, visibility: Int) { super.onVisibilityChanged(v, visibility); if (isShown) goo.kick() }
    override fun onAttachedToWindow() { super.onAttachedToWindow(); if (frames > 0) goo.wake(frames) else goo.kick() }

    override fun onSizeChanged(w: Int, h: Int, ow: Int, oh: Int) {
        val s = min(w, h) * .74f; val cx = w / 2f; val cy = h / 2f
        goo.layout(cx - s / 2, cy - s / 2, cx + s / 2, cy + s / 2, s / 2); goo.maxOut = (min(w, h) - s) / 2f * .85f
        mat.layout(this, cx - s / 2, cy - s / 2, cx + s / 2, cy + s / 2)
    }

    @android.annotation.SuppressLint("ClickableViewAccessibility")
    override fun onTouchEvent(e: MotionEvent): Boolean {
        if (!isClickable) return false
        if (e.actionMasked == MotionEvent.ACTION_DOWN) goo.press(e.x, e.y, min(width, height) * .12f)
        if (e.actionMasked == MotionEvent.ACTION_UP || e.actionMasked == MotionEvent.ACTION_CANCEL) goo.release()
        return super.onTouchEvent(e)
    }

    override fun onDraw(c: Canvas) { mat.drawHalo(c); mat.draw(c, goo.path(outline), goo) }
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
