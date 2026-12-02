package com.frogmode.goo

import android.content.Context
import coil.ImageLoader
import coil.ImageLoaderFactory
import coil.disk.DiskCache
import coil.memory.MemoryCache
import com.frogmode.goo.data.AniList
import com.frogmode.goo.data.Audiobooks
import com.frogmode.goo.data.Live
import com.frogmode.goo.data.Movies
import com.frogmode.goo.data.Music
import com.frogmode.goo.data.Net
import com.frogmode.goo.data.Source
import com.frogmode.goo.data.Store
import com.frogmode.goo.data.Tv

/** FrogMode is a Lumen app: the player, its settings and the goo palette come from LumenApp. */
class FrogApp : app.lumen.LumenApp(), ImageLoaderFactory {
    lateinit var store: Store; private set
    private val sources = HashMap<Mode, Source>()

    override fun onCreate() {
        super.onCreate()
        Net.cacheDir = cacheDir
        store = Store(getSharedPreferences("frog", MODE_PRIVATE))
    }

    @Synchronized fun source(m: Mode): Source = sources.getOrPut(m) {
        testSources?.invoke(m) ?: when (m) {
            Mode.ANIME, Mode.MANGA -> AniList(this, m)
            Mode.MOVIES -> Movies(this)
            Mode.TV -> Tv(this)
            Mode.LIVE -> Live({ store.iptvPlaylists }, { store.country })
            Mode.MUSIC -> Music(this)
            Mode.AUDIOBOOKS -> Audiobooks()
        }
    }

    /** Posters: memory + 256 MB disk cache, hardware bitmaps, crossfade off (goo does the motion). */
    override fun newImageLoader(): ImageLoader = ImageLoader.Builder(this)
        .memoryCache { MemoryCache.Builder(this).maxSizePercent(.2).build() }
        .diskCache { DiskCache.Builder().directory(cacheDir.resolve("img")).maxSizeBytes(256L shl 20).build() }
        .respectCacheHeaders(false)
        .build()

    companion object {
        fun of(c: Context) = c.applicationContext as FrogApp
        /** Tests swap in offline catalogues. */
        @Volatile var testSources: ((Mode) -> Source)? = null
    }
}
