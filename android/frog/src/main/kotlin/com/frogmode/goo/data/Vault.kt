package com.frogmode.goo.data

import android.util.Xml
import com.frogmode.goo.Mode
import org.xmlpull.v1.XmlPullParser
import java.io.StringReader

/**
 * The black frog's world: empty until you add your own sources.  It understands any
 * M3U / M3U8 playlist, RSS / Atom / podcast-style media feeds, direct media links and
 * plain web pages (Lumen finds the video in those).  Nothing is built in.
 */
class Vault(private val store: Store) : Source, HasMode {
    override val mode = Mode.VAULT
    override val chips: List<String> get() = listOf("All") + store.vaultSources().map { it.name }

    enum class Kind(val label: String) { PLAYLIST("Playlist"), FEED("Feed"), MEDIA("Link"), PAGE("Web page"), STREAM("Stream") }

    private val mediaExt = Regex("""\.(mp4|m4v|mkv|webm|mov|avi|ts|m2ts|flv|mp3|m4a|aac|flac|ogg|opus|wav|mpd)(\?.*)?$""", RegexOption.IGNORE_CASE)

    /** Work out what a link is (playlist, feed, media, page). */
    fun detect(url: String): Pair<Kind, String?> {
        if (mediaExt.containsMatchIn(url)) return Kind.MEDIA to null
        val body = runCatching { Net.get(url, 30 * 60_000L) }.getOrNull() ?: return Kind.PAGE to null
        val head = body.trimStart().take(4000)
        return when {
            head.startsWith("#EXTM3U") && "#EXT-X-" in head -> Kind.STREAM to null        // an HLS stream itself
            head.startsWith("#EXTM3U") || (url.endsWith(".m3u", true) || url.endsWith(".m3u8", true)) -> Kind.PLAYLIST to body
            head.contains("<rss", true) || head.contains("<feed", true) -> Kind.FEED to body
            else -> Kind.PAGE to null
        }
    }

    private fun itemsOf(src: Store.VaultSource): List<Item> {
        val (kind, body) = detect(src.url)
        fun one(title: String, url: String, art: String? = null, meta: String = kind.label) =
            Item(mode, "v" + (src.url + url).hashCode().toUInt().toString(16), title, art, null, null, null, listOf(src.name), meta, null,
                extra = mapOf("url" to url, "source" to src.name, "kind" to kind.name, "page" to (kind == Kind.PAGE).toString()))
        return when (kind) {
            Kind.PLAYLIST -> M3u.parse(body.orEmpty(), src.url).map { e ->
                one(e.name, e.url, e.logo, e.group ?: "Playlist").let { it.copy(extra = it.extra + listOfNotNull(e.ua?.let { u -> "ua" to u }, e.referrer?.let { r -> "ref" to r })) }
            }
            Kind.FEED -> Feed.parse(body.orEmpty()).map { e -> one(e.title, e.url, e.image, e.date ?: "Feed").copy(description = e.description) }
            Kind.MEDIA, Kind.STREAM, Kind.PAGE -> listOf(one(src.name, src.url))
        }
    }

    override fun home(chip: String?): Home {
        val srcs = store.vaultSources().filter { chip == null || chip == "All" || it.name == chip }
        if (srcs.isEmpty()) return Home(emptyList(), emptyList())
        val lists = Par.all(srcs.map { s -> { itemsOf(s) } }, timeoutMs = 20_000)
        val shelves = srcs.mapIndexed { i, s -> Shelf(s.name, lists[i].orEmpty()) }.filter { it.items.isNotEmpty() }
        val all = shelves.flatMap { it.items }
        return Home(all.sortedBy { it.poster == null }.take(14), shelves)
    }

    override fun search(q: String) = home(null).shelves.flatMap { it.items }.filter { it.title.contains(q, true) }.distinctBy { it.id }

    override fun detail(item: Item): Detail {
        val url = item.extra["url"] ?: return Detail(item)
        val headers = buildMap { item.extra["ua"]?.let { put("User-Agent", it) }; item.extra["ref"]?.let { put("Referer", it) } }
        val play = if (item.extra["page"] == "true") Action.Play(listOf(url), listOf(item.title))           // a page: Lumen looks for the video
                   else Action.Play(listOf(url), listOf(item.title), headers = headers, artwork = item.poster, subtitle = item.extra["source"])
        return Detail(item, play.copy(), "Play", null, listOf(Action.Link(url, "Open link")),
            listOfNotNull("Source" to (item.extra["source"] ?: ""), "Type" to (item.extra["kind"]?.let { k -> Kind.valueOf(k).label } ?: ""), "Address" to url.substringAfter("://").take(60)))
    }

    override fun random(): Item? = runCatching { home(null).shelves.flatMap { it.items }.randomOrNull() }.getOrNull()
}

/** M3U / M3U8 playlists: name, logo, group and per-entry user-agent / referrer. */
object M3u {
    data class Entry(val name: String, val url: String, val logo: String?, val group: String?, val ua: String?, val referrer: String?)
    fun parse(text: String, base: String): List<Entry> {
        val out = ArrayList<Entry>(); var name: String? = null; var logo: String? = null; var group: String? = null; var ua: String? = null; var ref: String? = null
        for (raw in text.lineSequence()) {
            val l = raw.trim()
            when {
                l.startsWith("#EXTINF") -> { name = l.substringAfterLast(',').trim(); logo = attr(l, "tvg-logo"); group = attr(l, "group-title"); ua = attr(l, "http-user-agent"); ref = attr(l, "http-referrer") }
                l.startsWith("#EXTVLCOPT:http-user-agent=") -> ua = l.substringAfter('=')
                l.startsWith("#EXTVLCOPT:http-referrer=") -> ref = l.substringAfter('=')
                l.isNotEmpty() && !l.startsWith("#") -> {
                    val url = runCatching { java.net.URL(java.net.URL(base), l).toString() }.getOrDefault(l)
                    out += Entry(name?.takeIf { it.isNotBlank() } ?: url.substringAfterLast('/'), url, logo, group, ua, ref)
                    name = null; logo = null; group = null; ua = null; ref = null
                }
            }
        }
        return out
    }
    private fun attr(l: String, k: String) = Regex("$k=\"([^\"]*)\"").find(l)?.groupValues?.get(1)?.takeIf { it.isNotBlank() }
}

/** RSS 2.0 / Atom / Media RSS: every entry that carries playable media. */
object Feed {
    data class Entry(val title: String, val url: String, val image: String?, val description: String?, val date: String?)
    fun parse(xml: String): List<Entry> {
        val p = Xml.newPullParser(); p.setFeature(XmlPullParser.FEATURE_PROCESS_NAMESPACES, false); p.setInput(StringReader(xml))
        val out = ArrayList<Entry>(); var channelImage: String? = null
        var inItem = false; var title: String? = null; var url: String? = null; var image: String? = null; var desc: String? = null; var date: String? = null; var tag = ""
        while (p.next() != XmlPullParser.END_DOCUMENT) {
            when (p.eventType) {
                XmlPullParser.START_TAG -> {
                    tag = p.name
                    when (tag) {
                        "item", "entry" -> { inItem = true; title = null; url = null; image = null; desc = null; date = null }
                        "enclosure", "media:content" -> if (inItem && url == null) p.getAttributeValue(null, "url")?.let { url = it }
                        "link" -> if (inItem && p.getAttributeValue(null, "rel") == "enclosure") url = p.getAttributeValue(null, "href")
                        "media:thumbnail" -> p.getAttributeValue(null, "url")?.let { if (inItem) image = it }
                        "itunes:image" -> p.getAttributeValue(null, "href")?.let { if (inItem) image = it else channelImage = it }
                    }
                }
                XmlPullParser.TEXT -> {
                    val t = p.text?.trim().orEmpty(); if (t.isEmpty()) continue
                    if (inItem) when (tag) { "title" -> title = t; "description", "summary", "itunes:summary" -> desc = AniList.clean(t).take(800); "pubDate", "published", "updated" -> date = t.take(16) }
                    else if (tag == "url" && channelImage == null) channelImage = t
                }
                XmlPullParser.END_TAG -> {
                    if (p.name == "item" || p.name == "entry") { inItem = false; url?.let { out += Entry(title ?: it.substringAfterLast('/'), it, image ?: channelImage, desc, date) } }
                    tag = ""
                }
            }
        }
        return out
    }
}
