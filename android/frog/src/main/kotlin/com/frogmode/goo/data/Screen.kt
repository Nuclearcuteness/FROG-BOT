package com.frogmode.goo.data

import android.content.Context
import com.frogmode.goo.Mode
import org.json.JSONArray
import org.json.JSONObject

/**
 * Movies: Apple's public top-movie charts and search (no key) – official trailers play
 * in Lumen, and the title opens on Apple TV or JustWatch to find where it streams.
 * Your bundled seed adds the "Coming soon" shelf.
 */
class Movies(private val ctx: Context) : Source, HasMode {
    override val mode = Mode.MOVIES
    private val genres = linkedMapOf("Action" to 4401, "Adventure" to 4401, "Animation" to 4402, "Comedy" to 4404, "Documentary" to 4405, "Drama" to 4406,
        "Family" to 4410, "Horror" to 4408, "Independent" to 4409, "Romance" to 4412, "Science Fiction" to 4413, "Thriller" to 4416, "Western" to 4418, "Classics" to 4403)
    override val chips = listOf("All") + genres.keys.toList()

    private fun chart(genre: Int?, limit: Int = 50): List<Item> {
        val url = "https://itunes.apple.com/us/rss/topmovies/limit=$limit" + (genre?.let { "/genre=$it" } ?: "") + "/json"
        return JSONObject(Net.get(url, 6 * Net.HOUR)).optJSONObject("feed")?.optJSONArray("entry")?.objects().orEmpty().map { e ->
            val id = e.optJSONObject("id")?.optJSONObject("attributes")?.optString("im:id").orEmpty()
            val img = e.optJSONArray("im:image")?.objects()?.lastOrNull()?.optString("label")
            val date = e.optJSONObject("im:releaseDate")?.optJSONObject("attributes")?.optString("label").orEmpty()
            val preview = e.optJSONArray("link")?.objects()?.firstOrNull { it.optJSONObject("attributes")?.optString("im:assetType") == "preview" }
                ?.optJSONObject("attributes")?.optString("href")
            Item(mode, "it$id", e.optJSONObject("im:name")?.optString("label").orEmpty(), big(img), null,
                Regex("\\d{4}").find(date)?.value?.toIntOrNull(), null,
                listOfNotNull(e.optJSONObject("category")?.optJSONObject("attributes")?.optString("label")),
                "", e.optJSONObject("summary")?.optString("label"),
                extra = buildMap { preview?.let { put("trailer", it) }; put("itunes", id) })
        }.filter { it.title.isNotBlank() }
    }

    private fun big(u: String?) = u?.replace(Regex("/\\d+x\\d+bb\\.(png|jpg)$"), "/600x900bb.jpg")

    override fun home(chip: String?): Home {
        val g = chip?.let { genres[it] }
        val extra = if (g == null) listOf("Action" to 4401, "Comedy" to 4404, "Science Fiction" to 4413, "Horror" to 4408, "Family" to 4410, "Documentary" to 4405) else emptyList()
        val got = Par.all(listOf<() -> List<Item>>({ chart(g) }) + extra.map { (_, id) -> { chart(id, 25) } })
        val top = got[0] ?: throw java.io.IOException("Apple charts unavailable")
        val shelves = mutableListOf(Shelf("Now Playing", top.drop(10).ifEmpty { top }))
        extra.forEachIndexed { i, (name, _) -> got[i + 1]?.takeIf { it.isNotEmpty() }?.let { shelves += Shelf(name, it) } }
        seedItems().takeIf { it.isNotEmpty() && g == null }?.let { shelves.add(1, Shelf("Coming Soon", it)) }
        return Home(top.take(20), shelves)
    }

    private fun seedItems(): List<Item> = runCatching {
        JSONArray(ctx.assets.open("skeleton_movie_tv_seed.json").bufferedReader().readText()).objects().filter { it.optString("mode") == "movie" }.map {
            Item(mode, "tmdb${it.getInt("id")}", it.getString("title"), it.optStringOrNull("poster")?.let { p -> "https://image.tmdb.org/t/p/w500$p" },
                it.optStringOrNull("backdrop")?.let { p -> "https://image.tmdb.org/t/p/w1280$p" }, it.optString("date").take(4).toIntOrNull(), it.optIntOrNull("score"),
                emptyList(), "Coming soon", it.optStringOrNull("overview"))
        }
    }.getOrDefault(emptyList())

    override fun seed(): Home? = seedItems().takeIf { it.isNotEmpty() }?.let { Home(it, listOf(Shelf("Coming Soon", it))) }

    /** Apple's movie search is switched off, so search every chart (cached for hours) plus the seed. */
    override fun search(q: String): List<Item> {
        val all = Par.all((listOf<Int?>(null) + genres.values.distinct()).map { g -> { chart(g, 100) } }).flatMap { it.orEmpty() } + seedItems()
        val words = q.lowercase().split(' ').filter { it.isNotBlank() }
        return all.distinctBy { it.id }.filter { m -> words.all { w -> m.title.lowercase().contains(w) } }.sortedBy { it.title.length }
    }

    private fun fromLookup(r: JSONObject) = Item(mode, "it${r.optLong("trackId")}", r.optString("trackName"), big(r.optStringOrNull("artworkUrl100")), null,
        r.optString("releaseDate").take(4).toIntOrNull(), null, listOfNotNull(r.optStringOrNull("primaryGenreName")),
        r.optLong("trackTimeMillis").takeIf { it > 0 }?.let { "${it / 60000} min" } ?: "", r.optStringOrNull("longDescription"),
        extra = buildMap { r.optStringOrNull("previewUrl")?.let { put("trailer", it) }; r.optStringOrNull("trackViewUrl")?.let { put("store", it) }; r.optStringOrNull("contentAdvisoryRating")?.let { put("rating", it) }; r.optStringOrNull("artistName")?.let { put("director", it) } })

    override fun detail(item: Item): Detail {
        val full = when {
            item.id.startsWith("it") -> runCatching {
                JSONObject(Net.get("https://itunes.apple.com/lookup?id=${item.id.removePrefix("it")}&entity=movie", 24 * Net.HOUR)).getJSONArray("results").objects().firstOrNull()?.let(::fromLookup)
            }.getOrNull()
            else -> runCatching { search(item.title).firstOrNull { it.title.equals(item.title, true) && it.id.startsWith("it") } }.getOrNull()?.let { m -> item.copy(extra = item.extra + m.extra, description = item.description ?: m.description) }
        }?.let { f -> f.copy(poster = f.poster ?: item.poster, backdrop = item.backdrop, description = f.description ?: item.description) } ?: item
        val trailer = full.extra["trailer"]?.let { Action.Play(listOf(it), listOf("${full.title} · Trailer"), artwork = full.poster, subtitle = "Official trailer") }
        val links = listOfNotNull(full.extra["store"]?.let { Action.Link(it, "Apple TV") },
            Action.Link("https://www.justwatch.com/us/search?q=${Net.enc(full.title)}", "Where to watch"))
        return Detail(full, trailer ?: links.first(), if (trailer != null) "Play trailer" else "Where to watch", null, links,
            listOfNotNull(full.genres.firstOrNull()?.let { "Genre" to it }, full.year?.let { "Year" to it.toString() }, full.meta.takeIf { it.isNotBlank() }?.let { "Runtime" to it },
                full.extra["rating"]?.let { "Rated" to it }, full.extra["director"]?.let { "Director" to it }))
    }

    override fun random(): Item? = chart(genres.values.random(), 50).randomOrNull()
}

/** TV from TVmaze (no key): what's on today, schedules, seasons and episodes, official sites. */
class Tv(private val ctx: Context) : Source, HasMode {
    override val mode = Mode.TV
    override val chips = listOf("All", "Drama", "Comedy", "Action", "Crime", "Science-Fiction", "Thriller", "Mystery", "Romance", "Family", "Fantasy", "Horror", "Anime", "Documentary", "Reality")

    private fun show(s: JSONObject, meta: String? = null): Item {
        val net = s.optJSONObject("network")?.optStringOrNull("name") ?: s.optJSONObject("webChannel")?.optStringOrNull("name")
        return Item(mode, s.getInt("id").toString(), s.optString("name"), s.optJSONObject("image")?.optStringOrNull("original"), null,
            s.optString("premiered").take(4).toIntOrNull(), s.optJSONObject("rating")?.optDouble("average")?.takeIf { !it.isNaN() }?.let { (it * 10).toInt() },
            s.optJSONArray("genres")?.strings().orEmpty(), meta ?: (s.optIntOrNull("averageRuntime")?.let { "$it min" } ?: ""), s.optStringOrNull("summary")?.let(AniList::clean),
            extra = buildMap { net?.let { put("network", it) }; put("weight", s.optInt("weight").toString()); s.optStringOrNull("officialSite")?.let { put("site", it) } })
    }

    private fun today(country: String?): List<Item> {
        val url = if (country == null) "https://api.tvmaze.com/schedule/web" else "https://api.tvmaze.com/schedule?country=$country"
        return JSONArray(Net.get(url, 2 * Net.HOUR)).objects().mapNotNull { e ->
            val s = e.optJSONObject("show") ?: e.optJSONObject("_embedded")?.optJSONObject("show") ?: return@mapNotNull null
            show(s, "S${e.optInt("season")} · E${e.optInt("number")}")
        }.filter { it.poster != null }.distinctBy { it.id }.sortedByDescending { it.extra["weight"]?.toIntOrNull() ?: 0 }
    }

    override fun home(chip: String?): Home {
        val g = chip?.takeIf { it != "All" }
        fun f(l: List<Item>) = if (g == null) l else l.filter { g in it.genres || (g == "Science-Fiction" && "Science-Fiction" in it.genres) }
        val got = Par.all(listOf({ today("US") }, { today(null) }, { today("GB") },
            { JSONArray(Net.get("https://api.tvmaze.com/shows?page=${(300..330).random()}", 24 * Net.HOUR)).objects().map { show(it) } }))
        val air = f(got[0] ?: throw java.io.IOException("TVmaze unavailable")); val web = f(got[1].orEmpty()); val gb = f(got[2].orEmpty())
        val popular = f(got[3].orEmpty().filter { it.poster != null }.sortedByDescending { it.extra["weight"]?.toIntOrNull() ?: 0 }.take(30))
        val seed = seedItems()
        return Home((web + air).sortedByDescending { it.extra["weight"]?.toIntOrNull() ?: 0 }.distinctBy { it.id }.take(20),
            listOfNotNull(Shelf("On The Air", air), Shelf("Streaming Today", web), Shelf("UK Tonight", gb),
                seed.takeIf { it.isNotEmpty() && g == null }?.let { Shelf("Coming Soon", it) }, Shelf("Discover", popular)).filter { it.items.isNotEmpty() })
    }

    private fun seedItems(): List<Item> = runCatching {
        JSONArray(ctx.assets.open("skeleton_movie_tv_seed.json").bufferedReader().readText()).objects().filter { it.optString("mode") == "tv" }.map {
            Item(mode, "tmdb${it.getInt("id")}", it.getString("title"), it.optStringOrNull("poster")?.let { p -> "https://image.tmdb.org/t/p/w500$p" },
                it.optStringOrNull("backdrop")?.let { p -> "https://image.tmdb.org/t/p/w1280$p" }, it.optString("date").take(4).toIntOrNull(), it.optIntOrNull("score"),
                emptyList(), "Coming soon", it.optStringOrNull("overview"))
        }
    }.getOrDefault(emptyList())

    override fun seed(): Home? = seedItems().takeIf { it.isNotEmpty() }?.let { Home(it, listOf(Shelf("Coming Soon", it))) }

    override fun search(q: String) = JSONArray(Net.get("https://api.tvmaze.com/search/shows?q=${Net.enc(q)}")).objects().mapNotNull { it.optJSONObject("show")?.let { s -> show(s) } }

    override fun detail(item: Item): Detail {
        val id = if (item.id.startsWith("tmdb")) search(item.title).firstOrNull()?.id ?: return Detail(item, Action.Link("https://www.justwatch.com/us/search?q=${Net.enc(item.title)}", "Where to watch"), "Where to watch")
                 else item.id
        val s = JSONObject(Net.get("https://api.tvmaze.com/shows/$id?embed[]=episodes&embed[]=nextepisode&embed[]=cast", 6 * Net.HOUR))
        val full = show(s).let { it.copy(backdrop = item.backdrop, description = it.description ?: item.description) }
        val emb = s.optJSONObject("_embedded")
        val eps = emb?.optJSONArray("episodes")?.objects().orEmpty()
        val seasons = eps.groupBy { it.optInt("season") }.toSortedMap(compareByDescending { it })
        val sections = seasons.entries.take(3).map { (n, list) ->
            Section("Season $n", list.map { e -> Row("E${e.optInt("number")} · ${e.optString("name")}", e.optStringOrNull("airdate"), e.optJSONObject("image")?.optStringOrNull("medium"),
                e.optStringOrNull("url")?.let { Action.Link(it, "TVmaze") }, e.optIntOrNull("runtime")?.let { "$it min" }) })
        }
        val cast = emb?.optJSONArray("cast")?.objects().orEmpty().take(12).map { c ->
            val p = c.optJSONObject("person"); Row(p?.optString("name").orEmpty(), c.optJSONObject("character")?.optString("name"), p?.optJSONObject("image")?.optStringOrNull("medium"))
        }
        val net = full.extra["network"]
        val links = listOfNotNull(full.extra["site"]?.let { Action.Link(it, net ?: "Official site") },
            s.optJSONObject("externals")?.optStringOrNull("imdb")?.let { Action.Link("https://www.imdb.com/title/$it/", "IMDb") },
            Action.Link("https://www.justwatch.com/us/search?q=${Net.enc(full.title)}", "Where to watch"))
        val next = emb?.optJSONObject("nextepisode")
        return Detail(full, links.first(), if (full.extra["site"] != null && net != null) "Watch on $net" else links.first().label, null, links,
            listOfNotNull(net?.let { "Network" to it }, s.optStringOrNull("status")?.let { "Status" to it }, full.year?.let { "Premiered" to it.toString() },
                "Seasons" to seasons.size.toString(), next?.let { "Next" to "S${it.optInt("season")}E${it.optInt("number")} · ${it.optString("airdate")}" }),
            sections + listOfNotNull(cast.takeIf { it.isNotEmpty() }?.let { Section("Cast", it) }))
    }

    override fun random(): Item? = runCatching { today("US").randomOrNull() }.getOrNull()

    override fun schedule(): List<Shelf> {
        val fmt = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.US)
        return (0 until 7).mapNotNull { d ->
            val c = java.util.Calendar.getInstance().apply { add(java.util.Calendar.DAY_OF_YEAR, d) }
            val items = runCatching { JSONArray(Net.get("https://api.tvmaze.com/schedule?country=US&date=${fmt.format(c.time)}", 6 * Net.HOUR)).objects()
                .mapNotNull { e -> e.optJSONObject("show")?.let { show(it, "${e.optString("airtime")} · S${e.optInt("season")}E${e.optInt("number")}") } }
                .filter { it.poster != null }.distinctBy { it.id }.sortedByDescending { it.extra["weight"]?.toIntOrNull() ?: 0 }.take(30) }.getOrDefault(emptyList())
            items.takeIf { it.isNotEmpty() }?.let { Shelf(AniList.dayLabel(c.timeInMillis / 1000), it) }
        }
    }

    override fun updates(saved: List<Item>): List<Row> = saved.filter { !it.id.startsWith("tmdb") }.take(20).mapNotNull { it ->
        runCatching {
            val n = JSONObject(Net.get("https://api.tvmaze.com/shows/${it.id}?embed=nextepisode", 3 * Net.HOUR)).optJSONObject("_embedded")?.optJSONObject("nextepisode") ?: return@mapNotNull null
            Row(it.title, "S${n.optInt("season")}E${n.optInt("number")} · ${n.optString("name")} · ${n.optString("airdate")}", it.poster, Action.Open(it))
        }.getOrNull()
    }
}
