package com.frogmode.goo

import android.graphics.Color

/**
 * FrogMode's seven worlds.  Each has its own frog and its own goo colour; switching
 * mode re-tints the whole app (goo, pond, chips, dock) live.
 */
enum class Mode(val label: String, val eyebrow: String, val color: Int, val logo: Int, val calendar: Boolean) {
    ANIME("Anime", "ANIME", 0xFF4ADE80.toInt(), R.drawable.logo_1, true),
    MANGA("Manga", "MANGA", 0xFF9B6BFF.toInt(), R.drawable.logo_2, true),
    MOVIES("Movies", "MOVIES", 0xFFFF4D5A.toInt(), R.drawable.logo_3, false),
    TV("TV", "TV", 0xFF3B9BFF.toInt(), R.drawable.logo_4, true),
    LIVE("Live TV", "LIVE NOW", 0xFFFFD23F.toInt(), R.drawable.logo_5, false),
    /** The black frog: an empty world for your own sources, always white goo on black. */
    VAULT("Vault", "VAULT", 0xFFF2F4F3.toInt(), R.drawable.logo_6, false),
    MUSIC("Music", "MUSIC", 0xFFFF6FD8.toInt(), R.drawable.logo_7, false),
    AUDIOBOOKS("Audiobooks", "AUDIOBOOKS", 0xFFFF8A2B.toInt(), R.drawable.logo_8, false);

    private val hsv = FloatArray(3).also { Color.colorToHSV(color, it) }
    val hue get() = hsv[0]
    /** Wheel radius that reproduces this colour's saturation in the goo palette. */
    val sat get() = ((hsv[1] - .1f) / .9f).coerceIn(0f, 1f)
    /** Ink that reads on this mode's solid goo. */
    val ink: Int get() = if (this == LIVE || this == ANIME) 0xFF0B1A10.toInt() else 0xFF120812.toInt()
}
