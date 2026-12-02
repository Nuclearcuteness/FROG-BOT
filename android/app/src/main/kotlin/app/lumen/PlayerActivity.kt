package app.lumen

import android.annotation.SuppressLint
import android.app.Activity
import android.app.PictureInPictureParams
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.res.Configuration
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.hardware.display.DisplayManager
import android.media.AudioAttributes
import android.media.AudioFocusRequest
import android.media.AudioManager
import android.media.MediaMetadataRetriever
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.ParcelFileDescriptor
import android.provider.OpenableColumns
import android.text.SpannableStringBuilder
import android.text.Spanned
import android.text.style.ForegroundColorSpan
import android.util.Rational
import android.view.Choreographer
import android.view.GestureDetector
import android.view.Gravity
import android.view.KeyEvent
import android.view.MotionEvent
import android.view.ScaleGestureDetector
import android.view.Surface
import android.view.SurfaceHolder
import android.view.SurfaceView
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.core.content.edit
import androidx.core.net.toUri
import androidx.core.view.WindowCompat
import androidx.core.view.isVisible
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import app.lumen.core.Carver
import app.lumen.core.Embedded
import app.lumen.core.Governor
import app.lumen.core.HlsProxy
import app.lumen.core.Json
import app.lumen.core.Ranking
import app.lumen.core.RawDownloader
import app.lumen.core.Recordings
import app.lumen.core.Scraper
import app.lumen.core.Selection
import app.lumen.core.SkipRange
import app.lumen.core.Skipper
import app.lumen.core.Source
import app.lumen.core.SponsorBlock
import app.lumen.core.Track
import app.lumen.core.copyTo
import app.lumen.ui.DvdHighlights
import app.lumen.ui.FrameGraph
import app.lumen.ui.GooDrawable
import app.lumen.ui.SlimeLoader
import app.lumen.ui.IconButton
import app.lumen.ui.MONO
import app.lumen.ui.Pill
import app.lumen.ui.SeekBar
import app.lumen.ui.Theme
import app.lumen.ui.UI_BOLD
import app.lumen.ui.UI_FONT
import app.lumen.ui.dp
import app.lumen.ui.fmtTime
import app.lumen.ui.GooMenu
import app.lumen.ui.RoundImage
import app.lumen.ui.GooPanel
import app.lumen.ui.gooPrompt
import app.lumen.ui.showGooPicker
import app.lumen.ui.withAlpha
import java.io.File
import java.util.Locale
import java.util.concurrent.Executors
import kotlin.math.abs
import kotlin.math.roundToInt

/**
 * Extras other apps (FrogMode) use to hand Lumen a ready stream: a title, HTTP headers,
 * cover art for audio, and an optional playlist that advances by itself.
 */
object PlayerExtras {
    const val TITLE = "lumen.title"
    const val SUBTITLE = "lumen.subtitle"
    /** Bundle of HTTP headers: User-Agent, Referer, anything else. */
    const val HEADERS = "lumen.headers"
    /** Play the data URI as-is (a known stream): no page scraping first. */
    const val DIRECT = "lumen.direct"
    const val ARTWORK = "lumen.artwork"
    const val PLAYLIST = "lumen.playlist"                 // ArrayList<String> of URLs
    const val PLAYLIST_TITLES = "lumen.playlist.titles"   // ArrayList<String>, same length
    const val INDEX = "lumen.playlist.index"
    /** Don't add to Lumen's recents. */
    const val PRIVATE = "lumen.private"
}

class PlayerActivity : Activity(), Player.Listener, SurfaceHolder.Callback, DvdController.Host {
    private lateinit var app: LumenApp
    private lateinit var mpv: Player
    private lateinit var dvd: DvdController
    private lateinit var dvdMenuBtn: IconButton
    private val ui = Handler(Looper.getMainLooper())
    private val bg = Executors.newFixedThreadPool(3) { r -> Thread(r, "lumen-bg").apply { isDaemon = true } }
    private lateinit var audio: AudioManager

    // ---- views
    private lateinit var root: FrameLayout
    private lateinit var surface: SurfaceView
    private lateinit var dvdLayer: DvdHighlights
    private lateinit var top: LinearLayout
    private lateinit var bottom: LinearLayout
    private lateinit var titleView: TextView
    private lateinit var badgeView: TextView
    private lateinit var seekBar: SeekBar
    private lateinit var timeView: TextView
    private lateinit var tierView: TextView
    private lateinit var playBtn: IconButton
    private lateinit var lockBtn: IconButton
    private lateinit var pill: Pill
    private lateinit var preview: LinearLayout
    private lateinit var previewImg: ImageView
    private lateinit var previewTxt: TextView
    private lateinit var inspector: ScrollView
    private lateinit var inspectorBody: LinearLayout
    private lateinit var graph: FrameGraph
    private lateinit var liveText: TextView

    // ---- state
    private var current: Uri? = null
    private var playUrl: String? = null
    private var localPath: String? = null          // real filesystem path (for sidecars / thumbnails)
    private var pfd: ParcelFileDescriptor? = null
    private var displayTitle = ""
    private var pos = 0.0
    private var duration = 0.0
    private var isPaused = true
    private var loading = false
        set(v) { field = v; updateBusy() }
    private var stalled = false
        set(v) { field = v; updateBusy() }
    private lateinit var loader: SlimeLoader
    /** The hopping slime shows while a source loads or the cache runs dry. */
    private fun updateBusy() { if (::loader.isInitialized) loader.visibility = if (loading || stalled) View.VISIBLE else View.GONE }
    private var selection: Selection? = null
    private var tracks: List<Track> = emptyList()
    private var alternatives: List<Any> = emptyList()   // Embedded or Source
    private var altIndex = 0
    private var extraOpts: Map<String, String> = emptyMap()
    private var playlist: List<Pair<String, String>> = emptyList()
    private var plIndex = 0
    private var directHeaders: Map<String, String> = emptyMap()
    private var directSubtitle: String? = null
    private var directPrivate = false
    private var artworkView: ImageView? = null
    private var proxy: HlsProxy? = null
    private val skipper = Skipper()
    private var skips: List<SkipRange> = emptyList()
    private val governor = Governor(1)
    private var controlsVisible = true
    private var locked = false
    private var fitMode = 0                          // 0 fit, 1 fill (crop), 2 stretch
    private var holdSpeed = false
    private var lastPresent = 0L
    private var refreshHz = 60f
    private var badges: List<String> = emptyList()
    private var webSource: Source? = null
    private val hideControls = Runnable { setControls(false) }
    private var audioFocus: AudioFocusRequest? = null

    // =====================================================================
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        app = LumenApp.of(this)
        audio = getSystemService(AUDIO_SERVICE) as AudioManager
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        immersive()
        mpv = Player.factory(this).also { it.addListener(this) }
        dvd = DvdController(mpv, this)
        buildUi()
        registerReceiver(noisy, IntentFilter(AudioManager.ACTION_AUDIO_BECOMING_NOISY))
        (getSystemService(DISPLAY_SERVICE) as DisplayManager).registerDisplayListener(displayListener, ui)
        updateRefresh()
        ui.postDelayed(tick, 1000)
        handleIntent(intent)
    }

    override fun onNewIntent(intent: Intent) { super.onNewIntent(intent); setIntent(intent); handleIntent(intent) }

    private fun immersive() {
        WindowInsetsControllerCompat(window, window.decorView).apply {
            hide(WindowInsetsCompat.Type.systemBars())
            systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        }
    }

    // =========================================================== UI build ==
    private fun text(size: Float, color: Int = Theme.TEXT, bold: Boolean = false) = TextView(this).apply {
        textSize = size; setTextColor(color); typeface = if (bold) UI_BOLD else UI_FONT; includeFontPadding = false
        setShadowLayer(dp(3f), 0f, 0f, 0x8C000000.toInt())          // readable through the clear goo over bright video
    }

    private fun button(icon: String, sizeDp: Float = 44f, primary: Boolean = false, onClick: (View) -> Unit) =
        IconButton(this, icon, primary).apply {
            layoutParams = LinearLayout.LayoutParams(dp(sizeDp).toInt(), dp(sizeDp).toInt())
            setOnClickListener { v -> onClick(v); bumpControls() }
        }


    @SuppressLint("ClickableViewAccessibility")
    private fun buildUi() {
        root = FrameLayout(this).apply { setBackgroundColor(Color.BLACK) }
        surface = SurfaceView(this).also { it.holder.addCallback(this) }
        root.addView(surface, FrameLayout.LayoutParams(-1, -1, Gravity.CENTER))
        dvdLayer = DvdHighlights(this).apply { visibility = View.GONE }
        root.addView(dvdLayer, FrameLayout.LayoutParams(-1, -1))

        val gestures = View(this).apply { tag = "lumen-gestures" }
        root.addView(gestures, FrameLayout.LayoutParams(-1, -1))
        setupGestures(gestures)

        // top bar: title + quality badges, actions
        top = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(12f).toInt(), dp(10f).toInt(), dp(12f).toInt(), dp(24f).toInt())
            background = GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, intArrayOf(0xB0000000.toInt(), 0))
        }
        top.addView(button("close", 40f) { finish() })
        val titles = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(dp(8f).toInt(), 0, 0, 0) }
        titleView = text(16f, bold = true).apply { maxLines = 1; ellipsize = android.text.TextUtils.TruncateAt.MIDDLE }
        badgeView = text(12f)
        titles.addView(titleView); titles.addView(badgeView)
        top.addView(titles, LinearLayout.LayoutParams(0, -2, 1f))
        dvdMenuBtn = button("dvdmenu", 40f) { dvd.session?.menuCall() }.apply { visibility = View.GONE; contentDescription = "DVD menu" }
        top.addView(dvdMenuBtn)
        top.addView(button("info", 40f) { toggleInspector() })
        top.addView(button("tracks", 40f) { tracksMenu(it) })
        top.addView(button("menu", 40f) { moreMenu(it) })
        root.addView(top, FrameLayout.LayoutParams(-1, -2, Gravity.TOP))

        // bottom glass bar: seekbar + transport
        bottom = GooPanel(this, dp(26f), GooPanel.Kind.Sheet).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(14f).toInt(), dp(6f).toInt(), dp(14f).toInt(), dp(10f).toInt())
        }
        seekBar = SeekBar(this).apply { onScrub = ::onScrub }
        bottom.addView(seekBar, LinearLayout.LayoutParams(-1, dp(34f).toInt()))
        val row = LinearLayout(this).apply { gravity = Gravity.CENTER_VERTICAL }
        playBtn = button("play", 48f, primary = true) { togglePause() }
        row.addView(playBtn)
        row.addView(button("back", 40f) { seekBy(-10.0) })
        row.addView(button("fwd", 40f) { seekBy(10.0) })
        timeView = text(13f).apply { typeface = MONO; setPadding(dp(8f).toInt(), 0, 0, 0) }
        row.addView(timeView, LinearLayout.LayoutParams(0, -2, 1f))
        tierView = text(11f, Theme.GOO_HI, bold = true).apply { setPadding(dp(12f).toInt(), dp(7f).toInt(), dp(12f).toInt(), dp(7f).toInt()); background = GooDrawable(dp(14f), { withAlpha(Theme.GOO, .16f) }, { withAlpha(Theme.GOO, .45f) }, dp(1.2f)); isClickable = true; visibility = View.GONE; setOnClickListener { qualityMenu(it) } }
        row.addView(tierView)
        lockBtn = button("unlock", 40f) { setLocked(!locked) }
        row.addView(lockBtn)
        row.addView(button("fit", 40f) { cycleFit() })
        row.addView(button("speed", 40f) { speedMenu(it) })
        if (packageManager.hasSystemFeature("android.software.picture_in_picture")) row.addView(button("pip", 40f) { enterPip() })
        bottom.addView(row)
        root.addView(bottom, FrameLayout.LayoutParams(-1, -2, Gravity.BOTTOM).apply {
            setMargins(dp(12f).toInt(), 0, dp(12f).toInt(), dp(12f).toInt())
        })

        // scrub preview
        preview = GooPanel(this, dp(16f), GooPanel.Kind.Sheet).apply { orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER; setPadding(dp(8f).toInt(), dp(8f).toInt(), dp(8f).toInt(), dp(8f).toInt()); visibility = View.GONE }
        previewImg = RoundImage(this, dp(10f)).apply { scaleType = ImageView.ScaleType.FIT_CENTER }
        previewTxt = text(13f).apply { gravity = Gravity.CENTER; typeface = MONO }
        preview.addView(previewImg, LinearLayout.LayoutParams(dp(192f).toInt(), dp(108f).toInt()))
        preview.addView(previewTxt)
        root.addView(preview, FrameLayout.LayoutParams(-2, -2, Gravity.BOTTOM or Gravity.START))

        loader = SlimeLoader(this).apply { visibility = View.GONE; contentDescription = "Loading" }
        root.addView(loader, FrameLayout.LayoutParams(dp(104f).toInt(), dp(104f).toInt(), Gravity.CENTER))
        updateBusy()

        pill = Pill(this)
        root.addView(pill, FrameLayout.LayoutParams(-2, -2, Gravity.TOP or Gravity.CENTER_HORIZONTAL).apply { topMargin = dp(76f).toInt() })

        // Media DNA inspector (slides over the right side)
        inspector = ScrollView(this).apply { background = GooDrawable(0f, { Theme.hsv(Theme.pondHue, .6f, .09f, .95f) }, rimWidth = dp(1.5f)); visibility = View.GONE; isFillViewport = true }
        inspectorBody = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(dp(16f).toInt(), dp(16f).toInt(), dp(16f).toInt(), dp(24f).toInt()) }
        inspector.addView(inspectorBody)
        graph = FrameGraph(this)
        liveText = text(11f, Theme.TEXT).apply { typeface = MONO }
        root.addView(inspector, FrameLayout.LayoutParams(dp(380f).toInt().coerceAtMost(resources.displayMetrics.widthPixels), -1, Gravity.END))
        setContentView(root)
        bumpControls()
    }

    /** Background work that can never fail silently: errors are logged and shown. */
    private fun work(block: () -> Unit) {
        if (bg.isShutdown) return
        bg.execute {
            try { block() } catch (e: InterruptedException) { /* activity closing */ } catch (t: Throwable) {
                android.util.Log.e("lumen", "background task failed", t)
                ui.post { toast("Error: ${t.javaClass.simpleName}: ${t.message ?: ""}".take(120), 3000) }
            }
        }
    }

    // ============================================================ sources ==
    private fun handleIntent(i: Intent?) {
        val uri: Uri? = when (i?.action) {
            Intent.ACTION_SEND -> (if (Build.VERSION.SDK_INT >= 33) i.getParcelableExtra(Intent.EXTRA_STREAM, Uri::class.java)
                                   else @Suppress("DEPRECATION") i.getParcelableExtra(Intent.EXTRA_STREAM))
                ?: i.getStringExtra(Intent.EXTRA_TEXT)?.let { Regex("https?://\\S+").find(it)?.value }?.toUri()
            else -> i?.data
        }
        val urls = i?.getStringArrayListExtra(PlayerExtras.PLAYLIST)
        val headers = i?.getBundleExtra(PlayerExtras.HEADERS)?.let { b -> b.keySet().associateWith { b.getString(it).orEmpty() } }.orEmpty()
        directSubtitle = i?.getStringExtra(PlayerExtras.SUBTITLE)
        directPrivate = i?.getBooleanExtra(PlayerExtras.PRIVATE, false) == true
        i?.getStringExtra(PlayerExtras.ARTWORK)?.let { loadArtwork(it) } ?: artworkView?.let { it.setImageDrawable(null); it.visibility = View.GONE }
        if (!urls.isNullOrEmpty()) {
            val titles = i.getStringArrayListExtra(PlayerExtras.PLAYLIST_TITLES).orEmpty()
            playlist = urls.mapIndexed { n, u -> u to (titles.getOrNull(n) ?: u.substringAfterLast('/')) }
            directHeaders = headers
            playAt(i.getIntExtra(PlayerExtras.INDEX, 0).coerceIn(0, playlist.lastIndex)); return
        }
        playlist = emptyList()
        if (uri == null) { if (current == null) finish(); return }
        if (i?.getBooleanExtra(PlayerExtras.DIRECT, false) == true) {
            directHeaders = headers
            openDirect(uri, i.getStringExtra(PlayerExtras.TITLE) ?: uri.lastPathSegment.orEmpty()); return
        }
        open(uri)
    }

    /** Next entry of a handed-over playlist. */
    private fun playAt(n: Int) {
        plIndex = n
        val (url, title) = playlist[n]
        openDirect(url.toUri(), title)
        if (playlist.size > 1) badgeView.text = listOfNotNull(directSubtitle, "${n + 1} / ${playlist.size}").joinToString("  ·  ")
    }

    /** A known stream from another app: play it as-is with its headers (no scraping). */
    private fun openDirect(uri: Uri, title: String) {
        saveResume()
        current = uri; webSource = null; alternatives = emptyList(); altIndex = 0
        skips = emptyList(); skipper.ranges = emptyList(); seekBar.skipRanges = emptyList(); seekBar.chapters = emptyList()
        dvdLayer.visibility = View.GONE
        if (dvd.active) { dvd.close(); dvdMenuBtn.visibility = View.GONE }
        pfd?.close(); pfd = null; localPath = null
        displayTitle = title
        titleView.text = title
        badgeView.text = directSubtitle ?: "Stream"
        extraOpts = directHeaders.mapNotNull { (k, v) -> when (k.lowercase()) { "referer", "referrer" -> "referrer" to v; "user-agent" -> "user-agent" to v; else -> null } }.toMap() +
            (directHeaders.filterKeys { it.lowercase() !in setOf("referer", "referrer", "user-agent") }.takeIf { it.isNotEmpty() }
                ?.let { h -> mapOf("http-header-fields" to h.entries.joinToString(",") { "${it.key}: ${it.value.replace(",", "\\,")}" }) } ?: emptyMap())
        if (!directPrivate) app.remember(uri.toString(), title)
        start(uri.toString(), tag = "Stream")
    }

    /** Cover art behind the controls while an audio stream plays. */
    private fun loadArtwork(url: String) {
        val v = artworkView ?: ImageView(this).apply { scaleType = ImageView.ScaleType.FIT_CENTER; alpha = .95f }.also { iv ->
            artworkView = iv; root.addView(iv, 1, FrameLayout.LayoutParams(-1, -1).apply { setMargins(dp(48f).toInt(), dp(64f).toInt(), dp(48f).toInt(), dp(120f).toInt()) })
        }
        v.visibility = View.GONE
        work {
            val bm = runCatching { java.net.URL(url).openStream().use { android.graphics.BitmapFactory.decodeStream(it) } }.getOrNull() ?: return@work
            ui.post { v.setImageBitmap(bm); v.visibility = View.VISIBLE }
        }
    }

    private fun open(uri: Uri) {
        android.util.Log.d("lumen", "open $uri")
        saveResume()
        current = uri; webSource = null; alternatives = emptyList(); altIndex = 0; extraOpts = emptyMap()
        skips = emptyList(); skipper.ranges = emptyList(); seekBar.skipRanges = emptyList(); seekBar.chapters = emptyList()
        dvdLayer.visibility = View.GONE
        if (dvd.active) { dvd.close(); dvdMenuBtn.visibility = View.GONE }
        pfd?.close(); pfd = null; localPath = null
        displayTitle = uri.lastPathSegment?.substringAfterLast('/') ?: uri.toString()
        when (uri.scheme) {
            "content" -> runCatching {
                contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { c -> if (c.moveToFirst()) c.getString(0)?.let { displayTitle = it } }
                pfd = contentResolver.openFileDescriptor(uri, "r")
                localPath = "/proc/self/fd/${pfd!!.fd}"      // zero-copy: mpv and the carver read the fd directly
            }.onFailure { toast("Can't open: ${it.message}"); return }
            "file", null -> localPath = uri.path
        }
        titleView.text = displayTitle
        badgeView.text = "tracing…"
        app.remember(uri.toString(), displayTitle)
        val path = localPath
        if (path != null) work { prepareLocal(path) } else work { prepareRemote(uri.toString()) }
    }

    /** Local file: play it, unless it's a document/archive/blob – then play the best video inside it. */
    private fun prepareLocal(path: String) {
        android.util.Log.d("lumen", "prepareLocal $path")
        val name = displayTitle.lowercase()
        if (name.endsWith(".iso") || name.endsWith(".img") || name == "video_ts.ifo" || path.endsWith("/VIDEO_TS")) {
            val dir = if (name == "video_ts.ifo" && !path.startsWith("/proc/")) java.io.File(path).parent ?: path else path
            if (dvd.open(dir)) return                         // a DVD: menus and all
        }
        val direct = runCatching { Carver.startsWithContainer(path) }.getOrDefault(true)
        val ext = displayTitle.substringAfterLast('.', "").lowercase()
        val docLike = !direct || ext in setOf("pdf", "zip", "docx", "pptx", "xlsx", "epub", "odt", "odp", "bin")
        if (docLike) {
            val t0 = System.nanoTime()
            val res = runCatching { Carver.scan(path, File(cacheDir, "embedded")) }
            android.util.Log.d("lumen", "scan ${(System.nanoTime() - t0) / 1_000_000} ms → ${res.getOrNull()?.size} found ${res.exceptionOrNull() ?: ""}")
            val found = res.getOrDefault(emptyList())
            if (found.isNotEmpty()) { ui.post { alternatives = found; toast("Found ${found.size} embedded video${if (found.size > 1) "s" else ""}"); playEmbedded(0) }; return }
        }
        android.util.Log.d("lumen", "prepareLocal direct=$direct → play")
        ui.post { start(path) }
    }

    private fun prepareRemote(url: String) {
        val srcs = runCatching { Scraper(app.adblock).resolve(url) }.getOrDefault(emptyList())
        ui.post {
            if (srcs.isEmpty()) { start(url); return@post }                   // rtmp/srt/etc or unknown: let mpv try
            alternatives = srcs
            if (srcs.size > 1) toast("${srcs.size} videos on this page")
            playSource(0)
        }
    }

    private fun playEmbedded(i: Int) {
        android.util.Log.d("lumen", "playEmbedded $i of ${alternatives.size}")
        val e = alternatives.getOrNull(i) as? Embedded ?: return
        altIndex = i
        titleView.text = "$displayTitle  ▸  ${e.where}"
        start(e.mpvUrl(), tag = "Embedded")
    }

    private fun playSource(i: Int) {
        val s = alternatives.getOrNull(i) as? Source ?: return
        altIndex = i; webSource = s
        extraOpts = s.headers.mapNotNull { (k, v) -> when (k.lowercase()) { "referer" -> "referrer" to v; "user-agent" -> "user-agent" to v; else -> null } }.toMap()
        if (s.title.isNotEmpty()) titleView.text = s.title
        val hls = s.isHls && app.adblock.enabled
        val url = if (hls) (proxy ?: HlsProxy(app.adblock).also { p -> proxy = p; p.onRemoved = { n, secs -> ui.post { toast("Ad blocker: removed $n ad segment${if (n > 1) "s" else ""} (${secs.roundToInt()} s)") } } }).wrap(s.url, s.headers)
                  else s.url
        start(url, tag = if (hls) "Web · ad-stripped" else "Web")
        val vid = SponsorBlock.youtubeId(s.page.ifEmpty { current?.toString() })
        if (vid != null && app.adblock.enabled) work { runCatching { SponsorBlock.fetch(vid) }.getOrNull()?.takeIf { it.isNotEmpty() }?.let { r -> ui.post { addSkips(r, "SponsorBlock") } } }
    }

    private var sourceTag: String? = null

    private fun start(url: String, tag: String? = null) {
        android.util.Log.d("lumen", "start $url")
        playUrl = url; sourceTag = tag; loading = true
        pos = 0.0; duration = 0.0; seekBar.set(0.0, 0.0, 0.0); selection = null
        val start = current?.let { app.resumePoint(it.toString() + if (alternatives.isNotEmpty()) "#$altIndex" else "") } ?: 0.0
        val opts = HashMap(extraOpts)
        if (start > 0) { opts["start"] = "%.3f".format(Locale.ROOT, start); toast("Resumed at ${fmtTime(start)}") }
        mpv.load(url, opts)
        requestAudioFocus()
    }

    // ======================================================= mpv events ==
    override fun onEvent(id: Int) {
        when (id) {
            Mpv.EV_FILE_LOADED -> { loading = false; onLoaded() }
            Mpv.EV_PLAYBACK_RESTART -> skipper.jumped(mpv.double("time-pos") ?: pos)   // a seek is deliberate: don't skip where it lands
        }
    }

    override fun onEndFile(reason: Int) {
        if (dvd.active) return                                 // DVD segments end at stills/jumps; the VM decides
        if (reason == Mpv.END_EOF && playlist.isNotEmpty() && plIndex + 1 < playlist.size) { ui.post { playAt(plIndex + 1) }; return }
        if (reason == Mpv.END_ERROR) {
            // couldn't play it directly: maybe it hides videos inside
            val path = localPath
            if (path != null && alternatives.isEmpty()) work {
                val found = runCatching { Carver.scan(path, File(cacheDir, "embedded")) }.getOrDefault(emptyList())
                ui.post { if (found.isNotEmpty()) { alternatives = found; playEmbedded(0) } else toast("Can't play this file") }
            } else toast("Can't play this stream")
        }
    }

    override fun onProperty(name: String, value: Any?) {
        when (name) {
            "time-pos" -> (value as? Double)?.let { p0 ->
                if (loading) return
                val title = dvd.session?.title
                if (dvd.active && (title == null || title.title <= 0)) return   // menus have no timeline
                val p = if (dvd.active) dvd.clock(p0) else p0
                pos = p; seekBar.set(pos = p); updateTime()
                if (app.adblock.enabled) skipper.onPosition(p)?.let { r -> mpv.seek(r.end); toast("Skipped ${r.label} · ${fmtTime(r.end - r.start)}") }
            }
            "duration" -> (value as? Double)?.let { if (!dvd.active) { duration = it; seekBar.set(duration = it); updateTime() } }
            "pause" -> (value as? Boolean)?.let { isPaused = it; playBtn.icon = if (it) "play" else "pause"; updatePip(); if (it) bumpControls() }
            "demuxer-cache-time" -> (value as? Double)?.let { seekBar.set(buffered = it) }
            "paused-for-cache" -> stalled = value == true
            "track-list", "video-params/gamma", "video-params/pixelformat" -> { if (!loading) refreshTracks(); artworkView?.let { a -> if (mpv.tracks().any { it.type == "video" && !it.albumArt }) a.visibility = View.GONE } }
            "chapter-list" -> chapters()
            "container-fps" -> (value as? Double)?.let { matchFrameRate(it) }
            "video-params/aspect" -> updatePip()
            "speed" -> (value as? Double)?.let { if (!holdSpeed && abs(it - 1) > 1e-3) toast("Speed ${"%.2g".format(it)}×") }
        }
    }

    override fun onLog(prefix: String, level: Int, text: String) {}

    private fun onLoaded() {
        refreshTracks(choose = true)
        chapters()
        updatePip()
        val path = localPath?.takeIf { !it.startsWith("/proc/") }
        if (path != null && app.adblock.enabled) {
            val fps = tracks.firstOrNull { it.type == "video" && it.selected }?.fps
            addSkips(Recordings.adRanges(path, chapterList(), fps), null)
        } else if (app.adblock.enabled) addSkips(Recordings.adRanges(null, chapterList()), null)
        governor.resetCounters((mpv.int("frame-drop-count") ?: 0).toLong(), now())
    }

    /** Rank tracks; on load, switch to the best ones if mpv picked something else. */
    private fun refreshTracks(choose: Boolean = false) {
        tracks = mpv.tracks()
        val sel = Ranking.select(tracks, prefLang())
        selection = sel
        if (choose) {
            fun pick(kind: String, prop: String, best: Track?) {
                val cur = tracks.firstOrNull { it.type == kind && it.selected }
                if (best != null && cur?.id != best.id) mpv.set(prop, best.id.toString())
            }
            pick("video", "vid", sel.bestVideo); pick("audio", "aid", sel.bestAudio)
            if (sel.bestSub != null) mpv.set("sid", sel.bestSub!!.id.toString())
            // HDR: hand decoding to MediaCodec zero-copy so real HDR metadata reaches the panel
            val v = sel.bestVideo
            if (v?.hdr != null && hdrDisplay() && !mpv.zeroCopy && app.prefs.getBoolean("hdr_passthrough", true)) {
                toast("${v.hdr} · native HDR output"); switchZeroCopy(true, "HDR")
            }
        }
        val playing = tracks.firstOrNull { it.type == "video" && it.selected }
        badges = Ranking.badges(playing ?: sel.bestVideo, tracks.firstOrNull { it.type == "audio" && it.selected } ?: sel.bestAudio)
        val all = listOfNotNull(sourceTag) + badges + (if (mpv.zeroCopy) listOf("Zero-copy") else emptyList())
        badgeView.text = SpannableStringBuilder().apply {
            all.forEachIndexed { i, b ->
                if (i > 0) append("  ·  ")
                val st = length; append(b)
                val col = Theme.BADGES.entries.firstOrNull { b.startsWith(it.key) }?.value ?: 0xFFC9C9D6.toInt()
                setSpan(ForegroundColorSpan(col), st, length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
            }
        }
        if (inspector.isVisible) buildInspector()
    }

    private fun prefLang(): String = app.prefs.getString("audio_lang", null) ?: Ranking.normLang(Locale.getDefault().language) ?: "eng"

    private fun chapterList(): List<Recordings.Chapter> {
        val js = mpv.str("chapter-list") ?: return emptyList()
        val list = runCatching { Json.parse(js) as List<*> }.getOrNull() ?: return emptyList()
        val starts = list.mapNotNull { ((it as? Map<*, *>)?.get("time") as? Number)?.toDouble() }
        return list.mapIndexedNotNull { i, c ->
            val m = c as? Map<*, *> ?: return@mapIndexedNotNull null
            Recordings.Chapter(starts[i], starts.getOrNull(i + 1) ?: duration, (m["title"] as? String) ?: "Chapter ${i + 1}")
        }
    }

    private fun chapters() { seekBar.chapters = chapterList().map { it.start }.drop(1) }

    private fun addSkips(r: List<SkipRange>, who: String?) {
        if (r.isEmpty()) return
        skips = (skips + r).sortedBy { it.start }
        skipper.ranges = skips
        seekBar.skipRanges = if (app.adblock.enabled) skips.map { it.start to it.end } else emptyList()
        who?.let { toast("$it: ${r.size} segment${if (r.size > 1) "s" else ""} will be skipped") }
    }

    // ===================================================== display / perf ==
    /** The display we're on: the attached view's, else the default one. Never throws. */
    private fun display(): android.view.Display? = window?.decorView?.display
        ?: (getSystemService(DISPLAY_SERVICE) as DisplayManager).getDisplay(android.view.Display.DEFAULT_DISPLAY)

    private fun hdrDisplay(): Boolean = runCatching { display()?.isHdr == true }.getOrDefault(false)

    private fun updateRefresh() {
        refreshHz = display()?.refreshRate ?: 60f
        mpv.set("display-fps-override", refreshHz.toString())
        graph.targetMs = 1000f / refreshHz
    }

    private val displayListener = object : DisplayManager.DisplayListener {
        override fun onDisplayAdded(id: Int) {}
        override fun onDisplayRemoved(id: Int) {}
        override fun onDisplayChanged(id: Int) = updateRefresh()
    }

    /** Ask the panel for a refresh rate that divides evenly by the video's (24p → 48/72/120 Hz): no judder. */
    private fun matchFrameRate(fps: Double) {
        if (fps <= 0 || Build.VERSION.SDK_INT < 30) return
        val s = surface.holder.surface ?: return
        if (!s.isValid) return
        runCatching {
            if (Build.VERSION.SDK_INT >= 31) s.setFrameRate(fps.toFloat(), Surface.FRAME_RATE_COMPATIBILITY_FIXED_SOURCE, Surface.CHANGE_FRAME_RATE_ONLY_IF_SEAMLESS)
            else s.setFrameRate(fps.toFloat(), Surface.FRAME_RATE_COMPATIBILITY_FIXED_SOURCE)
        }
    }

    private fun now() = System.nanoTime() / 1e9

    /** Display-pacing sampler: runs only while the inspector shows the graph (no idle wakeups otherwise). */
    private var sampling = false
    private val frameCb = object : Choreographer.FrameCallback {
        override fun doFrame(t: Long) {
            if (!sampling) return
            if (lastPresent != 0L && !isPaused) { val ms = (t - lastPresent) / 1e6f; if (ms < 250) graph.push(ms) }
            lastPresent = t
            Choreographer.getInstance().postFrameCallback(this)
        }
    }

    private fun setSampling(on: Boolean) {
        if (on == sampling) return
        sampling = on; lastPresent = 0L
        if (on) Choreographer.getInstance().postFrameCallback(frameCb) else Choreographer.getInstance().removeFrameCallback(frameCb)
    }

    /** 1 Hz: quality governor + live inspector stats. */
    private val tick = object : Runnable {
        override fun run() {
            val drops = (mpv.int("frame-drop-count") ?: 0).toLong() + (mpv.int("decoder-frame-drop-count") ?: 0)
            val newTier = governor.step(drops, null, 1000.0 / refreshHz, !isPaused && !loading, now())
            if (newTier != null) applyTier(newTier, governor.reason)
            tierView.text = (if (governor.auto) "AUTO · " else "") + governor.name.uppercase(Locale.ROOT); tierView.visibility = View.VISIBLE
            if (inspector.isVisible) updateLive()
            ui.postDelayed(this, 1000)
        }
    }

    private fun applyTier(t: Int, reason: String) {
        val (name, opts) = governor.tiers[t]
        if ("__zerocopy" in opts) switchZeroCopy(true, reason)
        else {
            if (mpv.zeroCopy) switchZeroCopy(false, reason)
            opts.forEach { (k, v) -> mpv.set(k, v) }
        }
        if (reason != "manual") toast("Quality $name — $reason")
    }

    private fun switchZeroCopy(on: Boolean, why: String) {
        if (mpv.zeroCopy == on) return
        val url = playUrl ?: return
        val p = pos
        mpv.setZeroCopy(on)
        val opts = HashMap(extraOpts); if (p > 0) opts["start"] = "%.3f".format(Locale.ROOT, p)
        loading = true
        mpv.load(url, opts)
        if (why != "HDR") toast(if (on) "Zero-copy decoding ($why)" else "GPU renderer")
    }

    // ============================================================ surface ==
    override fun surfaceCreated(holder: SurfaceHolder) { mpv.attach(holder.surface) }
    override fun surfaceChanged(holder: SurfaceHolder, format: Int, w: Int, h: Int) { mpv.resize(w, h); applyFit() }
    override fun surfaceDestroyed(holder: SurfaceHolder) { mpv.detach() }

    private fun cycleFit() { fitMode = (fitMode + 1) % 3; applyFit(); toast(listOf("Fit", "Fill (crop)", "Stretch")[fitMode]) }
    private fun applyFit() {
        mpv.set("panscan", if (fitMode == 1) "1.0" else "0.0")
        mpv.set("keepaspect", if (fitMode == 2) "no" else "yes")
    }

    // ============================================================ controls ==
    private fun togglePause() { mpv.paused = !mpv.paused }
    private fun seekBy(d: Double) {
        if (dvd.active) { dvd.session?.seek(pos + d); toast((if (d > 0) "+" else "−") + "${abs(d).roundToInt()} s", 600); return }
        mpv.seekRel(d); toast((if (d > 0) "+" else "−") + "${abs(d).roundToInt()} s", 600) }

    private fun onScrub(t: Double, done: Boolean) {
        if (dvd.active) { if (done) { dvd.session?.seek(t); preview.visibility = View.GONE } ; return }
        if (done) { mpv.seek(t, exact = true); preview.visibility = View.GONE; bumpControls(); return }
        mpv.seek(t, exact = false)
        previewTxt.text = fmtTime(t, duration >= 3600) + (chapterList().lastOrNull { it.start <= t }?.let { "\n${it.title}" } ?: "")
        preview.visibility = View.VISIBLE
        val loc = IntArray(2); seekBar.getLocationInWindow(loc)
        val x = loc[0] + seekBar.width * (t / duration.coerceAtLeast(1e-6)).toFloat()
        preview.translationX = (x - preview.width / 2f).coerceIn(dp(8f), root.width - preview.width - dp(8f))
        preview.translationY = -(root.height - loc[1]).toFloat() - dp(8f)
        thumbAt(t)
    }

    private val thumbCache = HashMap<Int, Bitmap>()
    private var thumbJob = 0
    /** Scrub thumbnails for local media (keyframe-nearest, background thread, cached per 2 s bucket). */
    private fun thumbAt(t: Double) {
        val key = (t / 2).toInt()
        thumbCache[key]?.let { previewImg.setImageBitmap(it); return }
        val path = localPath ?: return
        val job = ++thumbJob
        work {
            if (job != thumbJob) return@work
            val bmp = runCatching {
                MediaMetadataRetriever().run {
                    setDataSource(path)
                    val b = if (Build.VERSION.SDK_INT >= 27) getScaledFrameAtTime((t * 1e6).toLong(), MediaMetadataRetriever.OPTION_CLOSEST_SYNC, 384, 216)
                            else getFrameAtTime((t * 1e6).toLong(), MediaMetadataRetriever.OPTION_CLOSEST_SYNC)
                    release(); b
                }
            }.getOrNull() ?: return@work
            ui.post { thumbCache[key] = bmp; if (job == thumbJob) previewImg.setImageBitmap(bmp) }
        }
    }

    private fun updateTime() { timeView.text = "${fmtTime(pos, duration >= 3600)} / ${fmtTime(duration, duration >= 3600)}" }

    private fun setControls(show: Boolean) {
        controlsVisible = show
        val views = if (locked) listOf(top, bottom) else listOf(top, bottom)
        views.forEach { v ->
            v.animate().cancel()
            if (show) { v.visibility = View.VISIBLE; v.animate().alpha(1f).setDuration(180).start() }
            else v.animate().alpha(0f).setDuration(260).withEndAction { v.visibility = View.INVISIBLE }.start()
        }
        if (locked && show) { top.visibility = View.INVISIBLE; bottom.visibility = View.VISIBLE; bottom.alpha = 1f }
        if (!show) immersive()
    }

    private fun bumpControls() {
        if (!controlsVisible) setControls(true)
        ui.removeCallbacks(hideControls)
        if (!isPaused) ui.postDelayed(hideControls, 3000)
    }

    private fun setLocked(l: Boolean) {
        locked = l
        lockBtn.icon = if (l) "lock" else "unlock"
        for (i in 0 until (lockBtn.parent as ViewGroup).childCount) (lockBtn.parent as ViewGroup).getChildAt(i).let { if (it !== lockBtn) it.visibility = if (l) View.INVISIBLE else View.VISIBLE }
        seekBar.isEnabled = !l; seekBar.alpha = if (l) 0.3f else 1f
        toast(if (l) "Controls locked" else "Unlocked")
        bumpControls()
    }

    private fun toast(t: String, ms: Long = 1300) = pill.show(t, ms)

    // ============================================================ gestures ==
    @SuppressLint("ClickableViewAccessibility")
    private fun setupGestures(v: View) {
        var mode = 0                // 0 none, 1 seek, 2 volume, 3 brightness
        var startX = 0f; var startY = 0f; var startPos = 0.0; var startVol = 0f; var startBright = 0f
        val gd = GestureDetector(this, object : GestureDetector.SimpleOnGestureListener() {
            override fun onSingleTapConfirmed(e: MotionEvent): Boolean {
                if (dvdLayer.isVisible) return dvdTap(e.x, e.y)
                setControls(!controlsVisible); if (controlsVisible) bumpControls(); return true
            }
            override fun onDoubleTap(e: MotionEvent): Boolean {
                if (locked) return true
                val third = v.width / 3f
                when { e.x < third -> seekBy(-10.0); e.x > 2 * third -> seekBy(10.0); else -> togglePause() }
                return true
            }
            override fun onLongPress(e: MotionEvent) {
                if (locked || isPaused) return
                holdSpeed = true; mpv.set("speed", "2.0"); toast("2× while held", 900)
            }
        })
        val sg = ScaleGestureDetector(this, object : ScaleGestureDetector.SimpleOnScaleGestureListener() {
            override fun onScaleEnd(d: ScaleGestureDetector) {
                if (locked) return
                fitMode = if (d.scaleFactor > 1f || d.currentSpan > d.previousSpan) 1 else 0
                applyFit(); toast(if (fitMode == 1) "Fill (crop)" else "Fit")
            }
        })
        v.setOnTouchListener { _, e ->
            sg.onTouchEvent(e); gd.onTouchEvent(e)
            if (locked || sg.isInProgress || e.pointerCount > 1) return@setOnTouchListener true
            when (e.actionMasked) {
                MotionEvent.ACTION_DOWN -> { mode = 0; startX = e.x; startY = e.y; startPos = pos
                    startVol = audio.getStreamVolume(AudioManager.STREAM_MUSIC).toFloat()
                    startBright = window.attributes.screenBrightness.takeIf { it >= 0 } ?: 0.5f }
                MotionEvent.ACTION_MOVE -> {
                    val dx = e.x - startX; val dy = e.y - startY
                    if (mode == 0 && (abs(dx) > dp(24f) || abs(dy) > dp(24f))) mode = if (abs(dx) > abs(dy)) 1 else if (startX < v.width / 2) 3 else 2
                    when (mode) {
                        1 -> if (duration > 0) { val t = (startPos + dx / v.width * minOf(duration, 300.0)).coerceIn(0.0, duration)
                                mpv.seek(t, exact = false); toast("${fmtTime(t)}  (${if (t >= startPos) "+" else "−"}${fmtTime(abs(t - startPos))})", 700) }
                        2 -> { val max = audio.getStreamMaxVolume(AudioManager.STREAM_MUSIC)
                               val nv = (startVol - dy / v.height * max * 1.5f).roundToInt().coerceIn(0, max)
                               audio.setStreamVolume(AudioManager.STREAM_MUSIC, nv, 0); toast("Volume ${nv * 100 / max}%", 700) }
                        3 -> { val b = (startBright - dy / v.height * 1.5f).coerceIn(0.01f, 1f)
                               window.attributes = window.attributes.apply { screenBrightness = b }; toast("Brightness ${(b * 100).roundToInt()}%", 700) }
                    }
                }
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    if (mode == 1) mpv.seek(pos, exact = true)
                    if (holdSpeed) { holdSpeed = false; mpv.set("speed", "1.0") }
                    mode = 0
                }
            }
            true
        }
    }

    // ===================================================== keys (TV / BT) ==
    override fun dispatchKeyEvent(e: KeyEvent): Boolean {
        if (e.action != KeyEvent.ACTION_DOWN) return super.dispatchKeyEvent(e)
        if (dvdLayer.isVisible && dvdKey(e.keyCode)) return true
        val focusInControls = controlsVisible && currentFocus != null && currentFocus !== root
        when (e.keyCode) {
            KeyEvent.KEYCODE_MEDIA_PLAY_PAUSE, KeyEvent.KEYCODE_SPACE, KeyEvent.KEYCODE_HEADSETHOOK -> { togglePause(); return true }
            KeyEvent.KEYCODE_MEDIA_PLAY -> { mpv.paused = false; return true }
            KeyEvent.KEYCODE_MEDIA_PAUSE -> { mpv.paused = true; return true }
            KeyEvent.KEYCODE_MEDIA_FAST_FORWARD, KeyEvent.KEYCODE_L -> { seekBy(10.0); return true }
            KeyEvent.KEYCODE_MEDIA_REWIND, KeyEvent.KEYCODE_J -> { seekBy(-10.0); return true }
            KeyEvent.KEYCODE_DPAD_LEFT -> if (!focusInControls) { seekBy(-10.0); bumpControls(); return true }
            KeyEvent.KEYCODE_DPAD_RIGHT -> if (!focusInControls) { seekBy(10.0); bumpControls(); return true }
            KeyEvent.KEYCODE_DPAD_CENTER, KeyEvent.KEYCODE_ENTER -> if (!controlsVisible) { togglePause(); bumpControls(); return true }
            KeyEvent.KEYCODE_DPAD_UP, KeyEvent.KEYCODE_DPAD_DOWN -> if (!controlsVisible) { bumpControls(); playBtn.requestFocus(); return true }
            KeyEvent.KEYCODE_I, KeyEvent.KEYCODE_INFO -> { toggleInspector(); return true }
            KeyEvent.KEYCODE_MEDIA_NEXT, KeyEvent.KEYCODE_PAGE_DOWN -> dvd.session?.let { it.nextChapter(); toast("Next chapter"); return true }
            KeyEvent.KEYCODE_MEDIA_PREVIOUS, KeyEvent.KEYCODE_PAGE_UP -> dvd.session?.let { it.prevChapter(); toast("Previous chapter"); return true }
            KeyEvent.KEYCODE_MENU, KeyEvent.KEYCODE_DVR -> dvd.session?.let { it.menuCall(); return true }
        }
        bumpControls()
        return super.dispatchKeyEvent(e)
    }

    // ================================================================= DVD ==
    private fun dvdInMenu() = dvd.session?.menu?.let { it.inMenu && it.buttons.isNotEmpty() } == true

    private fun dvdTap(x: Float, y: Float): Boolean {
        if (!dvdInMenu()) { setControls(!controlsVisible); return true }
        val (dx, dy) = dvdLayer.toDvd(x, y) ?: return true
        val ok = dvd.session?.mouseClick(dx, dy)
        android.util.Log.d("lumen", "dvd tap ($x,$y) → disc ($dx,$dy) activate=$ok")
        return true
    }

    private fun dvdKey(code: Int): Boolean {
        val s = dvd.session ?: return false
        if (!dvdInMenu()) return false
        return when (code) {
            KeyEvent.KEYCODE_DPAD_UP -> s.select("up"); KeyEvent.KEYCODE_DPAD_DOWN -> s.select("down")
            KeyEvent.KEYCODE_DPAD_LEFT -> s.select("left"); KeyEvent.KEYCODE_DPAD_RIGHT -> s.select("right")
            KeyEvent.KEYCODE_DPAD_CENTER, KeyEvent.KEYCODE_ENTER, KeyEvent.KEYCODE_BUTTON_A -> s.activate()
            else -> return false
        }.let { true }
    }

    /** Mouse / trackpad / TV pointer hover highlights menu buttons. */
    override fun dispatchGenericMotionEvent(e: MotionEvent): Boolean {
        if (e.actionMasked == MotionEvent.ACTION_HOVER_MOVE && dvdInMenu())
            dvdLayer.toDvd(e.x, e.y)?.let { (x, y) -> dvd.session?.mouseMove(x, y); return true }
        return super.dispatchGenericMotionEvent(e)
    }

    override fun onDvdOpened(s: app.lumen.core.DvdSession) {
        titleView.text = s.discTitle
        dvdMenuBtn.visibility = View.VISIBLE
        val titles = s.titles()
        badges = listOf("DVD-Video", "${titles.size} titles", "Menus")
        badgeView.text = badges.joinToString("  ·  ")
        sourceTag = null
        loading = false
    }

    override fun onDvdMenu(m: app.lumen.core.DvdSession.Menu) {
        dvdLayer.buttons = m.buttons.map { DvdHighlights.Btn(it.n, it.x0, it.y0, it.x1, it.y1) }
        dvdLayer.selected = m.selected; dvdLayer.frameW = m.width; dvdLayer.frameH = m.height; dvdLayer.aspect = m.aspect
        dvdLayer.visibility = if (m.inMenu && m.buttons.isNotEmpty()) View.VISIBLE else View.GONE
        dvdLayer.invalidate()
        if (m.inMenu) { timeView.text = "DVD menu"; seekBar.set(pos = 0.0, duration = 0.0); bumpControls() }
    }

    override fun onDvdTitle(t: app.lumen.core.DvdSession.Title) {
        if (t.title <= 0) return
        duration = t.duration
        seekBar.set(duration = t.duration)
        seekBar.chapters = t.chapterStarts.drop(1)
        badgeView.text = "DVD-Video  ·  Title ${t.title}/${t.titles}  ·  Chapter ${t.chapter}"
        updateTime()
    }

    // ============================================================== menus ==
    private fun tracksMenu(anchor: View) {
        val m = GooMenu(anchor)
        val ts = mpv.tracks()
        for ((kind, label, prop) in listOf(Triple("video", "Video", "vid"), Triple("audio", "Audio", "aid"), Triple("sub", "Subtitles", "sid"))) {
            val list = ts.filter { it.type == kind && !it.albumArt }
            if (list.isEmpty()) continue
            m.header(label)
            if (kind == "sub") m.item("Off", checked = list.none { it.selected }) { mpv.set("sid", "no"); toast("Subtitles off") }
            for (t in list) m.item(t.label, checked = t.selected) { mpv.set(prop, t.id.toString()); toast("$label: ${t.label}") }
        }
        dvd.session?.let { s ->
            val t = s.title
            if (t.title > 0 && t.chapterStarts.isNotEmpty()) {
                m.header("Chapters")
                t.chapterStarts.forEachIndexed { i, start -> m.item("Chapter ${i + 1}", checked = i + 1 == t.chapter, detail = fmtTime(start)) { s.playTitle(t.title, i + 1) } }
            }
            m.header("DVD titles")
            for ((n, dur, ch) in s.titles()) m.item("Title $n  ·  $ch ch", checked = n == t.title, detail = fmtTime(dur, true)) { s.playTitle(n) }
            m.item("DVD menu") { s.menuCall() }
        }
        if (playlist.size > 1) {
            m.header("Up next")
            playlist.forEachIndexed { n, (_, t) -> m.item(t, checked = n == plIndex, detail = "${n + 1}") { playAt(n) } }
        }
        if (alternatives.size > 1) {
            m.header(if (alternatives.first() is Embedded) "Embedded videos" else "Videos on this page")
            alternatives.forEachIndexed { i, a ->
                val label = when (a) { is Embedded -> a.label; is Source -> "${a.via} · ${a.url.substringAfterLast('/').take(40)}"; else -> "?" }
                m.item(label, checked = i == altIndex) { if (a is Embedded) playEmbedded(i) else playSource(i) }
            }
        }
        m.show()
    }

    private fun speedMenu(anchor: View) {
        val m = GooMenu(anchor).header("Speed")
        val now = mpv.double("speed") ?: 1.0
        for (s in listOf(0.25, 0.5, 0.75, 1.0, 1.25, 1.5, 1.75, 2.0, 3.0, 4.0))
            m.item("${"%.2g".format(s)}×", checked = abs(s - now) < 1e-3) { mpv.set("speed", s.toString()) }
        m.show()
    }

    private fun qualityMenu(anchor: View) {
        val m = GooMenu(anchor).header("Quality")
        m.item("Auto", checked = governor.auto, detail = "never drops frames") { governor.manual(null); toast("Quality: Auto") }
        governor.tiers.forEachIndexed { i, (n, _) ->
            m.item(n, checked = !governor.auto && governor.tier == i) { governor.manual(i); applyTier(i, "manual"); toast("Quality: $n") }
        }
        m.show()
    }

    private fun moreMenu(anchor: View) {
        val m = GooMenu(anchor)
        m.header("Source")
        m.item("Find embedded videos") { findEmbedded() }
        m.item("Save original", detail = "raw, ad-free") { saveOriginal() }
        m.item("Open URL or page…") { askUrl() }
        m.header("Playback")
        m.item("Ad blocking", checked = app.adblock.enabled) {
            app.adblock.enabled = !app.adblock.enabled; app.prefs.edit { putBoolean("adblock", app.adblock.enabled) }
            seekBar.skipRanges = if (app.adblock.enabled) skips.map { it.start to it.end } else emptyList()
            toast("Ad blocking ${if (app.adblock.enabled) "on" else "off"}") }
        m.item("Native HDR output", checked = app.prefs.getBoolean("hdr_passthrough", true)) {
            app.prefs.edit { putBoolean("hdr_passthrough", !app.prefs.getBoolean("hdr_passthrough", true)) } }
        m.item("Screenshot", detail = "full resolution") { screenshot() }
        m.header("Look")
        m.item("Goo colour…") { showGooPicker(this) }
        m.show()
    }

    private fun askUrl() = gooPrompt(this, "Open URL or web page", "https://…", "Play") { open(it.toUri()) }

    private fun findEmbedded() {
        val path = localPath ?: run { toast("Open a local file first"); return }
        toast("Scanning for embedded videos…")
        work {
            val found = runCatching { Carver.scan(path, File(cacheDir, "embedded")) }.getOrDefault(emptyList())
            ui.post { if (found.isEmpty()) toast("No embedded videos found") else { alternatives = found; toast("Found ${found.size}"); playEmbedded(0) } }
        }
    }

    // ---- save original bytes (SAF) ----------------------------------------------
    private val SAVE = 41
    private fun saveOriginal() {
        val (name, mime) = when (val a = alternatives.getOrNull(altIndex)) {
            is Embedded -> "${displayTitle.substringBeforeLast('.')}.${a.where.replace(Regex("[^\\w.]+"), "_")}.${extFor(a.container)}" to "video/*"
            is Source -> (a.url.substringAfterLast('/').substringBefore('?').takeIf { '.' in it && !it.endsWith(".m3u8") } ?: "${displayTitle.take(40)}.ts") to "video/*"
            else -> { toast("This is already the original file"); return }
        }
        startActivityForResult(Intent(Intent.ACTION_CREATE_DOCUMENT).addCategory(Intent.CATEGORY_OPENABLE).setType(mime).putExtra(Intent.EXTRA_TITLE, name), SAVE)
    }

    private fun extFor(c: String) = mapOf("matroska" to "mkv", "mpegts" to "ts", "mpegps" to "mpg", "asf" to "wmv", "ogg" to "ogv")[c] ?: c

    @Deprecated("SAF result") override fun onActivityResult(req: Int, res: Int, data: Intent?) {
        super.onActivityResult(req, res, data)
        val dest = data?.data ?: return
        if (req != SAVE || res != RESULT_OK) return
        val item = alternatives.getOrNull(altIndex)
        toast("Saving…")
        work {
            val r = runCatching {
                contentResolver.openOutputStream(dest)!!.use { out ->
                    when (item) {
                        is Embedded -> { item.copyTo(out); "byte-exact" }
                        is Source -> RawDownloader(app.adblock).download(item.url, out, item.headers, progress = { p ->
                            if (p.total > 0 && p.done % 10 == 0) ui.post { toast("Saving… ${p.done}/${p.total} segments", 800) } })
                        else -> error("nothing to save")
                    }
                }
            }
            ui.post { toast(r.fold({ "Saved ($it)" }, { "Save failed: ${it.message}" }), 2200) }
        }
    }

    private fun screenshot() {
        val f = File(cacheDir, "lumen_${System.currentTimeMillis()}.png")
        mpv.cmd("screenshot-to-file", f.path, "video")
        ui.postDelayed({
            if (!f.exists()) { toast("Screenshot failed"); return@postDelayed }
            val values = android.content.ContentValues().apply {
                put(android.provider.MediaStore.Images.Media.DISPLAY_NAME, f.name); put(android.provider.MediaStore.Images.Media.MIME_TYPE, "image/png")
                if (Build.VERSION.SDK_INT >= 29) put(android.provider.MediaStore.Images.Media.RELATIVE_PATH, "Pictures/Lumen")
            }
            runCatching {
                val u = contentResolver.insert(android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values)!!
                contentResolver.openOutputStream(u)!!.use { o -> f.inputStream().use { it.copyTo(o) } }
                f.delete(); toast("Saved full-resolution frame to Pictures/Lumen")
            }.onFailure { toast("Screenshot failed: ${it.message}") }
        }, 600)
    }

    // ========================================================== inspector ==
    private fun toggleInspector() {
        if (inspector.isVisible) { setSampling(false); inspector.animate().translationX(inspector.width.toFloat()).setDuration(200).withEndAction { inspector.visibility = View.GONE }.start(); return }
        setSampling(true)
        buildInspector()
        inspector.visibility = View.VISIBLE; inspector.translationX = dp(380f); inspector.animate().translationX(0f).setDuration(220).start()
    }

    private fun section(t: String) = text(11f, Theme.MUTED, bold = true).apply { text = t.uppercase(Locale.ROOT); letterSpacing = 0.08f; setPadding(0, dp(14f).toInt(), 0, dp(6f).toInt()) }
    private fun card(title: String, body: String, active: Boolean = false, onClick: (() -> Unit)? = null) = GooPanel(this, dp(16f), if (active) GooPanel.Kind.Clear else GooPanel.Kind.Sheet).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(dp(15f).toInt(), dp(12f).toInt(), dp(15f).toInt(), dp(12f).toInt())
        addView(text(13f, bold = true).apply { text = title })
        if (body.isNotEmpty()) addView(text(11.5f, Theme.MUTED).apply { text = body; setPadding(0, dp(4f).toInt(), 0, 0); setLineSpacing(0f, 1.15f) })
        layoutParams = LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(8f).toInt() }
        onClick?.let { c -> isClickable = true; isFocusable = true; setOnClickListener { c() } }
    }

    private fun buildInspector() {
        val b = inspectorBody; b.removeAllViews()
        b.addView(text(18f, bold = true).apply { text = "Media DNA" })
        b.addView(text(12f).apply { text = badgeView.text })
        val sel = selection
        b.addView(section("Container"))
        val fmt = mpv.str("file-format") ?: "?"
        val size = mpv.str("file-size")?.toLongOrNull()
        b.addView(card(mpv.str("media-title") ?: displayTitle, listOfNotNull(
            "Format  $fmt", "Duration  ${fmtTime(duration, true)}", size?.let { "Size  ${"%.1f".format(it / 1e6)} MB" },
            mpv.str("hwdec-current")?.let { "Decoder  ${mpv.str("video-codec") ?: ""} · hw: $it" },
            mpv.str("video-params/pixelformat")?.let { pf -> "Pixels  $pf · ${mpv.str("video-params/colormatrix")} · ${mpv.str("video-params/primaries")}/${mpv.str("video-params/gamma")}" },
            mpv.str("video-params/sig-peak")?.toDoubleOrNull()?.takeIf { it > 1 }?.let { "HDR peak  ${(it * 203).roundToInt()} nits" },
        ).joinToString("\n")))
        dvd.session?.let { s ->
            b.addView(section("DVD titles"))
            for ((t, dur, ch) in s.titles())
                b.addView(card("Title $t", "${fmtTime(dur, true)} · $ch chapters", s.title.title == t) { s.playTitle(t) })
        }
        if (alternatives.size > 1 || alternatives.firstOrNull() is Embedded) {
            b.addView(section(if (alternatives.first() is Embedded) "Embedded videos · ${alternatives.size}" else "Videos on this page · ${alternatives.size}"))
            alternatives.forEachIndexed { i, a ->
                val (t, d) = when (a) { is Embedded -> a.where to "${a.container.uppercase()} · ${"%.1f".format(a.length / 1e6)} MB"; is Source -> a.via to a.url.take(80); else -> "?" to "" }
                b.addView(card(t, d, i == altIndex) { if (a is Embedded) playEmbedded(i) else playSource(i) })
            }
        }
        if (sel != null) for ((label, list, prop) in listOf(Triple("Video", sel.video, "vid"), Triple("Audio", sel.audio, "aid"), Triple("Subtitles", sel.subs, "sid"))) {
            if (list.isEmpty()) continue
            b.addView(section("$label · ${list.size} ranked"))
            list.forEachIndexed { i, r ->
                val playing = tracks.firstOrNull { it.type == r.track.type && it.selected }?.id == r.track.id
                b.addView(card((if (playing) "▶ " else "") + r.track.label + if (i == 0 && r.score > 0) "  ★ best" else "",
                    "score ${"%.1f".format(r.score)} — ${r.reasons.joinToString("; ")}", playing) { mpv.set(prop, r.track.id.toString()); ui.postDelayed({ refreshTracks() }, 300) })
            }
        }
        if (skips.isNotEmpty()) {
            b.addView(section("Ad skipping · ${skips.size}"))
            b.addView(card("Skipped automatically", skips.joinToString("\n") { "${fmtTime(it.start)}–${fmtTime(it.end)}  ${it.label}" }))
        }
        b.addView(section("Live"))
        b.addView(text(11f, Theme.MUTED).apply { text = "Display pacing · last 240 frames (line = refresh interval)" })
        (graph.parent as? ViewGroup)?.removeView(graph); (liveText.parent as? ViewGroup)?.removeView(liveText)
        b.addView(graph, LinearLayout.LayoutParams(-1, dp(72f).toInt()).apply { topMargin = dp(6f).toInt(); bottomMargin = dp(6f).toInt() })
        b.addView(liveText)
        updateLive()
    }

    private fun updateLive() {
        val (avg, p99, jit) = graph.stats()
        liveText.text = listOf(
            "frame    avg ${"%.2f".format(avg)} ms · p99 ${"%.2f".format(p99)} · jitter ${"%.2f".format(jit)}",
            "quality  ${governor.name} (${if (governor.auto) "auto" else "locked"}) · ${governor.reason}",
            "display  ${"%.2f".format(refreshHz)} Hz · sync ${mpv.str("video-sync")} · video ${"%.3f".format(mpv.double("container-fps") ?: 0.0)} fps",
            "dropped  ${mpv.int("frame-drop-count") ?: 0} vo · ${mpv.int("decoder-frame-drop-count") ?: 0} decoder · delayed ${mpv.int("vo-delayed-frame-count") ?: 0}",
            "hw       ${mpv.str("hwdec-current") ?: "no"}${if (mpv.zeroCopy) " · zero-copy" else ""}",
            "bitrate  V ${(mpv.double("video-bitrate") ?: 0.0).div(1e6).let { "%.2f".format(it) }} Mb/s · A ${((mpv.double("audio-bitrate") ?: 0.0) / 1e3).roundToInt()} kb/s",
            "cache    ${"%.1f".format(mpv.double("demuxer-cache-duration") ?: 0.0)} s ahead",
            "ads      ${app.adblock.blocked.get()} requests blocked · ${proxy?.removed ?: 0} HLS segments removed",
        ).joinToString("\n")
        graph.invalidate()
    }

    // ================================================================ PiP ==
    private fun pipParams(): PictureInPictureParams {
        val a = (mpv.double("video-params/aspect") ?: 16.0 / 9).coerceIn(1 / 2.39, 2.39)
        val hint = android.graphics.Rect().also { surface.getGlobalVisibleRect(it) }
        val b = PictureInPictureParams.Builder().setAspectRatio(Rational((a * 1000).roundToInt(), 1000)).setSourceRectHint(hint)
        if (Build.VERSION.SDK_INT >= 31) b.setAutoEnterEnabled(!isPaused).setSeamlessResizeEnabled(true)
        return b.build()
    }
    private fun updatePip() { if (packageManager.hasSystemFeature("android.software.picture_in_picture")) runCatching { setPictureInPictureParams(pipParams()) } }
    private fun enterPip() = runCatching { enterPictureInPictureMode(pipParams()) }
    override fun onUserLeaveHint() { super.onUserLeaveHint(); if (!isPaused && Build.VERSION.SDK_INT < 31) enterPip() }
    override fun onPictureInPictureModeChanged(pip: Boolean, cfg: Configuration) {
        super.onPictureInPictureModeChanged(pip, cfg)
        if (pip) { setControls(false); setSampling(false); inspector.visibility = View.GONE; pill.visibility = View.GONE } else pill.visibility = View.VISIBLE
    }

    // ======================================================= audio focus ==
    private fun requestAudioFocus() {
        if (audioFocus != null) return
        audioFocus = AudioFocusRequest.Builder(AudioManager.AUDIOFOCUS_GAIN)
            .setAudioAttributes(AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_MEDIA).setContentType(AudioAttributes.CONTENT_TYPE_MOVIE).build())
            .setOnAudioFocusChangeListener { c -> if (c == AudioManager.AUDIOFOCUS_LOSS || c == AudioManager.AUDIOFOCUS_LOSS_TRANSIENT) mpv.paused = true }
            .build().also { audio.requestAudioFocus(it) }
    }

    private val noisy = object : BroadcastReceiver() {
        override fun onReceive(c: Context?, i: Intent?) { mpv.paused = true }        // headphones unplugged
    }

    // ========================================================== lifecycle ==
    private fun saveResume() {
        val u = current ?: return
        if (duration > 0) app.saveResume(u.toString() + if (alternatives.isNotEmpty()) "#$altIndex" else "", pos, duration)
    }

    override fun onPause() { super.onPause(); saveResume() }          // multi-window: keep playing while visible

    override fun onStop() { super.onStop(); if (!isInPictureInPictureMode) mpv.paused = true }

    override fun onDestroy() {
        saveResume()
        ui.removeCallbacksAndMessages(null)
        setSampling(false)
        runCatching { unregisterReceiver(noisy) }
        (getSystemService(DISPLAY_SERVICE) as DisplayManager).unregisterDisplayListener(displayListener)
        audioFocus?.let { audio.abandonAudioFocusRequest(it) }
        proxy?.close()
        dvd.close()
        mpv.destroy()
        pfd?.close()
        bg.shutdownNow()
        super.onDestroy()
    }

    override fun onConfigurationChanged(c: Configuration) { super.onConfigurationChanged(c); immersive() }
}
