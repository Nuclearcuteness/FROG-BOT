package com.frogmode.goo.data

import android.content.Context
import com.frogmode.goo.Mode
import org.json.JSONArray
import org.json.JSONObject

/** Internet Archive search + item files: the legal backbone for music recordings and LibriVox audiobooks. */
object Archive {
    data class Doc(val id: String, val title: String, val creator: String?, val year: Int?, val subjects: List<String>, val downloads: Long, val description: String?)

    fun search(q: String, sort: String = "downloads desc", rows: Int = 40, page: Int = 1, ttl: Long = 6 * Net.HOUR): List<Doc> {
        val url = "https://archive.org/advancedsearch.php?q=${Net.enc(q)}&fl[]=identifier&fl[]=title&fl[]=creator&fl[]=date&fl[]=subject&fl[]=downloads&fl[]=description" +
            "&sort[]=${Net.enc(sort)}&rows=$rows&page=$page&output=json"
        return JSONObject(Net.get(url, ttl)).getJSONObject("response").getJSONArray("docs").objects().map {
            Doc(it.getString("identifier"), it.optString("title").ifBlank { it.getString("identifier") }, any(it, "creator"),
                it.optString("date").take(4).toIntOrNull(), (it.optJSONArray("subject")?.strings() ?: listOfNotNull(it.optStringOrNull("subject"))),
                it.optLong("downloads"), any(it, "description")?.let(AniList::clean)?.take(1200))
        }
    }

    private fun any(o: JSONObject, k: String): String? = o.optJSONArray(k)?.strings()?.firstOrNull() ?: o.optStringOrNull(k)

    fun cover(id: String) = "https://archive.org/services/img/$id"

    data class Track(val url: String, val title: String, val length: String?, val track: Int?)

    /** The item's playable audio, in album order, preferring small streaming derivatives. */
    fun tracks(id: String): Pair<JSONObject, List<Track>> {
        val m = JSONObject(Net.get("https://archive.org/metadata/$id", 24 * Net.HOUR))
        val files = m.optJSONArray("files")?.objects().orEmpty()
        val pick = listOf("64Kbps MP3", "VBR MP3", "128Kbps MP3", "MP3", "Ogg Vorbis").firstNotNullOfOrNull { fmt -> files.filter { it.optString("format") == fmt }.takeIf { it.isNotEmpty() } }.orEmpty()
        val tracks = pick.map { f ->
            val name = f.getString("name")
            Track("https://archive.org/download/$id/" + name.split('/').joinToString("/") { Net.enc(it).replace("+", "%20") },
                f.optStringOrNull("title") ?: name.substringAfterLast('/').substringBeforeLast('.'), f.optStringOrNull("length")?.let(::len), f.optString("track").substringBefore('/').toIntOrNull())
        }.sortedWith(compareBy({ it.track ?: Int.MAX_VALUE }, { it.url }))
        return (m.optJSONObject("metadata") ?: JSONObject()) to tracks
    }

    private fun len(s: String): String = s.toDoubleOrNull()?.let { "%d:%02d".format((it / 60).toInt(), (it % 60).toInt()) } ?: s
}

/**
 * Audiobooks: LibriVox's public-domain recordings, hosted by the Internet Archive.
 * Every chapter streams in Lumen as one playlist and can be saved for offline.
 */
class Audiobooks : Source, HasMode {
    override val mode = Mode.AUDIOBOOKS
    override val chips = listOf("All", "Fiction", "Mystery", "Science Fiction", "Fantasy", "Adventure", "Romance", "Horror", "Poetry", "Children", "History", "Philosophy", "Biography", "Humor")

    private fun item(d: Archive.Doc) = Item(mode, d.id, d.title.replace(Regex(",? by .*$"), "").replace(Regex("\\s*\\(?LibriVox\\)?\\s*$", RegexOption.IGNORE_CASE), ""),
        Archive.cover(d.id), null, d.year, null, d.subjects.filter { it.lowercase() !in setOf("librivox", "audiobook", "audiobooks", "literature") }.take(3).map { it.replaceFirstChar(Char::uppercase) },
        d.creator ?: "", d.description, extra = mapOf("author" to (d.creator ?: ""), "source" to "LibriVox"))

    private fun q(chip: String?) = "collection:librivoxaudio" + (chip?.takeIf { it != "All" }?.let { " AND subject:(\"${it.lowercase()}\")" } ?: "")

    override fun home(chip: String?): Home {
        val subjects = if (chip == null || chip == "All") listOf("Mystery", "Science Fiction", "Poetry", "Children") else emptyList()
        val got = Par.all(listOf<() -> List<Item>>({ Archive.search(q(chip)).map(::item) }, { Archive.search(q(chip), sort = "publicdate desc", rows = 30).map(::item) }) +
            subjects.map { s -> { Archive.search(q(s), rows = 24).map(::item) } })
        val popular = got[0] ?: throw java.io.IOException("Internet Archive unavailable")
        val shelves = mutableListOf(Shelf("New Releases", got[1].orEmpty()), Shelf("Most Listened", popular.drop(12)))
        subjects.forEachIndexed { i, s -> got[i + 2]?.takeIf { it.isNotEmpty() }?.let { shelves += Shelf(s, it) } }
        return Home(popular.take(12), shelves)
    }

    override fun search(q: String) = Archive.search("collection:librivoxaudio AND (title:($q) OR creator:($q))", rows = 50, ttl = Net.HOUR).map(::item)

    override fun detail(item: Item): Detail {
        val (meta, tracks) = Archive.tracks(item.id)
        val desc = meta.optStringOrNull("description")?.let(AniList::clean) ?: item.description
        val play = Action.Play(tracks.map { it.url }, tracks.map { it.title }, artwork = item.poster, subtitle = item.extra["author"])
        return Detail(item.copy(description = desc), play.takeIf { tracks.isNotEmpty() }, "Listen", null,
            listOf(Action.Link("https://archive.org/details/${item.id}", "Internet Archive"), Action.Link("https://librivox.org/search?q=${Net.enc(item.title)}&search_form=advanced", "LibriVox")),
            listOfNotNull(item.extra["author"]?.takeIf { it.isNotBlank() }?.let { "Author" to it }, "Chapters" to tracks.size.toString(), meta.optStringOrNull("runtime")?.let { "Length" to it }, "Licence" to "Public domain"),
            listOf(Section("Chapters", tracks.mapIndexed { i, t -> Row(t.title, null, null, play.copy(index = i), t.length, t.url to "${item.title} – ${t.title}.mp3") })))
    }

    override fun random() = Archive.search("collection:librivoxaudio", rows = 50, page = (1..40).random(), ttl = 24 * Net.HOUR).randomOrNull()?.let(::item)
}

/**
 * Music: artists' own Bandcamp pages (from your bundled artist directory), the Live Music
 * Archive's taper-friendly concert recordings, and Creative Commons netlabel releases.
 */
class Music(private val ctx: Context) : Source, HasMode {
    override val mode = Mode.MUSIC
    override val chips = listOf("All", "Albums", "Live recordings", "Netlabels", "Electronic", "Rock", "Jazz", "Hip hop", "Ambient", "Folk")

    private fun archiveItem(d: Archive.Doc, kind: String) = Item(mode, "ia:" + d.id, d.title, Archive.cover(d.id), null, d.year, null,
        listOf(kind), d.creator ?: "", d.description, extra = mapOf("artist" to (d.creator ?: ""), "kind" to kind))

    private val directory by lazy {
        ctx.assets.list("artists").orEmpty().flatMap { f -> ctx.assets.open("artists/$f").bufferedReader().readLines() }
            .mapNotNull { l -> l.split('\t').takeIf { it.size == 2 }?.let { it[0] to it[1].split(',').first() } }
    }

    /** A handful of directory artists, the same set for the whole day. */
    private fun todaysArtists(n: Int): List<Pair<String, String>> {
        val day = System.currentTimeMillis() / 86_400_000
        val r = java.util.Random(day); val d = directory
        return if (d.isEmpty()) emptyList() else List(n) { d[r.nextInt(d.size)] }
    }

    /** Albums on an artist's Bandcamp page (null when Bandcamp asks for a browser check). */
    private fun bandcamp(name: String, sub: String): List<Item>? = runCatching {
        val html = Net.get("https://$sub.bandcamp.com/music", 24 * Net.HOUR)
        if ("Client Challenge" in html) return null
        Regex("""<li[^>]*data-item-id="(album|track)-(\d+)"[^>]*>.*?<a href="([^"]+)".*?<img[^>]*?(?:data-original|src)="([^"]+)".*?<p class="title">\s*(.*?)\s*(?:<br>|</p>)""", RegexOption.DOT_MATCHES_ALL)
            .findAll(html).map { m ->
                val href = m.groupValues[3].let { if (it.startsWith("http")) it else "https://$sub.bandcamp.com$it" }
                Item(mode, "bc:$href", unescape(m.groupValues[5].replace(Regex("<[^>]+>"), "").trim()), m.groupValues[4].replace(Regex("_\\d+\\.jpg$"), "_10.jpg"),
                    null, null, null, listOf("Albums"), name, null, extra = mapOf("artist" to name, "kind" to "Bandcamp", "url" to href))
            }.toList()
    }.getOrNull()

    private fun unescape(s: String) = s.replace("&amp;", "&").replace("&quot;", "\"").replace("&#39;", "'").replace("&lt;", "<").replace("&gt;", ">")

    override fun home(chip: String?): Home {
        val c = chip?.takeIf { it != "All" }
        val shelves = mutableListOf<Shelf>()
        var hero = emptyList<Item>()
        val artists = if (c == null || c == "Albums") todaysArtists(10) else emptyList()
        val got = Par.all(listOf<() -> List<Item>>(
            { if (c == null || c == "Live recordings") Archive.search("collection:etree", rows = 30).map { archiveItem(it, "Live recordings") } else emptyList() },
            { if (c == null || c == "Netlabels") Archive.search("collection:netlabels AND mediatype:audio", rows = 30).map { archiveItem(it, "Netlabels") } else emptyList() }) +
            artists.map { (n, s) -> { bandcamp(n, s)?.take(3).orEmpty() } }, timeoutMs = 12_000)
        val albums = got.drop(2).flatMap { it.orEmpty() }
        if (albums.isNotEmpty()) { hero = albums.shuffled(java.util.Random(7)).take(12); shelves += Shelf("Fresh from Bandcamp artists", albums) }
        val live = got[0].orEmpty(); val net = got[1].orEmpty()
        val genre = c?.takeIf { it !in setOf("Albums", "Live recordings", "Netlabels") }
        if (genre != null) shelves += Shelf(genre, Archive.search("collection:netlabels AND subject:(\"${genre.lowercase()}\")", rows = 40).map { archiveItem(it, "Netlabels") })
        if (live.isNotEmpty()) shelves += Shelf("Full recordings", live)
        if (net.isNotEmpty()) shelves += Shelf("Netlabel releases", net)
        if (hero.isEmpty()) hero = (live.take(6) + net.take(6) + shelves.flatMap { it.items }.take(12)).distinctBy { it.id }.take(12)
        return Home(hero, shelves)
    }

    override fun search(q: String): List<Item> {
        val artists = directory.filter { it.first.contains(q, true) }.take(6).mapNotNull { (n, s) -> bandcamp(n, s)?.take(4) }.flatten()
        val ia = Archive.search("(collection:etree OR collection:netlabels) AND (title:($q) OR creator:($q))", rows = 40, ttl = Net.HOUR)
            .map { archiveItem(it, if ("etree" in it.subjects.joinToString()) "Live recordings" else "Recordings") }
        return artists + ia
    }

    override fun detail(item: Item): Detail {
        if (item.id.startsWith("bc:")) {
            val url = item.extra["url"] ?: item.id.removePrefix("bc:")
            val html = runCatching { Net.get(url, 24 * Net.HOUR) }.getOrNull()
            val json = html?.let { Regex("data-tralbum=\"([^\"]+)\"").find(it)?.groupValues?.get(1) }?.let { JSONObject(unescape(it)) }
            val tracks = json?.optJSONArray("trackinfo")?.objects().orEmpty().mapNotNull { t ->
                val f = t.optJSONObject("file")?.optStringOrNull("mp3-128") ?: return@mapNotNull null
                Triple(f, t.optString("title"), t.optDouble("duration").takeIf { !it.isNaN() }?.let { "%d:%02d".format((it / 60).toInt(), (it % 60).toInt()) })
            }
            val link = Action.Link(url, "Bandcamp")
            if (tracks.isEmpty()) return Detail(item, link, "Open on Bandcamp", null, listOf(link), listOf("Artist" to (item.extra["artist"] ?: "")))
            val play = Action.Play(tracks.map { it.first }, tracks.map { it.second }, artwork = item.poster, subtitle = item.extra["artist"])
            return Detail(item.copy(description = json?.optJSONObject("current")?.optStringOrNull("about")), play, "Play album", null, listOf(link),
                listOfNotNull("Artist" to (item.extra["artist"] ?: ""), "Tracks" to tracks.size.toString(), json?.optJSONObject("current")?.optStringOrNull("release_date")?.let { "Released" to it.take(11) }),
                listOf(Section("Tracks", tracks.mapIndexed { i, t -> Row(t.second, null, null, play.copy(index = i), t.third) })))
        }
        val id = item.id.removePrefix("ia:")
        val (meta, tracks) = Archive.tracks(id)
        val play = Action.Play(tracks.map { it.url }, tracks.map { it.title }, artwork = item.poster, subtitle = item.extra["artist"])
        return Detail(item.copy(description = meta.optStringOrNull("description")?.let(AniList::clean) ?: item.description), play.takeIf { tracks.isNotEmpty() },
            if (item.extra["kind"] == "Live recordings") "Play show" else "Play", null, listOf(Action.Link("https://archive.org/details/$id", "Internet Archive")),
            listOfNotNull(item.extra["artist"]?.takeIf { it.isNotBlank() }?.let { "Artist" to it }, meta.optStringOrNull("venue")?.let { "Venue" to it },
                meta.optStringOrNull("date")?.let { "Date" to it }, "Tracks" to tracks.size.toString(), meta.optStringOrNull("licenseurl")?.let { "Licence" to it.substringAfter("licenses/").trimEnd('/') }),
            listOf(Section("Tracks", tracks.mapIndexed { i, t -> Row(t.title, null, null, play.copy(index = i), t.length, t.url to "${item.title} – ${t.title}.mp3") })))
    }

    override fun random(): Item? = Archive.search("collection:etree", rows = 50, page = (1..30).random(), ttl = 24 * Net.HOUR).randomOrNull()?.let { archiveItem(it, "Live recordings") }
}
