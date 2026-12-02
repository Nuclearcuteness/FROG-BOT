package com.frogmode.goo

import org.junit.Assume.assumeTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/** Hits the real services (only with -Dfrog.net=1): checks every catalogue parses end to end. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], application = FrogApp::class)
class SourcesNetTest {
    @Test fun everyModeLoads() {
        assumeTrue(System.getProperty("frog.net") == "1")
        val app = org.robolectric.RuntimeEnvironment.getApplication() as FrogApp
        for (m in Mode.entries) {
            val t0 = System.currentTimeMillis()
            val s = app.source(m)
            val h = runCatching { s.home(null) }.onFailure { println("$m HOME FAILED: $it") }.getOrNull() ?: continue
            println("$m home: hero=${h.hero.size} shelves=${h.shelves.map { "${it.title}(${it.items.size})" }} in ${System.currentTimeMillis() - t0} ms")
            h.hero.firstOrNull()?.let { println("   first: ${it.title} | ${it.metaLine()} | poster=${it.poster}") }
            val first = h.hero.firstOrNull() ?: h.shelves.firstOrNull()?.items?.firstOrNull() ?: continue
            runCatching { s.detail(first) }.onSuccess { d -> println("   detail: ${d.item.title} primary=${d.primaryLabel} ${(d.primary as? com.frogmode.goo.data.Action.Play)?.urls?.size ?: (d.primary as? com.frogmode.goo.data.Action.Link)?.url} links=${d.links.map { it.label }} sections=${d.sections.map { "${it.title}(${it.rows.size + it.items.size})" }} facts=${d.facts}") }
                .onFailure { println("   DETAIL FAILED: $it") }
            val q = when (m) { Mode.ANIME -> "frieren"; Mode.MANGA -> "one piece"; Mode.MOVIES -> "dune"; Mode.TV -> "severance"; Mode.LIVE -> "news"; Mode.MUSIC -> "grateful dead"; Mode.AUDIOBOOKS -> "sherlock"; Mode.VAULT -> "x" }
            runCatching { s.search(q) }.onSuccess { println("   search '$q': ${it.size} → ${it.take(3).map { r -> r.title }}") }.onFailure { println("   SEARCH FAILED: $it") }
            runCatching { s.random() }.onSuccess { println("   random: ${it?.title}") }.onFailure { println("   RANDOM FAILED: $it") }
            if (m.calendar) runCatching { s.schedule() }.onSuccess { println("   schedule: ${it.map { "${it.title}(${it.items.size})" }}") }.onFailure { println("   SCHEDULE FAILED: $it") }
            println("   chips: ${s.chips.take(8)}")
        }
    }
}
