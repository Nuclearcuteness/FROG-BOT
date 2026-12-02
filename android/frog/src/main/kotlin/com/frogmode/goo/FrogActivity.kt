package com.frogmode.goo

import android.app.Activity
import android.app.DownloadManager
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.view.Gravity
import android.view.KeyEvent
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.LinearLayout
import androidx.core.net.toUri
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import app.lumen.PlayerActivity
import app.lumen.PlayerExtras
import app.lumen.ui.GooDrawable
import app.lumen.ui.Jelly
import app.lumen.ui.Theme
import app.lumen.ui.gooButtons
import app.lumen.ui.gooDialog
import app.lumen.ui.gooTitle
import app.lumen.ui.withAlpha
import app.lumen.ui.Pill
import app.lumen.ui.pondBackground
import app.lumen.ui.retintTree
import com.frogmode.goo.data.Action
import com.frogmode.goo.data.Item
import com.frogmode.goo.ui.DetailPage
import com.frogmode.goo.ui.Dock
import com.frogmode.goo.ui.DownloadsPage
import com.frogmode.goo.ui.Fonts
import com.frogmode.goo.ui.FrogTheme
import com.frogmode.goo.ui.HomePage
import com.frogmode.goo.ui.LibraryPage
import com.frogmode.goo.ui.Page
import com.frogmode.goo.ui.SearchPage
import com.frogmode.goo.ui.SettingsPage
import com.frogmode.goo.ui.px
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * FrogMode Goo: one activity, a stack of pages per dock tab, the goo dock floating over
 * them, and the Lumen player for everything that plays.
 */
class FrogActivity : Activity() {
    val app get() = FrogApp.of(this)
    val scope: CoroutineScope = MainScope()
    lateinit var root: FrameLayout; private set
    private lateinit var content: FrameLayout
    lateinit var dock: Dock; private set
    private lateinit var toast: Pill
    var topInset = 0; private set
    var bottomInset = 0; private set
    private val stacks = Array(5) { ArrayList<Page>() }
    private var tab = 0
    val mode get() = FrogTheme.mode

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Fonts.init(this)
        if (app.store.mode == Mode.VAULT && app.store.vaultPin != null) app.store.mode = Mode.ANIME     // the vault never opens itself past its PIN
        FrogTheme.apply(app.store.mode, app.store.hueFor(app.store.mode), app.store.black)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        root = FrameLayout(this).apply { background = pondBackground() }
        content = FrameLayout(this)
        root.addView(content, FrameLayout.LayoutParams(-1, -1))
        dock = Dock(this) { i -> switchTab(i) }
        root.addView(dock, FrameLayout.LayoutParams(-1, -2, Gravity.BOTTOM).apply { setMargins(px(12f), 0, px(12f), px(12f)) })
        toast = Pill(this)
        root.addView(toast, FrameLayout.LayoutParams(-2, -2, Gravity.TOP or Gravity.CENTER_HORIZONTAL))
        ViewCompat.setOnApplyWindowInsetsListener(root) { _, ins ->
            val b = ins.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout())
            topInset = b.top; bottomInset = b.bottom
            (dock.layoutParams as FrameLayout.LayoutParams).bottomMargin = px(12f) + b.bottom
            (toast.layoutParams as FrameLayout.LayoutParams).topMargin = b.top + px(12f)
            root.requestLayout(); stacks.forEach { s -> s.forEach { it.onInsets() } }
            ins
        }
        setContentView(root)
        if (android.os.Build.VERSION.SDK_INT >= 33) onBackInvokedDispatcher.registerOnBackInvokedCallback(android.window.OnBackInvokedDispatcher.PRIORITY_DEFAULT) { goBack() }
        show(0, HomePage(this, mode))
    }

    override fun onDestroy() { scope.cancel(); stacks.forEach { s -> s.forEach { it.onDestroy() } }; super.onDestroy() }

    /** Space pages leave under the floating dock. */
    val dockSpace get() = px(96f) + bottomInset

    // ---- navigation -----------------------------------------------------------------
    private fun rootFor(i: Int): Page = when (i) { 0 -> HomePage(this, mode); 1 -> SearchPage(this); 2 -> DownloadsPage(this); 3 -> LibraryPage(this); else -> SettingsPage(this) }

    private fun show(i: Int, first: Page? = null) {
        tab = i
        if (stacks[i].isEmpty()) stacks[i] += first ?: rootFor(i)
        content.removeAllViews()
        val p = stacks[i].last()
        (p.view.parent as? ViewGroup)?.removeView(p.view)
        content.addView(p.view, FrameLayout.LayoutParams(-1, -1))
        p.onShow()
    }

    private fun switchTab(i: Int) {
        if (i == tab) { while (stacks[i].size > 1) stacks[i].removeAt(stacks[i].lastIndex).onDestroy(); show(i); return }
        show(i)
    }

    /** Push a page on the current tab, swelling in like a drop of goo. */
    fun push(p: Page) {
        stacks[tab] += p
        content.removeAllViews(); content.addView(p.view, FrameLayout.LayoutParams(-1, -1))
        p.view.alpha = 0f; p.view.translationY = px(28f).toFloat()
        p.view.animate().alpha(1f).translationY(0f).setDuration(220).start()
        val j = Jelly(p.view, stiffness = 300f, damping = 13f) { jj -> p.view.scaleX = 1f + jj.x * .5f; p.view.scaleY = 1f + jj.x * .5f }
        j.snap(-.06f); j.release()
        p.onShow()
    }

    /** Back: close the top page, then return to Home, then leave. */
    fun goBack() {
        val s = stacks[tab]
        when {
            s.size > 1 -> { s.removeAt(s.lastIndex).onDestroy(); show(tab) }
            tab != 0 -> dock.select(0, user = true)
            else -> finish()
        }
    }

    // Android 13+: predictive back gesture; older versions: the classic back key
    @android.annotation.SuppressLint("GestureBackNavigation")
    @Deprecated("Activity back") override fun onBackPressed() = goBack()

    override fun onKeyDown(keyCode: Int, event: KeyEvent): Boolean {
        if (keyCode == KeyEvent.KEYCODE_ESCAPE) { goBack(); return true }
        return super.onKeyDown(keyCode, event)
    }

    /** Switch world: the goo, the pond and every surface re-tint live; home reloads for the new mode. */
    fun setMode(m: Mode) {
        if (m == mode) return
        if (m == Mode.VAULT && app.store.vaultPin != null && !app.vaultUnlocked) { askVaultPin { setMode(m) }; return }
        app.store.mode = m
        FrogTheme.apply(m, app.store.hueFor(m), app.store.black)
        root.background = pondBackground()
        stacks[0].forEach { it.onDestroy() }; stacks[0].clear()
        stacks.forEachIndexed { i, s -> if (i != 0) s.forEach { it.onModeChanged() } }
        root.retintTree()
        if (tab == 0) show(0) else stacks[0] += HomePage(this, m)
    }

    /** Re-apply the current palette after a colour change in settings. */
    fun retint() { FrogTheme.apply(mode, app.store.hueFor(mode), app.store.black); root.background = pondBackground(); root.retintTree() }

    /** Black style on/off: everything re-tints live; home is rebuilt so the frog turns black. */
    fun setBlack(on: Boolean) {
        app.store.black = on
        retint()
        stacks[0].forEach { it.onDestroy() }; stacks[0].clear()
        if (tab == 0) show(0) else stacks[0] += HomePage(this, mode)
    }

    fun toast(t: String) = toast.show(t, 1800)

    /** PIN gate for the vault (once per app start). */
    fun askVaultPin(then: () -> Unit) {
        val f = android.widget.EditText(this).apply {
            hint = "PIN"; inputType = android.text.InputType.TYPE_CLASS_NUMBER or android.text.InputType.TYPE_NUMBER_VARIATION_PASSWORD; textSize = 20f
            setTextColor(Theme.TEXT); setHintTextColor(withAlpha(Theme.MUTED, .8f)); gravity = Gravity.CENTER
            background = GooDrawable(px(16f).toFloat(), { withAlpha(Theme.GLINT, .08f) }, { Theme.GOO }, px(1.5f).toFloat())
            setPadding(px(14f), px(12f), px(14f), px(12f))
        }
        gooDialog(this) { sheet, close ->
            sheet.addView(gooTitle(this, "Vault", "Enter your PIN"))
            sheet.addView(f, LinearLayout.LayoutParams(-1, -2).apply { topMargin = px(12f) })
            sheet.addView(gooButtons(this, "Cancel" to close, "Open" to {
                if (f.text.toString() == app.store.vaultPin) { app.vaultUnlocked = true; close(); then() } else { f.text.clear(); toast("Wrong PIN") }
            }))
        }.show()
    }

    // ---- actions -------------------------------------------------------------------------
    fun open(item: Item) = push(DetailPage(this, item))

    fun run(a: Action?, item: Item? = null) {
        when (a) {
            null -> {}
            is Action.Open -> open(a.item)
            is Action.Link -> runCatching { startActivity(Intent(Intent.ACTION_VIEW, a.url.toUri()).addCategory(Intent.CATEGORY_BROWSABLE)) }
                .onFailure { toast("No app can open ${a.label}") }
            is Action.Play -> {
                item?.let { app.store.played(it, a.titles.getOrNull(a.index) ?: it.title) }
                val i = Intent(this, PlayerActivity::class.java).setAction(Intent.ACTION_VIEW)
                if (a.urls.size > 1) i.putStringArrayListExtra(PlayerExtras.PLAYLIST, ArrayList(a.urls)).putStringArrayListExtra(PlayerExtras.PLAYLIST_TITLES, ArrayList(a.titles)).putExtra(PlayerExtras.INDEX, a.index)
                else i.setData(a.urls.first().toUri()).putExtra(PlayerExtras.DIRECT, true).putExtra(PlayerExtras.TITLE, a.titles.firstOrNull() ?: item?.title)
                if (a.headers.isNotEmpty()) i.putExtra(PlayerExtras.HEADERS, Bundle().apply { a.headers.forEach { (k, v) -> putString(k, v) } })
                a.artwork?.let { i.putExtra(PlayerExtras.ARTWORK, it) }
                (a.subtitle ?: item?.title)?.let { i.putExtra(PlayerExtras.SUBTITLE, it) }
                if (item?.mode == Mode.VAULT) i.putExtra(PlayerExtras.PRIVATE, true)
                startActivity(i)
            }
        }
    }

    /** Save a track / chapter for offline (app storage: no permission needed). */
    fun download(url: String, name: String) {
        val safe = name.replace(Regex("[\\\\/:*?\"<>|]"), "_").take(120)
        val r = DownloadManager.Request(url.toUri()).setTitle(safe).setDescription("FrogMode")
            .setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
            .setDestinationInExternalFilesDir(this, Environment.DIRECTORY_MUSIC, "FrogMode/$safe")
        runCatching { (getSystemService(DOWNLOAD_SERVICE) as DownloadManager).enqueue(r) }
            .onSuccess { toast("Downloading · $safe") }.onFailure { toast("Can't download: ${it.message}") }
    }

    /** Off-main-thread work whose result lands back on the UI thread. */
    fun <T> io(block: () -> T, done: (Result<T>) -> Unit) = scope.launch {
        val r = withContext(Dispatchers.IO) { runCatching(block) }
        if (!isDestroyed) done(r)
    }
}
