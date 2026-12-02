package com.frogmode.goo.data

import android.content.Context
import com.frogmode.goo.Mode
import org.json.JSONArray
import org.json.JSONObject
import java.util.Calendar

/**
 * Anime and manga from AniList's public GraphQL API (no key).  Adult titles are always
 * excluded.  Playback / reading goes to the official services AniList lists for each
 * title; trailers open on YouTube.
 */
class AniList(private val ctx: Context, override val mode: Mode) : Source, HasMode {
    private val type = if (mode == Mode.ANIME) "ANIME" else "MANGA"
    override val chips = listOf("All", "Action", "Adventure", "Comedy", "Drama", "Fantasy", "Horror", "Mystery", "Psychological",
        "Romance", "Sci-Fi", "Slice of Life", "Sports", "Supernatural", "Thriller", "Mecha", "Music")

    private val fields = """id title{english romaji} coverImage{extraLarge large color} bannerImage startDate{year} averageScore genres format
        episodes chapters duration status nextAiringEpisode{episode airingAt}"""

    private fun gql(query: String, vars: JSONObject = JSONObject(), ttl: Long = Net.HOUR): JSONObject {
        val body = JSONObject().put("query", query).put("variables", vars).toString()
        val o = JSONObject(Net.post("https://graphql.anilist.co", body, ttl))
        o.optJSONArray("errors")?.let { e -> if (!o.has("data") || o.isNull("data")) throw java.io.IOException(e.optJSONObject(0)?.optString("message") ?: "AniList error") }
        return o.getJSONObject("data")
    }

    private fun item(m: JSONObject): Item {
        val t = m.optJSONObject("title")
        val cover = m.optJSONObject("coverImage")
        val fmt = m.optStringOrNull("format")
        val next = m.optJSONObject("nextAiringEpisode")
        val meta = when {
            mode == Mode.ANIME && m.optIntOrNull("duration") != null && fmt != "MOVIE" -> "${m.optInt("duration")} min"
            mode == Mode.ANIME && fmt == "MOVIE" -> "Movie"
            mode == Mode.MANGA && m.optIntOrNull("chapters") != null -> "${m.optInt("chapters")} ch"
            else -> ""
        }
        return Item(mode, m.getInt("id").toString(),
            t?.optStringOrNull("english") ?: t?.optStringOrNull("romaji") ?: "Untitled",
            cover?.optStringOrNull("extraLarge") ?: cover?.optStringOrNull("large"), m.optStringOrNull("bannerImage"),
            m.optJSONObject("startDate")?.optIntOrNull("year"), m.optIntOrNull("averageScore"),
            m.optJSONArray("genres")?.strings().orEmpty(), meta, null,
            cover?.optStringOrNull("color")?.let { runCatching { android.graphics.Color.parseColor(it) }.getOrNull() },
            buildMap {
                fmt?.let { put("format", it) }
                m.optIntOrNull("episodes")?.let { put("episodes", it.toString()) }
                m.optIntOrNull("chapters")?.let { put("chapters", it.toString()) }
                next?.let { put("next", it.optInt("episode").toString()); put("nextAt", it.optLong("airingAt").toString()) }
                m.optStringOrNull("status")?.let { put("status", it) }
            })
    }

    private fun list(o: JSONObject?, key: String = "media") = o?.optJSONArray(key)?.objects()?.map(::item).orEmpty()

    override fun home(chip: String?): Home {
        val genre = chip?.takeIf { it != "All" }
        val now = System.currentTimeMillis() / 1000
        val cal = Calendar.getInstance()
        val season = when (cal.get(Calendar.MONTH)) { in 0..2 -> "WINTER"; in 3..5 -> "SPRING"; in 6..8 -> "SUMMER"; else -> "FALL" }
        val g = ", genre: \$g"                                     // null genre = no filter (AniList drops null arguments)
        val q = if (mode == Mode.ANIME) """query(${'$'}g: String, ${'$'}s: MediaSeason, ${'$'}y: Int, ${'$'}from: Int, ${'$'}to: Int) {
            trending: Page(perPage: 30) { media(type: ANIME, sort: TRENDING_DESC, isAdult: false$g) { $fields } }
            airing: Page(perPage: 50) { airingSchedules(airingAt_greater: ${'$'}from, airingAt_lesser: ${'$'}to, sort: TIME_DESC) { episode airingAt media { isAdult $fields } } }
            season: Page(perPage: 24) { media(type: ANIME, season: ${'$'}s, seasonYear: ${'$'}y, sort: POPULARITY_DESC, isAdult: false$g) { $fields } }
            popular: Page(perPage: 24) { media(type: ANIME, sort: POPULARITY_DESC, isAdult: false$g) { $fields } }
            top: Page(perPage: 24) { media(type: ANIME, sort: SCORE_DESC, isAdult: false$g) { $fields } }
            movies: Page(perPage: 24) { media(type: ANIME, format: MOVIE, sort: POPULARITY_DESC, isAdult: false$g) { $fields } }
        }""" else """query(${'$'}g: String) {
            trending: Page(perPage: 30) { media(type: MANGA, sort: TRENDING_DESC, isAdult: false$g) { $fields } }
            updated: Page(perPage: 24) { media(type: MANGA, status: RELEASING, sort: UPDATED_AT_DESC, isAdult: false$g) { $fields } }
            manhwa: Page(perPage: 24) { media(type: MANGA, countryOfOrigin: "KR", sort: POPULARITY_DESC, isAdult: false$g) { $fields } }
            popular: Page(perPage: 24) { media(type: MANGA, sort: POPULARITY_DESC, isAdult: false$g) { $fields } }
            top: Page(perPage: 24) { media(type: MANGA, sort: SCORE_DESC, isAdult: false$g) { $fields } }
        }"""
        val vars = JSONObject().apply { genre?.let { put("g", it) }; put("s", season); put("y", cal.get(Calendar.YEAR)); put("from", now - 3 * 86400); put("to", now) }
        val d = gql(q, vars, ttl = 30 * 60_000L)
        val trending = list(d.optJSONObject("trending"))
        return if (mode == Mode.ANIME) {
            val fresh = d.optJSONObject("airing")?.optJSONArray("airingSchedules")?.objects().orEmpty()
                .filter { it.optJSONObject("media")?.optBoolean("isAdult") == false }
                .map { s -> item(s.getJSONObject("media")).let { it.copy(meta = "Ep ${s.optInt("episode")}", extra = it.extra + ("aired" to s.optLong("airingAt").toString())) } }
                .filter { genre == null || genre in it.genres }.distinctBy { it.id }
            Home(trending, listOf(Shelf("New Episodes", fresh), Shelf("This Season", list(d.optJSONObject("season"))),
                Shelf("Popular", list(d.optJSONObject("popular"))), Shelf("Top Rated", list(d.optJSONObject("top"))), Shelf("Movies", list(d.optJSONObject("movies")))).filter { it.items.isNotEmpty() })
        } else Home(trending, listOf(Shelf("Recently Updated", list(d.optJSONObject("updated"))), Shelf("Manhwa", list(d.optJSONObject("manhwa"))),
            Shelf("Popular", list(d.optJSONObject("popular"))), Shelf("Top Rated", list(d.optJSONObject("top")))).filter { it.items.isNotEmpty() })
    }

    override fun search(q: String): List<Item> = list(gql("""query(${'$'}q: String) { Page(perPage: 40) { media(type: $type, search: ${'$'}q, isAdult: false, sort: SEARCH_MATCH) { $fields } } }""",
        JSONObject().put("q", q)).optJSONObject("Page"))

    override fun random(): Item? {
        val page = (1..40).random()
        return list(gql("""query { Page(page: $page, perPage: 25) { media(type: $type, sort: POPULARITY_DESC, isAdult: false) { $fields } } }""", ttl = 24 * Net.HOUR).optJSONObject("Page")).randomOrNull()
    }

    override fun detail(item: Item): Detail {
        val d = gql("""query(${'$'}id: Int) { Media(id: ${'$'}id) { $fields description(asHtml: false) season seasonYear volumes source
            trailer { id site } studios(isMain: true) { nodes { name } }
            externalLinks { site url type language }
            streamingEpisodes { title thumbnail url site }
            relations { edges { relationType node { isAdult type $fields } } }
            recommendations(perPage: 12, sort: RATING_DESC) { nodes { mediaRecommendation { isAdult $fields } } } } }""",
            JSONObject().put("id", item.id.toInt()), ttl = 6 * Net.HOUR).getJSONObject("Media")
        val full = item(d).copy(description = d.optStringOrNull("description")?.let(::clean))
        val links = d.optJSONArray("externalLinks")?.objects().orEmpty()
            .filter { it.optString("type") == "STREAMING" || it.optString("site").contains("Official", true) }
            .filter { it.optStringOrNull("language").let { l -> l == null || l == "English" } }
            .map { Action.Link(it.getString("url"), it.getString("site")) }.distinctBy { it.label }
        val streaming = links.filter { !it.label.contains("Official", true) && !it.label.equals("Twitter", true) }
        val episodes = d.optJSONArray("streamingEpisodes")?.objects().orEmpty().map {
            Row(it.optString("title"), it.optString("site"), it.optStringOrNull("thumbnail"), Action.Link(it.getString("url"), it.optString("site")))
        }
        val trailer = d.optJSONObject("trailer")?.takeIf { it.optString("site") == "youtube" }?.let { Action.Link("https://www.youtube.com/watch?v=${it.getString("id")}", "Trailer") }
        val related = d.optJSONObject("relations")?.optJSONArray("edges")?.objects().orEmpty()
            .filter { it.optJSONObject("node")?.optBoolean("isAdult") == false && it.optJSONObject("node")?.optString("type") == type }
            .map { e -> item(e.getJSONObject("node")).let { it.copy(meta = e.optString("relationType").lowercase().replace('_', ' ').replaceFirstChar(Char::uppercase)) } }
        val recs = d.optJSONObject("recommendations")?.optJSONArray("nodes")?.objects().orEmpty()
            .mapNotNull { it.optJSONObject("mediaRecommendation") }.filter { !it.optBoolean("isAdult") }.map(::item)
        val next = d.optJSONObject("nextAiringEpisode")
        val facts = buildList {
            d.optStringOrNull("format")?.let { add("Format" to it.replace('_', ' ')) }
            d.optStringOrNull("status")?.let { add("Status" to it.lowercase().replace('_', ' ').replaceFirstChar(Char::uppercase)) }
            if (mode == Mode.ANIME) d.optIntOrNull("episodes")?.let { add("Episodes" to it.toString()) }
            else { d.optIntOrNull("chapters")?.let { add("Chapters" to it.toString()) }; d.optIntOrNull("volumes")?.let { add("Volumes" to it.toString()) } }
            if (d.optStringOrNull("season") != null) add("Season" to "${d.getString("season").lowercase().replaceFirstChar(Char::uppercase)} ${d.optInt("seasonYear")}")
            d.optJSONObject("studios")?.optJSONArray("nodes")?.objects()?.firstOrNull()?.optStringOrNull("name")?.let { add("Studio" to it) }
            next?.let { add("Next" to "Ep ${it.optInt("episode")} · ${whenText(it.optLong("airingAt"))}") }
        }
        val primary = streaming.firstOrNull() ?: links.firstOrNull()
        return Detail(full, primary, primary?.let { (if (mode == Mode.ANIME) "Watch on " else "Read on ") + it.label } ?: "No official source", trailer, links, facts,
            listOfNotNull(
                episodes.takeIf { it.isNotEmpty() }?.let { Section("Episodes", it) },
                related.takeIf { it.isNotEmpty() }?.let { Section("Related", items = it) },
                recs.takeIf { it.isNotEmpty() }?.let { Section("You might like", items = it) }))
    }

    override fun schedule(): List<Shelf> {
        if (mode != Mode.ANIME) return mangaSchedule()
        val now = System.currentTimeMillis() / 1000
        val d = gql("""query(${'$'}from: Int, ${'$'}to: Int) { Page(perPage: 100) { airingSchedules(airingAt_greater: ${'$'}from, airingAt_lesser: ${'$'}to, sort: TIME) { episode airingAt media { isAdult $fields } } } }""",
            JSONObject().put("from", now).put("to", now + 7 * 86400), ttl = 30 * 60_000L)
        return d.getJSONObject("Page").getJSONArray("airingSchedules").objects().filter { it.optJSONObject("media")?.optBoolean("isAdult") == false }
            .groupBy { dayLabel(it.optLong("airingAt")) }
            .map { (day, list) -> Shelf(day, list.map { s -> item(s.getJSONObject("media")).let { it.copy(meta = "Ep ${s.optInt("episode")} · ${clock(s.optLong("airingAt"))}") } }) }
    }

    private fun mangaSchedule() = listOf(Shelf("Releasing now", list(gql("""query { Page(perPage: 30) { media(type: MANGA, status: RELEASING, sort: TRENDING_DESC, isAdult: false) { $fields } } }""").optJSONObject("Page"))))

    override fun updates(saved: List<Item>): List<Row> {
        val ids = saved.mapNotNull { it.id.toIntOrNull() }.take(50)
        if (ids.isEmpty()) return emptyList()
        val d = gql("""query(${'$'}ids: [Int]) { Page(perPage: 50) { media(id_in: ${'$'}ids) { $fields } } }""", JSONObject().put("ids", JSONArray(ids)), ttl = 15 * 60_000L)
        return list(d.optJSONObject("Page")).mapNotNull { it ->
            val next = it.extra["next"] ?: return@mapNotNull null
            Row(it.title, "Episode $next · ${whenText(it.extra["nextAt"]!!.toLong())}", it.poster, Action.Open(it))
        }
    }

    override fun seed(): Home? = runCatching {
        if (mode == Mode.ANIME) {
            val a = JSONArray(ctx.assets.open("skeleton_anime_seed.json").bufferedReader().readText()).objects().map {
                Item(mode, it.getInt("id").toString(), it.getString("title"), it.optStringOrNull("poster"), null, it.optIntOrNull("year"), it.optIntOrNull("score"),
                    it.optJSONArray("genres")?.strings().orEmpty(), it.optStringOrNull("format") ?: "", null,
                    it.optStringOrNull("poster_color")?.let { c -> runCatching { android.graphics.Color.parseColor(c) }.getOrNull() })
            }
            Home(a.take(30), listOf(Shelf("Popular", a.drop(30).take(30)), Shelf("Classics", a.drop(60).take(30))))
        } else {
            val a = JSONArray(ctx.assets.open("manga_seed.json").bufferedReader().readText()).objects().map {
                val t = it.optJSONObject("title")
                Item(mode, it.getInt("id").toString(), t?.optStringOrNull("english") ?: t?.optStringOrNull("romaji") ?: "", it.optJSONObject("coverImage")?.optStringOrNull("extraLarge"),
                    it.optStringOrNull("bannerImage"), null, it.optIntOrNull("averageScore"), it.optJSONArray("genres")?.strings().orEmpty(),
                    it.optIntOrNull("chapters")?.let { c -> "$c ch" } ?: "", it.optStringOrNull("description")?.let(::clean))
            }
            Home(a.take(12), listOf(Shelf("Popular", a.drop(6))))
        }
    }.getOrNull()

    companion object {
        fun clean(s: String) = s.replace(Regex("<br\\s*/?>"), "\n").replace(Regex("<[^>]+>"), "").replace("&quot;", "\"").replace("&amp;", "&").replace("&#039;", "'").replace(Regex("\n{3,}"), "\n\n").trim()
        fun dayLabel(t: Long): String {
            val c = Calendar.getInstance().apply { timeInMillis = t * 1000 }
            val today = Calendar.getInstance()
            val diff = ((c.timeInMillis / 86_400_000) - (today.timeInMillis / 86_400_000)).toInt()
            return when (diff) { 0 -> "Today"; 1 -> "Tomorrow"; else -> java.text.SimpleDateFormat("EEEE", java.util.Locale.getDefault()).format(c.time) }
        }
        fun clock(t: Long): String = java.text.DateFormat.getTimeInstance(java.text.DateFormat.SHORT).format(java.util.Date(t * 1000))
        fun whenText(t: Long): String { val s = t - System.currentTimeMillis() / 1000; return when { s < 3600 -> "in ${(s / 60).coerceAtLeast(1)} min"; s < 86400 -> "in ${s / 3600} h"; else -> "in ${s / 86400} d" } }
    }
}

/** Sources that know which mode they serve. */
interface HasMode { val mode: Mode }
