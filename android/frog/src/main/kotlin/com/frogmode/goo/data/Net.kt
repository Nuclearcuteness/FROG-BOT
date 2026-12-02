package com.frogmode.goo.data

import java.io.File
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL
import java.security.MessageDigest

/**
 * Small HTTP client with an on-disk cache: a fresh copy is reused, a stale copy is
 * served when the network is down (so every mode opens instantly and works offline
 * with what it has seen), and big catalogues are streamed to a file instead of memory.
 */
object Net {
    lateinit var cacheDir: File
    const val UA = "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0 Mobile Safari/537.36"
    const val HOUR = 3_600_000L

    private fun key(s: String) = MessageDigest.getInstance("SHA-1").digest(s.toByteArray()).joinToString("") { "%02x".format(it) }
    private fun dir() = File(cacheDir, "net").apply { mkdirs() }

    fun get(url: String, ttl: Long = HOUR, headers: Map<String, String> = emptyMap()): String = cached(url, ttl) { fetch(url, null, null, headers) }

    fun post(url: String, body: String, ttl: Long = HOUR, type: String = "application/json"): String =
        cached(url + "\n" + body, ttl) { fetch(url, body, type, emptyMap()) }

    /** A large response saved to disk (streamed parse later). */
    fun file(url: String, ttl: Long = 24 * HOUR): File {
        val f = File(dir(), key(url) + ".bin")
        if (f.isFile && System.currentTimeMillis() - f.lastModified() < ttl) return f
        return try {
            val tmp = File(f.path + ".part")
            open(url, null, null, emptyMap()).let { c -> c.inputStream.use { i -> tmp.outputStream().use { i.copyTo(it, 64 * 1024) } }; c.disconnect() }
            if (!tmp.renameTo(f)) { f.delete(); tmp.renameTo(f) }
            f
        } catch (e: IOException) { if (f.isFile) f else throw e }
    }

    private inline fun cached(k: String, ttl: Long, load: () -> String): String {
        val f = File(dir(), key(k))
        if (f.isFile && System.currentTimeMillis() - f.lastModified() < ttl) return f.readText()
        return try { load().also { runCatching { f.writeText(it) } } } catch (e: IOException) { if (f.isFile) f.readText() else throw e }
    }

    private fun open(url: String, body: String?, type: String?, headers: Map<String, String>): HttpURLConnection {
        var u = url
        repeat(5) {
            val c = URL(u).openConnection() as HttpURLConnection
            c.connectTimeout = 10_000; c.readTimeout = 20_000; c.instanceFollowRedirects = false
            c.setRequestProperty("User-Agent", UA); c.setRequestProperty("Accept-Encoding", "identity")
            headers.forEach { (k, v) -> c.setRequestProperty(k, v) }
            if (body != null) { c.requestMethod = "POST"; c.doOutput = true; c.setRequestProperty("Content-Type", type); c.setRequestProperty("Accept", "application/json"); c.outputStream.use { it.write(body.toByteArray()) } }
            val code = c.responseCode
            if (code in 300..399) { u = URL(URL(u), c.getHeaderField("Location")).toString(); c.disconnect(); return@repeat }
            if (code == 429 || code == 503) {                                   // rate limited: wait as asked (briefly) and try again
                val wait = (c.getHeaderField("Retry-After")?.toLongOrNull() ?: 2L).coerceIn(1L, 4L)
                c.disconnect(); Thread.sleep(wait * 1000); return@repeat
            }
            if (code !in 200..299) { c.disconnect(); throw IOException("HTTP $code for $u") }
            return c
        }
        throw IOException("too many redirects: $url")
    }

    private fun fetch(url: String, body: String?, type: String?, headers: Map<String, String>): String {
        val c = open(url, body, type, headers)
        return try { c.inputStream.bufferedReader().readText() } finally { c.disconnect() }
    }

    fun enc(s: String): String = java.net.URLEncoder.encode(s, "UTF-8")

    /** Total size of the cache (settings shows it). */
    fun cacheBytes(): Long = dir().listFiles()?.sumOf { it.length() } ?: 0L
    fun clearCache() { dir().listFiles()?.forEach { it.delete() } }
}

/** Run independent requests at the same time (a home screen needs several); a slow one can't hold the rest. */
object Par {
    private val pool = java.util.concurrent.Executors.newFixedThreadPool(8) { r -> Thread(r, "frog-net").apply { isDaemon = true } }
    fun <T> all(tasks: List<() -> T>, timeoutMs: Long = 15_000): List<T?> {
        val futures = tasks.map { t -> pool.submit(java.util.concurrent.Callable { t() }) }
        val end = System.currentTimeMillis() + timeoutMs
        return futures.map { f -> runCatching { f.get((end - System.currentTimeMillis()).coerceAtLeast(1), java.util.concurrent.TimeUnit.MILLISECONDS) }.getOrNull().also { if (!f.isDone) f.cancel(true) } }
    }
}
