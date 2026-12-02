package com.frogmode.goo.data

import android.util.JsonReader
import android.util.JsonToken
import com.frogmode.goo.Mode
import java.io.File
import java.util.Locale

/**
 * Live TV from iptv-org's public, free-to-air channel index (no adult channels, no
 * closed channels), plus any M3U playlists you add yourself.  Streams play directly in
 * Lumen with the user-agent / referrer each one needs.
 */
class Live(private val playlists: () -> List<String>, private val country: () -> String) : Source, HasMode {
    override val mode = Mode.LIVE

    data class Stream(val url: String, val quality: String?, val ua: String?, val referrer: String?)
    data class Channel(val id: String, val name: String, val country: String, val categories: List<String>, val website: String?,
                       var logo: String? = null, val streams: MutableList<Stream> = mutableListOf())

    private var index: List<Channel>? = null
    private companion object {
        const val API = "https://iptv-org.github.io/api/"
        const val CATS = API + "categories.json"; const val CHANNELS = API + "channels.json"; const val STREAMS = API + "streams.json"; const val LOGOS = API + "logos.json"
        const val DAY = 24 * Net.HOUR
    }
    private var cats: Map<String, String> = emptyMap()
    override val chips: List<String> get() = listOf("All") + (cats.values.sorted().ifEmpty { listOf("General", "News", "Sports", "Music", "Movies", "Kids", "Entertainment", "Documentary") })

    @Synchronized private fun load(): List<Channel> {
        index?.let { return it }
        // fetch the four index files together; channels and logos change rarely, so keep them a week
        Par.all(listOf({ Net.file(CATS, 7 * DAY) }, { Net.file(CHANNELS, 7 * DAY) }, { Net.file(STREAMS, DAY) }, { Net.file(LOGOS, 7 * DAY) }), timeoutMs = 60_000)
        cats = readArray(Net.file(CATS, 7 * DAY)) { r -> var id = ""; var name = ""
            r.beginObject(); while (r.hasNext()) when (r.nextName()) { "id" -> id = r.nextString(); "name" -> name = r.nextString(); else -> r.skipValue() }; r.endObject(); id to name }.toMap()
        val chans = HashMap<String, Channel>()
        readArray(Net.file(CHANNELS, 7 * DAY)) { r ->
            var id = ""; var name = ""; var c = ""; var categories = emptyList<String>(); var nsfw = false; var closed = false; var site: String? = null; var logo: String? = null
            r.beginObject()
            while (r.hasNext()) when (r.nextName()) {
                "id" -> id = r.nextString(); "name" -> name = r.nextString(); "country" -> c = str(r) ?: ""
                "categories" -> categories = strings(r); "is_nsfw" -> nsfw = r.nextBoolean()
                "closed" -> closed = str(r) != null; "website" -> site = str(r); "logo" -> logo = str(r)
                else -> r.skipValue()
            }
            r.endObject()
            if (!nsfw && !closed && "xxx" !in categories) chans[id] = Channel(id, name, c, categories, site, logo)
        }
        readArray(Net.file(STREAMS, DAY)) { r ->
            var ch: String? = null; var url = ""; var q: String? = null; var ua: String? = null; var ref: String? = null
            r.beginObject()
            while (r.hasNext()) when (r.nextName()) { "channel" -> ch = str(r); "url" -> url = r.nextString(); "quality" -> q = str(r); "user_agent" -> ua = str(r); "referrer" -> ref = str(r); else -> r.skipValue() }
            r.endObject()
            ch?.let { chans[it]?.streams?.add(Stream(url, q, ua, ref)) }
        }
        runCatching {
            readArray(Net.file(LOGOS, 7 * DAY)) { r ->
                var ch: String? = null; var url: String? = null; var feed: String? = null
                r.beginObject(); while (r.hasNext()) when (r.nextName()) { "channel" -> ch = str(r); "url" -> url = str(r); "feed" -> feed = str(r); else -> r.skipValue() }; r.endObject()
                val c = ch?.let { chans[it] }; if (c != null && url != null && (c.logo == null || feed == null)) c.logo = url
            }
        }
        val list = chans.values.filter { it.streams.isNotEmpty() }.sortedWith(compareBy({ it.logo == null }, { it.name }))
        index = list
        return list
    }

    private fun <T> readArray(f: File, each: (JsonReader) -> T): List<T> = JsonReader(f.bufferedReader()).use { r ->
        val out = ArrayList<T>(); r.beginArray(); while (r.hasNext()) out += each(r); r.endArray(); out
    }
    private fun str(r: JsonReader): String? = if (r.peek() == JsonToken.NULL) { r.nextNull(); null } else r.nextString()
    private fun strings(r: JsonReader): List<String> { if (r.peek() == JsonToken.NULL) { r.nextNull(); return emptyList() }; val l = ArrayList<String>(2); r.beginArray(); while (r.hasNext()) l += r.nextString(); r.endArray(); return l }

    private fun item(c: Channel) = Item(mode, c.id, c.name, c.logo, null, null, null, c.categories.mapNotNull { cats[it] }.ifEmpty { listOf("General") },
        flag(c.country), null, extra = buildMap { put("country", c.country); c.website?.let { put("site", it) } })

    private fun flag(cc: String) = if (cc.length == 2) cc.uppercase(Locale.ROOT).map { Character.toChars(0x1F1E6 + (it - 'A')).concatToString() }.joinToString("") + " " + Locale("", cc).displayCountry else cc

    private fun custom(): List<Channel> = playlists().flatMap { url ->
        runCatching { parseM3u(Net.get(url, 6 * Net.HOUR), url) }.getOrDefault(emptyList())
    }

    /** #EXTM3U playlists: name, logo, group and per-stream user-agent / referrer. */
    fun parseM3u(text: String, src: String): List<Channel> {
        val out = ArrayList<Channel>(); var name: String? = null; var logo: String? = null; var group: String? = null; var ua: String? = null; var ref: String? = null
        for (raw in text.lineSequence()) {
            val l = raw.trim()
            when {
                l.startsWith("#EXTINF") -> { name = l.substringAfterLast(',').trim(); logo = attr(l, "tvg-logo"); group = attr(l, "group-title"); ua = attr(l, "http-user-agent"); ref = attr(l, "http-referrer") }
                l.startsWith("#EXTVLCOPT:http-user-agent=") -> ua = l.substringAfter('=')
                l.startsWith("#EXTVLCOPT:http-referrer=") -> ref = l.substringAfter('=')
                l.isNotEmpty() && !l.startsWith("#") -> {
                    out += Channel("m3u:" + (src + l).hashCode().toUInt().toString(16), name ?: l.substringAfterLast('/'), "", listOfNotNull(group?.lowercase()), null, logo, mutableListOf(Stream(l, null, ua, ref)))
                    name = null; logo = null; group = null; ua = null; ref = null
                }
            }
        }
        return out
    }
    private fun attr(l: String, k: String) = Regex("$k=\"([^\"]*)\"").find(l)?.groupValues?.get(1)?.takeIf { it.isNotBlank() }

    private var customCache: List<Channel> = emptyList()

    override fun home(chip: String?): Home {
        val all = load(); customCache = custom()
        val catId = chip?.takeIf { it != "All" }?.let { c -> cats.entries.firstOrNull { it.value == c }?.key }
        val pool = if (catId == null) all else all.filter { catId in it.categories }
        val cc = country()
        val local = pool.filter { it.country.equals(cc, true) }
        val withLogos = pool.filter { it.logo != null }
        val hero = (local.filter { it.logo != null }.shuffled().take(8) + withLogos.shuffled().take(12)).distinctBy { it.id }.take(14)
        val shelves = mutableListOf<Shelf>()
        if (customCache.isNotEmpty()) shelves += Shelf("My Playlists", customCache.take(60).map(::item))
        if (local.isNotEmpty()) shelves += Shelf("Live Channels · ${Locale("", cc).displayCountry}", local.take(60).map(::item))
        if (catId == null) for (k in listOf("news", "sports", "music", "movies", "kids", "documentary", "entertainment", "animation", "comedy", "weather"))
            pool.filter { k in it.categories && it.logo != null }.shuffled().take(30).takeIf { it.isNotEmpty() }?.let { shelves += Shelf(cats[k] ?: k, it.map(::item)) }
        else shelves += Shelf("All ${chip}", pool.take(120).map(::item))
        return Home(hero.map(::item), shelves)
    }

    override fun search(q: String): List<Item> = (customCache + load()).filter { it.name.contains(q, true) }.sortedBy { it.name.length }.take(80).map(::item)

    private fun find(id: String) = (customCache + load()).firstOrNull { it.id == id }

    override fun detail(item: Item): Detail {
        val c = find(item.id) ?: return Detail(item)
        val plays = c.streams.mapIndexed { i, s -> play(c, s) to (s.quality ?: "Stream ${i + 1}") }
        return Detail(item(c), plays.first().first, "Watch live", null,
            listOfNotNull(c.website?.let { Action.Link(it, "Channel website") }),
            listOfNotNull(c.country.takeIf { it.isNotBlank() }?.let { "Country" to flag(it) }, "Category" to item(c).genres.joinToString(", "), "Streams" to c.streams.size.toString()),
            listOf(Section("Streams", plays.map { (a, label) -> Row(label, (a as Action.Play).urls.first().substringAfter("://").substringBefore('/'), null, a) })))
    }

    private fun play(c: Channel, s: Stream) = Action.Play(listOf(s.url), listOf(c.name),
        headers = buildMap { s.ua?.let { put("User-Agent", it) }; s.referrer?.let { put("Referer", it) } }, artwork = c.logo, subtitle = "LIVE · ${flag(c.country)}".trim())

    override fun random(): Item? = load().filter { it.logo != null }.randomOrNull()?.let(::item)
}
