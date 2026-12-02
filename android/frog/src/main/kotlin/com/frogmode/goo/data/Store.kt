package com.frogmode.goo.data

import android.content.SharedPreferences
import androidx.core.content.edit
import com.frogmode.goo.Mode
import org.json.JSONArray
import org.json.JSONObject

/** Saved titles, play history, music playlists and settings – all on the device. */
class Store(private val p: SharedPreferences) {
    // ---- library ----------------------------------------------------------------
    fun saved(mode: Mode? = null): List<Item> = items("saved").filter { mode == null || it.mode == mode }
    fun isSaved(i: Item) = saved().any { it.key == i.key }
    fun toggleSave(i: Item): Boolean {
        val l = saved().toMutableList(); val had = l.removeAll { it.key == i.key }
        if (!had) l.add(0, i.copy(description = i.description?.take(600)))
        put("saved", l); return !had
    }

    // ---- continue watching / listening -------------------------------------------
    fun history(mode: Mode? = null): List<Item> = items("history").filter { mode == null || it.mode == mode }
    fun played(i: Item, what: String) {
        val l = history().filterNot { it.key == i.key }.toMutableList()
        l.add(0, i.copy(description = null, meta = what)); put("history", l.take(60))
    }

    // ---- music playlists ----------------------------------------------------------
    data class Playlist(val name: String, val tracks: List<Pair<String, String>>)   // url, title
    fun playlists(): List<Playlist> = runCatching {
        JSONArray(p.getString("playlists", "[]")).objects().map { o -> Playlist(o.getString("name"), o.getJSONArray("t").objects().map { it.getString("u") to it.getString("n") }) }
    }.getOrDefault(emptyList())
    fun savePlaylists(l: List<Playlist>) = p.edit { putString("playlists", JSONArray(l.map { pl -> JSONObject().put("name", pl.name).put("t", JSONArray(pl.tracks.map { JSONObject().put("u", it.first).put("n", it.second) })) }).toString()) }
    fun addToPlaylist(name: String, url: String, title: String) {
        val l = playlists().toMutableList(); val i = l.indexOfFirst { it.name == name }
        if (i < 0) l += Playlist(name, listOf(url to title)) else l[i] = l[i].copy(tracks = l[i].tracks + (url to title))
        savePlaylists(l)
    }

    // ---- the vault: sources you add yourself -------------------------------------------
    data class VaultSource(val name: String, val url: String)
    fun vaultSources(): List<VaultSource> = runCatching { JSONArray(p.getString("vault", "[]")).objects().map { VaultSource(it.getString("n"), it.getString("u")) } }.getOrDefault(emptyList())
    fun setVaultSources(l: List<VaultSource>) = p.edit { putString("vault", JSONArray(l.map { JSONObject().put("n", it.name).put("u", it.url) }).toString()) }
    var vaultPin: String?
        get() = p.getString("vault_pin", null)
        set(v) = p.edit { if (v.isNullOrBlank()) remove("vault_pin") else putString("vault_pin", v) }

    // ---- settings -----------------------------------------------------------------
    var mode: Mode
        get() = runCatching { Mode.valueOf(p.getString("mode", Mode.ANIME.name)!!) }.getOrDefault(Mode.ANIME)
        set(v) = p.edit { putString("mode", v.name) }
    var iptvPlaylists: List<String>
        get() = p.getString("iptv", "").orEmpty().lines().filter { it.isNotBlank() }
        set(v) = p.edit { putString("iptv", v.joinToString("\n")) }
    var country: String
        get() = p.getString("country", null) ?: java.util.Locale.getDefault().country.ifBlank { "US" }
        set(v) = p.edit { putString("country", v) }
    var black: Boolean
        get() = p.getBoolean("black", false)
        set(v) = p.edit { putBoolean("black", v) }
    var reduceMotion: Boolean
        get() = p.getBoolean("reduce_motion", false)
        set(v) = p.edit { putBoolean("reduce_motion", v) }
    fun hueFor(m: Mode): Float? = p.getFloat("hue_${m.name}", -1f).takeIf { it >= 0f }
    fun setHue(m: Mode, h: Float?) = p.edit { if (h == null) remove("hue_${m.name}") else putFloat("hue_${m.name}", h) }

    private fun items(k: String) = runCatching { JSONArray(p.getString(k, "[]")).objects().map(Item::fromJson) }.getOrDefault(emptyList())
    private fun put(k: String, l: List<Item>) = p.edit { putString(k, JSONArray(l.map { it.toJson() }).toString()) }
}
