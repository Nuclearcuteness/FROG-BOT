package app.lumen

import android.app.Application
import android.content.Context
import android.content.SharedPreferences
import app.lumen.core.AdBlock
import java.io.File
import java.security.MessageDigest

class LumenApp : Application() {
    lateinit var prefs: SharedPreferences; private set
    lateinit var adblock: AdBlock; private set

    override fun onCreate() {
        super.onCreate()
        prefs = getSharedPreferences("lumen", MODE_PRIVATE)
        val extra = File(filesDir, "adblock-hosts.txt").takeIf { it.isFile }?.readLines()?.filter { it.isNotBlank() && !it.startsWith("#") }.orEmpty()
        adblock = AdBlock(prefs.getBoolean("adblock", true), extra)
    }

    // ---- resume & recents --------------------------------------------------------
    private fun key(uri: String) = MessageDigest.getInstance("SHA-1").digest(uri.toByteArray()).joinToString("") { "%02x".format(it) }.take(16)

    fun resumePoint(uri: String): Double = prefs.getFloat("resume_${key(uri)}", 0f).toDouble()

    fun saveResume(uri: String, pos: Double, dur: Double) {
        val e = prefs.edit()
        if (dur > 60 && pos > 10 && pos < dur - 15) e.putFloat("resume_${key(uri)}", pos.toFloat()) else e.remove("resume_${key(uri)}")
        e.putFloat("progress_${key(uri)}", if (dur > 0) (pos / dur).toFloat() else 0f).apply()
    }

    fun progress(uri: String) = prefs.getFloat("progress_${key(uri)}", 0f)

    fun recents(): List<Pair<String, String>> = prefs.getString("recents", "").orEmpty().lines().filter { '\t' in it }.map { it.substringBefore('\t') to it.substringAfter('\t') }

    fun remember(uri: String, title: String) {
        val list = (listOf(uri to title) + recents().filter { it.first != uri }).take(30)
        prefs.edit().putString("recents", list.joinToString("\n") { "${it.first}\t${it.second.replace('\t', ' ').replace('\n', ' ')}" }).apply()
    }

    companion object {
        fun of(c: Context) = c.applicationContext as LumenApp
    }
}
