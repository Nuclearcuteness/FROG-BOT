package app.lumen

import android.Manifest
import android.app.Activity
import android.app.AlertDialog
import android.content.ContentUris
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.provider.MediaStore
import android.util.LruCache
import android.util.Size
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.GridView
import android.widget.HorizontalScrollView
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.net.toUri
import androidx.core.view.WindowCompat
import app.lumen.ui.IconButton
import app.lumen.ui.Theme
import app.lumen.ui.UI_BOLD
import app.lumen.ui.UI_FONT
import app.lumen.ui.dp
import app.lumen.ui.fmtTime
import java.util.concurrent.Executors

class MainActivity : Activity() {
    data class Video(val uri: Uri, val title: String, val duration: Long, val width: Int, val height: Int, val size: Long)

    private val ui = Handler(Looper.getMainLooper())
    private val io = Executors.newFixedThreadPool(3) { r -> Thread(r, "lumen-thumbs").apply { isDaemon = true; priority = Thread.MIN_PRIORITY } }
    private val thumbs = object : LruCache<Uri, Bitmap>((Runtime.getRuntime().maxMemory() / 16).toInt()) {
        override fun sizeOf(key: Uri, value: Bitmap) = value.byteCount
    }
    private var videos: List<Video> = emptyList()
    private lateinit var grid: GridView
    private lateinit var recentRow: LinearLayout
    private lateinit var empty: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, true)
        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setBackgroundColor(Theme.BG) }

        val header = LinearLayout(this).apply { gravity = Gravity.CENTER_VERTICAL; setPadding(dp(20f).toInt(), dp(18f).toInt(), dp(12f).toInt(), dp(8f).toInt()) }
        header.addView(Logo(this), LinearLayout.LayoutParams(dp(34f).toInt(), dp(34f).toInt()))
        header.addView(TextView(this).apply { text = "lumen"; textSize = 26f; typeface = android.graphics.Typeface.create("sans-serif-black", android.graphics.Typeface.NORMAL); setTextColor(Theme.TEXT); setPadding(dp(10f).toInt(), 0, 0, 0) },
            LinearLayout.LayoutParams(0, -2, 1f))
        for ((icon, desc, act) in listOf(Triple("open", "Open file", ::pickFile), Triple("link", "Open URL or page", ::askUrl), Triple("disc", "Open DVD folder", ::pickDvd))) {
            header.addView(IconButton(this, icon).apply { contentDescription = desc; setOnClickListener { act() } }, LinearLayout.LayoutParams(dp(46f).toInt(), dp(46f).toInt()))
        }
        root.addView(header)

        root.addView(label("Continue watching"))
        recentRow = LinearLayout(this).apply { setPadding(dp(14f).toInt(), 0, dp(14f).toInt(), 0) }
        root.addView(HorizontalScrollView(this).apply { isHorizontalScrollBarEnabled = false; addView(recentRow) })
        root.addView(label("On this device"))
        val body = FrameLayout(this)
        grid = GridView(this).apply {
            numColumns = GridView.AUTO_FIT; columnWidth = dp(172f).toInt(); stretchMode = GridView.STRETCH_COLUMN_WIDTH
            horizontalSpacing = dp(10f).toInt(); verticalSpacing = dp(12f).toInt(); setPadding(dp(14f).toInt(), 0, dp(14f).toInt(), dp(24f).toInt())
            clipToPadding = false; selector = GradientDrawable().apply { setColor(0x307C5CFF); cornerRadius = dp(12f) }
            adapter = Adapter()
            setOnItemClickListener { _, _, i, _ -> play(videos[i].uri) }
        }
        body.addView(grid)
        empty = TextView(this).apply { setTextColor(Theme.MUTED); textSize = 14f; gravity = Gravity.CENTER; setPadding(dp(32f).toInt(), 0, dp(32f).toInt(), 0)
            text = "No videos found yet.\nOpen a file, a URL, a web page or a DVD above — or allow access to your videos." }
        body.addView(empty, FrameLayout.LayoutParams(-1, -1))
        root.addView(body, LinearLayout.LayoutParams(-1, 0, 1f))
        setContentView(root)
        ensurePermission()
    }

    override fun onResume() { super.onResume(); buildRecents() }

    private fun label(t: String) = TextView(this).apply {
        text = t.uppercase(); textSize = 11f; letterSpacing = 0.1f; typeface = UI_BOLD; setTextColor(Theme.MUTED)
        setPadding(dp(20f).toInt(), dp(16f).toInt(), 0, dp(8f).toInt())
    }

    // ---------------------------------------------------------------- library --
    private val videoPermission = if (Build.VERSION.SDK_INT >= 33) Manifest.permission.READ_MEDIA_VIDEO else Manifest.permission.READ_EXTERNAL_STORAGE

    /** Android 14+ lets people share only selected videos; either grant shows a library. */
    private val permissions = if (Build.VERSION.SDK_INT >= 34) arrayOf(videoPermission, Manifest.permission.READ_MEDIA_VISUAL_USER_SELECTED) else arrayOf(videoPermission)
    private fun granted() = permissions.any { checkSelfPermission(it) == PackageManager.PERMISSION_GRANTED }

    private fun ensurePermission() { if (granted()) loadLibrary() else requestPermissions(permissions, 1) }

    override fun onRequestPermissionsResult(req: Int, perms: Array<out String>, res: IntArray) {
        super.onRequestPermissionsResult(req, perms, res)
        if (granted()) loadLibrary()
    }

    private fun loadLibrary() = io.execute {
        val out = ArrayList<Video>()
        val proj = arrayOf(MediaStore.Video.Media._ID, MediaStore.Video.Media.DISPLAY_NAME, MediaStore.Video.Media.DURATION,
            MediaStore.Video.Media.WIDTH, MediaStore.Video.Media.HEIGHT, MediaStore.Video.Media.SIZE)
        runCatching {
            contentResolver.query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, proj, null, null, "${MediaStore.Video.Media.DATE_ADDED} DESC")?.use { c ->
                while (c.moveToNext()) out += Video(ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, c.getLong(0)),
                    c.getString(1) ?: "video", c.getLong(2), c.getInt(3), c.getInt(4), c.getLong(5))
            }
        }
        ui.post { videos = out; (grid.adapter as BaseAdapter).notifyDataSetChanged(); empty.visibility = if (out.isEmpty()) View.VISIBLE else View.GONE }
    }

    private fun thumbFor(uri: Uri, into: ImageView) {
        into.tag = uri
        thumbs.get(uri)?.let { into.setImageBitmap(it); return }
        into.setImageDrawable(null)
        io.execute {
            val b = runCatching {
                if (Build.VERSION.SDK_INT >= 29) contentResolver.loadThumbnail(uri, Size(384, 216), null)
                else @Suppress("DEPRECATION") MediaStore.Video.Thumbnails.getThumbnail(contentResolver, ContentUris.parseId(uri), MediaStore.Video.Thumbnails.MINI_KIND, null)
            }.getOrNull() ?: return@execute
            thumbs.put(uri, b)
            ui.post { if (into.tag == uri) into.setImageBitmap(b) }
        }
    }

    private inner class Adapter : BaseAdapter() {
        override fun getCount() = videos.size
        override fun getItem(i: Int) = videos[i]
        override fun getItemId(i: Int) = i.toLong()
        override fun getView(i: Int, convert: View?, parent: ViewGroup): View {
            val v = videos[i]
            val tile = (convert as? Tile) ?: Tile()
            tile.bind(v.title, buildString {
                append(fmtTime(v.duration / 1000.0))
                val h = minOf(v.width, v.height).takeIf { it > 0 } ?: v.height
                when { h >= 2100 -> append(" · 4K"); h >= 1000 -> append(" · 1080p"); h >= 700 -> append(" · 720p"); h > 0 -> append(" · ${h}p") }
            }, LumenApp.of(this@MainActivity).progress(v.uri.toString()))
            thumbFor(v.uri, tile.img)
            return tile
        }
    }

    private inner class Tile : LinearLayout(this@MainActivity) {
        val img = ImageView(context).apply { scaleType = ImageView.ScaleType.CENTER_CROP; clipToOutline = true
            background = GradientDrawable().apply { setColor(0xFF15151C.toInt()); cornerRadius = dp(10f) } }
        private val title = TextView(context).apply { setTextColor(Theme.TEXT); textSize = 13f; maxLines = 2; typeface = UI_FONT; setPadding(0, dp(6f).toInt(), 0, 0) }
        private val meta = TextView(context).apply { setTextColor(Theme.MUTED); textSize = 11f }
        private val bar = Progress(context)
        init {
            orientation = VERTICAL
            val f = FrameLayout(context)
            f.addView(img, FrameLayout.LayoutParams(-1, dp(98f).toInt()))
            f.addView(bar, FrameLayout.LayoutParams(-1, dp(3f).toInt(), Gravity.BOTTOM))
            addView(f); addView(title); addView(meta)
        }
        fun bind(t: String, m: String, progress: Float) { title.text = t; meta.text = m; bar.value = progress; bar.invalidate() }
    }

    private class Progress(ctx: android.content.Context) : View(ctx) {
        var value = 0f
        private val p = Paint(Paint.ANTI_ALIAS_FLAG)
        override fun onSizeChanged(w: Int, h: Int, ow: Int, oh: Int) {
            p.shader = LinearGradient(0f, 0f, w.toFloat(), 0f, Theme.ACCENT, Theme.ACCENT2, Shader.TileMode.CLAMP)
        }
        override fun onDraw(c: Canvas) {
            if (value > 0.01f) c.drawRect(0f, 0f, width * value.coerceIn(0f, 1f), height.toFloat(), p)
        }
    }

    private class Logo(ctx: android.content.Context) : View(ctx) {
        private val disc = Paint(Paint.ANTI_ALIAS_FLAG)
        private val mark = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Theme.TEXT }
        private val oval = RectF()
        private val path = android.graphics.Path()
        override fun onSizeChanged(iw: Int, ih: Int, ow: Int, oh: Int) {
            val w = iw.toFloat(); val h = ih.toFloat()
            disc.shader = LinearGradient(0f, 0f, w, h, Theme.ACCENT, Theme.ACCENT2, Shader.TileMode.CLAMP)
            oval.set(0f, 0f, w, h)
            path.reset(); path.moveTo(w * .38f, h * .28f); path.lineTo(w * .76f, h * .5f); path.lineTo(w * .38f, h * .72f); path.close()
        }
        override fun onDraw(c: Canvas) { c.drawOval(oval, disc); c.drawPath(path, mark) }
    }

    private fun buildRecents() {
        recentRow.removeAllViews()
        val app = LumenApp.of(this)
        val list = app.recents().take(12)
        for ((uri, title) in list) {
            val chip = TextView(this).apply {
                text = title; maxLines = 1; maxWidth = dp(220f).toInt(); ellipsize = android.text.TextUtils.TruncateAt.MIDDLE
                setTextColor(Theme.TEXT); textSize = 13f; setPadding(dp(14f).toInt(), dp(10f).toInt(), dp(14f).toInt(), dp(10f).toInt())
                background = GradientDrawable().apply { setColor(0x14FFFFFF); cornerRadius = dp(20f); setStroke(1, 0x24FFFFFF) }
                isClickable = true; isFocusable = true; setOnClickListener { play(uri.toUri()) }
            }
            recentRow.addView(chip, LinearLayout.LayoutParams(-2, -2).apply { rightMargin = dp(8f).toInt() })
        }
        if (list.isEmpty()) recentRow.addView(TextView(this).apply { text = "Nothing yet"; setTextColor(Theme.MUTED); textSize = 13f; setPadding(dp(6f).toInt(), 0, 0, 0) })
    }

    // ------------------------------------------------------------------ open --
    private fun play(uri: Uri) = startActivity(Intent(this, PlayerActivity::class.java).setAction(Intent.ACTION_VIEW).setData(uri))

    private fun pickFile() = startActivityForResult(Intent(Intent.ACTION_OPEN_DOCUMENT).addCategory(Intent.CATEGORY_OPENABLE).setType("*/*"), PICK)
    /** DVDs on Android are disc images: pick the .iso (menus play straight from it, no copying). */
    private fun pickDvd() = startActivityForResult(Intent(Intent.ACTION_OPEN_DOCUMENT).addCategory(Intent.CATEGORY_OPENABLE)
        .setType("*/*").putExtra(Intent.EXTRA_MIME_TYPES, arrayOf("application/x-iso9660-image", "application/octet-stream")), DVD)

    @Deprecated("SAF") override fun onActivityResult(req: Int, res: Int, data: Intent?) {
        super.onActivityResult(req, res, data)
        val uri = data?.data ?: return
        if (res != RESULT_OK) return
        val flags = Intent.FLAG_GRANT_READ_URI_PERMISSION
        runCatching { contentResolver.takePersistableUriPermission(uri, flags) }
        play(uri)
    }

    private fun askUrl() {
        val e = EditText(this).apply { hint = "https://… (stream or any page with a video)"; setSingleLine() }
        AlertDialog.Builder(this).setTitle("Open URL or web page").setView(e)
            .setPositiveButton("Play") { _, _ -> e.text.toString().trim().takeIf { it.isNotEmpty() }?.let { play(it.toUri()) } }
            .setNegativeButton("Cancel", null).show()
    }

    override fun onDestroy() { io.shutdownNow(); super.onDestroy() }

    companion object { private const val PICK = 7; private const val DVD = 8 }
}
