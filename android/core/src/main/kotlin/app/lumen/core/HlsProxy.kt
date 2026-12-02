package app.lumen.core

import java.io.BufferedOutputStream
import java.net.HttpURLConnection
import java.net.InetAddress
import java.net.ServerSocket
import java.net.Socket
import java.net.URL
import java.net.URLDecoder
import java.util.Base64
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.Executors

/**
 * Local HLS playlist proxy that strips ad breaks.  Only playlists pass through
 * it (they're tiny); segments are rewritten to absolute origin URLs, so media
 * bytes go straight from the server to the decoder.  Live playlists are
 * re-filtered on every reload.  Plain sockets: works on Android and the JVM.
 */
class HlsProxy(private val ab: AdBlock, private val fetch: (String, Map<String, String>) -> Pair<String, String> = ::httpText) : AutoCloseable {
    private val server = ServerSocket(0, 50, InetAddress.getByName("127.0.0.1"))
    val port: Int get() = server.localPort
    private val pool = Executors.newCachedThreadPool { r -> Thread(r, "lumen-hls").apply { isDaemon = true } }
    private val seq = ConcurrentHashMap<String, SeqMap>()
    private val seenRemoved = ConcurrentHashMap.newKeySet<String>()
    @Volatile var removed = 0; private set
    @Volatile var removedSecs = 0.0; private set
    var onRemoved: (Int, Double) -> Unit = { _, _ -> }

    init {
        pool.execute {
            while (!server.isClosed) {
                val s = runCatching { server.accept() }.getOrNull() ?: break
                pool.execute { serve(s) }
            }
        }
    }

    fun wrap(url: String, headers: Map<String, String> = emptyMap()): String {
        val enc = Base64.getUrlEncoder().withoutPadding()
        val h = if (headers.isEmpty()) "" else "&h=" + enc.encodeToString(headers.entries.joinToString("\n") { "${it.key}: ${it.value}" }.toByteArray())
        return "http://127.0.0.1:$port/p.m3u8?u=" + enc.encodeToString(url.toByteArray()) + h
    }

    private fun serve(s: Socket) = s.use { sock ->
        sock.soTimeout = 20000
        val input = sock.getInputStream().bufferedReader(Charsets.ISO_8859_1)
        val reqLine = input.readLine() ?: return
        while (true) { val l = input.readLine() ?: break; if (l.isEmpty()) break }
        val out = BufferedOutputStream(sock.getOutputStream())
        val target = reqLine.split(' ').getOrNull(1).orEmpty()
        val q = target.substringAfter('?', "").split('&').mapNotNull { kv ->
            kv.split('=', limit = 2).takeIf { it.size == 2 }?.let { it[0] to URLDecoder.decode(it[1], "UTF-8") }
        }.toMap()
        val (code, body) = try {
            val dec = Base64.getUrlDecoder()
            val url = String(dec.decode(q["u"] ?: error("no url")))
            val headers = q["h"]?.let { String(dec.decode(it)) }?.lines()?.mapNotNull { l ->
                l.split(": ", limit = 2).takeIf { it.size == 2 }?.let { it[0] to it[1] } }?.toMap() ?: emptyMap()
            200 to playlist(url, headers)
        } catch (e: Exception) { 502 to (e.message ?: "upstream error") }
        val bytes = body.toByteArray()
        out.write(("HTTP/1.1 $code ${if (code == 200) "OK" else "Bad Gateway"}\r\n" +
            "Content-Type: application/vnd.apple.mpegurl\r\nCache-Control: no-cache\r\n" +
            "Content-Length: ${bytes.size}\r\nConnection: close\r\n\r\n").toByteArray())
        out.write(bytes); out.flush()
    }

    fun playlist(url: String, headers: Map<String, String>): String {
        val (finalUrl, text) = fetch(url, headers)
        require(text.trimStart().startsWith("#EXTM3U")) { "not an HLS playlist" }
        val r = Hls.filter(text, finalUrl, ab, seq.getOrPut(url) { SeqMap() }) { wrap(it, headers) }
        val fresh = r.removedUrls.zip(r.removedDurs).filter { seenRemoved.add(it.first) }   // live: count each ad once
        if (fresh.isNotEmpty()) {
            removed += fresh.size; removedSecs += fresh.sumOf { it.second }
            onRemoved(fresh.size, fresh.sumOf { it.second })
        }
        return r.text
    }

    override fun close() { runCatching { server.close() }; pool.shutdownNow() }

    companion object {
        fun httpText(url: String, headers: Map<String, String>): Pair<String, String> {
            val c = URL(url).openConnection() as HttpURLConnection
            c.connectTimeout = 15000; c.readTimeout = 15000
            c.setRequestProperty("User-Agent", Scraper.UA)
            headers.forEach { (k, v) -> c.setRequestProperty(k, v) }
            try { return c.url.toString() to c.inputStream.bufferedReader().readText() } finally { c.disconnect() }
        }
    }
}

/**
 * Downloads a stream's original bytes, ad-free: picks the highest-bandwidth
 * HLS variant, strips ad segments and concatenates the untouched media
 * segments (MPEG-TS → .ts, fMP4 with EXT-X-MAP → .mp4).  Plain media URLs are
 * copied as served.  Nothing is decoded or re-encoded.
 */
class RawDownloader(private val ab: AdBlock, private val open: (String, Map<String, String>) -> java.io.InputStream = ::httpStream) {
    data class Progress(val done: Int, val total: Int, val bytes: Long)

    fun download(url: String, out: java.io.OutputStream, headers: Map<String, String> = emptyMap(),
                 cancelled: () -> Boolean = { false }, progress: (Progress) -> Unit = {}): String {
        val head = open(url, headers).use { it.readNBytes(1 shl 16) }
        val text = String(head, Charsets.UTF_8)
        if (!text.trimStart().startsWith("#EXTM3U")) {                         // plain media: copy as served
            var n = 0L
            open(url, headers).use { i -> val buf = ByteArray(1 shl 16); while (!cancelled()) { val k = i.read(buf); if (k < 0) break; out.write(buf, 0, k); n += k; progress(Progress(0, 0, n)) } }
            return "as-served"
        }
        var media = open(url, headers).use { it.readBytes().toString(Charsets.UTF_8) }
        var base = url
        if ("#EXT-X-STREAM-INF" in media) {                                    // master → best variant
            val lines = media.lines()
            val best = lines.indices.filter { lines[it].startsWith("#EXT-X-STREAM-INF") }.maxByOrNull { i ->
                Regex("BANDWIDTH=(\\d+)").find(lines[i])?.groupValues?.get(1)?.toLong() ?: 0
            } ?: error("empty master playlist")
            base = Hls.resolve(url, lines.drop(best + 1).first { it.isNotBlank() && !it.startsWith("#") }.trim())
            media = open(base, headers).use { it.readBytes().toString(Charsets.UTF_8) }
        }
        require("METHOD=AES" !in media && "METHOD=SAMPLE-AES" !in media) { "encrypted stream: refusing to save" }
        val clean = Hls.filter(media, base, ab).text.lines()
        val init = Regex("#EXT-X-MAP:URI=\"([^\"]+)\"").find(clean.joinToString("\n"))?.groupValues?.get(1)
        val segs = clean.filter { it.isNotBlank() && !it.startsWith("#") }
        var bytes = 0L
        if (init != null) open(init, headers).use { bytes += it.copyTo(out) }
        for ((i, s) in segs.withIndex()) {
            if (cancelled()) break
            open(s, headers).use { bytes += it.copyTo(out) }
            progress(Progress(i + 1, segs.size, bytes))
        }
        return if (init != null) "mp4" else "ts"
    }

    companion object {
        fun httpStream(url: String, headers: Map<String, String>): java.io.InputStream {
            val c = URL(url).openConnection() as HttpURLConnection
            c.connectTimeout = 15000; c.readTimeout = 30000
            c.setRequestProperty("User-Agent", Scraper.UA); headers.forEach { (k, v) -> c.setRequestProperty(k, v) }
            return c.inputStream
        }
    }
}

/** Byte-exact copy of an embedded video out of its host file. */
fun Embedded.copyTo(out: java.io.OutputStream) {
    java.io.RandomAccessFile(path, "r").use { f ->
        f.seek(offset); var left = length; val buf = ByteArray(1 shl 20)
        while (left > 0) { val n = f.read(buf, 0, minOf(buf.size.toLong(), left).toInt()); if (n < 0) break; out.write(buf, 0, n); left -= n }
    }
}
