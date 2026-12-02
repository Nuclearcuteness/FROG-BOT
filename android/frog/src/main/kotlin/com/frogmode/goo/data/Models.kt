package com.frogmode.goo.data

import com.frogmode.goo.Mode
import org.json.JSONArray
import org.json.JSONObject

/** One title / channel / album / book. Everything a card or a detail page needs to start drawing. */
data class Item(
    val mode: Mode, val id: String, val title: String,
    val poster: String? = null, val backdrop: String? = null,
    val year: Int? = null, val score: Int? = null, val genres: List<String> = emptyList(),
    val meta: String = "", val description: String? = null, val color: Int? = null,
    val extra: Map<String, String> = emptyMap(),
) {
    val key get() = "${mode.name}:$id"

    /** "Action · 2026 · 24 min · ★ 78%" */
    fun metaLine(): String = listOfNotNull(genres.firstOrNull(), year?.toString(), meta.takeIf { it.isNotBlank() }, score?.let { "★ $it%" }).joinToString("  ·  ")

    fun toJson(): JSONObject = JSONObject().apply {
        put("mode", mode.name); put("id", id); put("title", title); put("poster", poster); put("backdrop", backdrop)
        put("year", year); put("score", score); put("genres", JSONArray(genres)); put("meta", meta); put("description", description); put("color", color)
        put("extra", JSONObject(extra as Map<*, *>))
    }

    companion object {
        fun fromJson(o: JSONObject) = Item(
            Mode.valueOf(o.getString("mode")), o.getString("id"), o.getString("title"),
            o.optStringOrNull("poster"), o.optStringOrNull("backdrop"),
            o.optIntOrNull("year"), o.optIntOrNull("score"),
            o.optJSONArray("genres")?.let { a -> (0 until a.length()).map { a.getString(it) } }.orEmpty(),
            o.optString("meta"), o.optStringOrNull("description"), o.optIntOrNull("color"),
            o.optJSONObject("extra")?.let { e -> e.keys().asSequence().associateWith { e.getString(it) } }.orEmpty())
    }
}

fun JSONObject.optStringOrNull(k: String): String? = if (isNull(k) || !has(k)) null else optString(k).takeIf { it.isNotBlank() }
fun JSONObject.optIntOrNull(k: String): Int? = if (isNull(k) || !has(k)) null else optInt(k, Int.MIN_VALUE).takeIf { it != Int.MIN_VALUE }
fun JSONArray.objects(): List<JSONObject> = (0 until length()).mapNotNull { optJSONObject(it) }
fun JSONArray.strings(): List<String> = (0 until length()).mapNotNull { optString(it).takeIf { s -> s.isNotBlank() } }

/** What tapping something does. */
sealed class Action {
    /** Play in Lumen: one stream or a playlist that advances by itself. */
    data class Play(val urls: List<String>, val titles: List<String>, val index: Int = 0, val headers: Map<String, String> = emptyMap(),
                    val artwork: String? = null, val subtitle: String? = null) : Action()
    /** Open an official page (streaming service, publisher, artist page). */
    data class Link(val url: String, val label: String) : Action()
    /** Open another title inside FrogMode. */
    data class Open(val item: Item) : Action()
}

data class Row(val title: String, val subtitle: String? = null, val image: String? = null, val action: Action? = null,
               val trailing: String? = null, val download: Pair<String, String>? = null)

data class Section(val title: String, val rows: List<Row> = emptyList(), val items: List<Item> = emptyList())

data class Shelf(val title: String, val items: List<Item>, val key: String = title)

data class Home(val hero: List<Item>, val shelves: List<Shelf>)

data class Detail(
    val item: Item,
    val primary: Action? = null, val primaryLabel: String = "Play",
    val trailer: Action? = null,
    val links: List<Action.Link> = emptyList(),
    val facts: List<Pair<String, String>> = emptyList(),
    val sections: List<Section> = emptyList(),
)

/** One mode's catalogue. Every call may block (network): call off the main thread. */
interface Source {
    val chips: List<String>
    fun home(chip: String?): Home
    fun search(q: String): List<Item>
    fun detail(item: Item): Detail
    fun random(): Item?
    /** Calendar sheet: upcoming releases, grouped. Empty = no calendar for this mode. */
    fun schedule(): List<Shelf> = emptyList()
    /** Bell sheet: what's new for the titles you saved. */
    fun updates(saved: List<Item>): List<Row> = emptyList()
    /** Offline first paint. */
    fun seed(): Home? = null
}
