package app.lumen.core

import java.io.File
import java.io.RandomAccessFile
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.channels.FileChannel
import java.security.MessageDigest
import java.util.zip.Inflater
import java.util.zip.ZipFile

/**
 * Finds videos embedded inside other files: archive documents (DOCX/PPTX/
 * EPUB/ZIP, nested), PDFs (streams inflated, attachments included) and any
 * binary via signature carving, where every hit is measured by walking the
 * container's own structure.  Port of the desktop `lumen/embedded.py`.
 */
data class Embedded(
    val source: String,
    val where: String,
    val container: String,
    val path: String,            // file holding the bytes (source itself or an extracted cache file)
    val offset: Long = 0,
    val length: Long,
) {
    /** URL mpv can open for exactly these bytes (FFmpeg subfile protocol, zero-copy). */
    fun mpvUrl(): String {
        val whole = offset == 0L && length == File(path).length()
        return if (whole) path else "lavf://subfile,,start,$offset,end,${offset + length},,:$path"
    }
    val label: String get() = "$where · ${container.uppercase()} · ${"%.1f".format(length / 1e6)} MB"
}

object Carver {
    private val ASF_GUID = hex("3026B2758E66CF11A6D900AA0062CE6C")
    private val ASF_DATA = hex("3626B2758E66CF11A6D900AA0062CE6C")
    /** header partition pack key prefix (…0D 01 02 01 01 02): a real MXF starts with one */
    private val MXF_KEY = hex("060E2B34020501010D0102010102")
    /** ASF top-level objects that may follow the data object (Simple Index, Index, Media Object Index, Timecode Index) */
    private val ASF_TRAILERS = listOf("90080033B1E5CF1189F400A0C90349CB", "D329E2D6DA35D111903400A0C90349BE",
        "F803B1FEAD12644C840F2A1D2F7AD48C", "D03FB73C4A0C0348953DEDF7B6228F0C").map { hex(it) }
    private val IMAGE_BRANDS = setOf("heic", "heix", "mif1", "msf1", "avif", "avis", "jpx ", "crx ")
    val VIDEO_EXT = setOf("mp4", "m4v", "mov", "mkv", "webm", "avi", "wmv", "asf", "flv", "mpg", "mpeg", "ts",
        "m2ts", "mts", "vob", "ogv", "3gp", "3g2", "mxf", "dv")
    /** self-synchronising formats: every pack/page boundary is a valid start */
    private val STREAMLIKE = setOf("mpegps", "mpegts", "m2ts", "ogg", "mxf")
    private val SIGNATURES: List<Triple<ByteArray, Int, String>> = listOf(
        Triple("ftyp".toByteArray(), 4, "mp4"), Triple(hex("1A45DFA3"), 0, "matroska"),
        Triple("RIFF".toByteArray(), 0, "avi"), Triple(byteArrayOf(0x46, 0x4C, 0x56, 1), 0, "flv"),
        Triple(ASF_GUID, 0, "asf"), Triple("OggS".toByteArray(), 0, "ogg"),
        Triple(hex("000001BA"), 0, "mpegps"), Triple(MXF_KEY, 0, "mxf"), Triple(".RMF".toByteArray(), 0, "rm"),
    )

    fun hex(s: String) = ByteArray(s.length / 2) { s.substring(it * 2, it * 2 + 2).toInt(16).toByte() }

    /** Random-access byte view of a file or an in-memory buffer (files > 2 GB supported). */
    class Bytes private constructor(private val ch: FileChannel?, private val mem: ByteArray?) : AutoCloseable {
        val size: Long = ch?.size() ?: mem!!.size.toLong()
        private val win = ByteBuffer.allocate(1 shl 20)
        private var winStart = -1L
        private var winLen = 0

        operator fun get(p: Long): Int {
            if (mem != null) return mem[p.toInt()].toInt() and 0xFF
            if (p < winStart || p >= winStart + winLen) {
                win.clear(); winStart = p
                ch!!.read(win, p); winLen = win.position()
                if (winLen <= 0) throw IndexOutOfBoundsException()
            }
            return win.get((p - winStart).toInt()).toInt() and 0xFF
        }

        fun slice(p: Long, n: Int): ByteArray {
            val k = minOf(n.toLong(), size - p).coerceAtLeast(0).toInt()
            if (mem != null) return mem.copyOfRange(p.toInt(), p.toInt() + k)
            val bb = ByteBuffer.allocate(k); ch!!.read(bb, p); return bb.array().copyOf(bb.position())
        }

        fun be32(p: Long) = (get(p).toLong() shl 24) or (get(p + 1).toLong() shl 16) or (get(p + 2).toLong() shl 8) or get(p + 3).toLong()
        fun le32(p: Long) = (get(p + 3).toLong() shl 24) or (get(p + 2).toLong() shl 16) or (get(p + 1).toLong() shl 8) or get(p).toLong()
        fun le64(p: Long) = (le32(p + 4) shl 32) or le32(p)
        fun be64(p: Long) = (be32(p) shl 32) or be32(p + 4)
        fun be16(p: Long) = (get(p) shl 8) or get(p + 1)

        private fun load(p: Long) {
            win.clear(); winStart = p
            ch!!.read(win, p); winLen = maxOf(0, win.position())
        }

        /**
         * Next index of [sig] at or after [from].  Scans the cached 1 MB window's backing
         * array in place and reuses it across calls: no allocation per search (callers
         * search repeatedly, e.g. once per 0x47 byte when looking for MPEG-TS sync).
         */
        fun find(sig: ByteArray, from: Long, end: Long = size): Long {
            val first = sig[0]
            if (mem != null) {
                val lim = (end - sig.size).toInt()
                var i = from.toInt()
                while (i <= lim) {
                    if (mem[i] == first && matches(mem, i, sig)) return i.toLong()
                    i++
                }
                return -1
            }
            var p = from
            while (p <= end - sig.size) {
                if (p < winStart || p + sig.size > winStart + winLen) { load(p); if (winLen < sig.size) return -1 }
                val arr = win.array()
                val lim = minOf(winLen - sig.size.toLong(), end - sig.size - winStart).toInt()
                var i = (p - winStart).toInt()
                while (i <= lim) {
                    if (arr[i] == first && matches(arr, i, sig)) return winStart + i
                    i++
                }
                p = winStart + lim + 1                     // continue in the next window (overlap handled by reload at p)
            }
            return -1
        }

        private fun matches(a: ByteArray, i: Int, sig: ByteArray): Boolean {
            for (j in 1 until sig.size) if (a[i + j] != sig[j]) return false
            return true
        }

        override fun close() { ch?.close() }

        companion object {
            fun of(path: String) = Bytes(RandomAccessFile(path, "r").channel, null)
            fun of(data: ByteArray) = Bytes(null, data)
        }
    }

    fun sniff(b: ByteArray): String? {
        fun at(i: Int, s: String) = b.size >= i + s.length && String(b, i, s.length, Charsets.ISO_8859_1) == s
        fun atB(i: Int, s: ByteArray) = b.size >= i + s.size && (s.indices).all { b[i + it] == s[it] }
        return when {
            at(4, "ftyp") && b.size >= 12 && String(b, 8, 4, Charsets.ISO_8859_1) !in IMAGE_BRANDS -> "mp4"
            atB(0, hex("1A45DFA3")) -> "matroska"
            at(0, "RIFF") && (at(8, "AVI ") || at(8, "AVIX")) -> "avi"
            atB(0, byteArrayOf(0x46, 0x4C, 0x56, 1)) -> "flv"
            atB(0, ASF_GUID) -> "asf"
            at(0, "OggS") && String(b, 0, minOf(80, b.size), Charsets.ISO_8859_1).let { "theora" in it || "OVP80" in it } -> "ogg"
            b.size > 376 && b[0].toInt() == 0x47 && b[188].toInt() == 0x47 && b[376].toInt() == 0x47 -> "mpegts"
            b.size > 388 && b[4].toInt() == 0x47 && b[196].toInt() == 0x47 && b[388].toInt() == 0x47 -> "m2ts"
            atB(0, hex("000001BA")) -> "mpegps"
            atB(0, MXF_KEY) -> "mxf"
            at(0, ".RMF") -> "rm"
            else -> null
        }
    }

    private fun vint(m: Bytes, p: Long): Pair<Long, Int> {
        val first = m[p]
        var len = 1; var mask = 0x80
        while (len <= 8 && first and mask == 0) { mask = mask shr 1; len++ }
        require(len <= 8)
        var v = (first and (mask - 1)).toLong()
        for (i in 1 until len) v = (v shl 8) or m[p + i].toLong()
        return (if (v == (1L shl (7 * len)) - 1) -1L else v) to len
    }

    /** Length of the container starting at [off], or null if it isn't a valid one. */
    fun measure(m: Bytes, off: Long, kind: String, end: Long): Long? = try {
        when (kind) {
            "mp4" -> {
                var p = off; val seen = HashSet<String>()
                while (p + 8 <= end) {
                    var size = m.be32(p)
                    val typ = String(m.slice(p + 4, 4), Charsets.ISO_8859_1)
                    if (!Regex("[a-zA-Z0-9 ©]{4}").matches(typ)) break
                    if (size == 1L) size = m.be64(p + 8) else if (size == 0L) size = end - p
                    if (size < 8 || p + size > end) { if (typ == "mdat") { p = end; seen += typ }; break }
                    seen += typ; p += size
                }
                if ("ftyp" in seen && ("moov" in seen || "moof" in seen)) p - off else null
            }
            "matroska" -> {
                val (hs, hl) = vint(m, off + 4)
                val p = off + 4 + hl + hs
                if (m.be32(p) != 0x18538067L) null else {
                    val (ss, sl) = vint(m, p + 4)
                    if (ss < 0) end - off else minOf(end, p + 4 + sl + ss) - off
                }
            }
            "avi" -> {
                var p = off
                while (p + 12 <= end && String(m.slice(p, 4), Charsets.ISO_8859_1) == "RIFF" &&
                    String(m.slice(p + 8, 4), Charsets.ISO_8859_1).let { it == "AVI " || it == "AVIX" }) p += 8 + m.le32(p + 4)
                if (p > off) minOf(p, end) - off else null
            }
            "flv" -> {
                var p = off + m.be32(off + 5) + 4; var tags = 0
                while (p + 11 <= end && m[p] in setOf(8, 9, 18)) {
                    val size = (m[p + 1].toLong() shl 16) or (m[p + 2].toLong() shl 8) or m[p + 3].toLong()
                    val nxt = p + 11 + size + 4
                    if (nxt > end || m.be32(nxt - 4) != size + 11) break
                    p = nxt; tags++
                }
                if (tags > 0) p - off else null
            }
            "asf" -> {
                val p = off + m.le64(off + 16)
                if (!m.slice(p, 16).contentEquals(ASF_DATA)) null else {
                    var q = minOf(end, p + m.le64(p + 16))
                    while (q + 24 <= end) {                          // index objects after the data
                        val guid = m.slice(q, 16)
                        if (ASF_TRAILERS.none { it.contentEquals(guid) }) break
                        val sz = m.le64(q + 16)
                        if (sz < 24 || q + sz > end) break
                        q += sz
                    }
                    q - off
                }
            }
            "ogg" -> {
                var p = off; var video = false
                while (p + 27 <= end && String(m.slice(p, 4), Charsets.ISO_8859_1) == "OggS") {
                    val nseg = m[p + 26]
                    var body = 0L
                    for (i in 0 until nseg) body += m[p + 27 + i]
                    if (!video) String(m.slice(p, 120), Charsets.ISO_8859_1).let { if ("theora" in it || "OVP80" in it) video = true }
                    p += 27 + nseg + body
                }
                if (video) p - off else null
            }
            "mpegts", "m2ts" -> {
                val (pkt, sync) = if (kind == "mpegts") 188 to 0 else 192 to 4
                var p = off; var n = 0
                while (p + pkt <= end && m[p + sync] == 0x47) { p += pkt; n++ }
                if (n >= 64) p - off else null
            }
            "mpegps" -> {                                        // walk pack headers and PES packets
                var p = off; var packs = 0
                while (p + 6 <= end && m[p] == 0 && m[p + 1] == 0 && m[p + 2] == 1) {
                    val sid = m[p + 3]
                    if (sid == 0xB9) { p += 4; break }
                    if (sid == 0xBA) { p += if (m[p + 4] and 0xC0 == 0x40) 14 + (m[p + 13] and 7) else 12; packs++ }
                    else if (sid >= 0xBB) p += 6 + m.be16(p + 4)
                    else break
                }
                if (packs >= 2) minOf(p, end) - off else null
            }
            "mxf", "rm" -> end - off
            else -> null
        }
    } catch (e: IndexOutOfBoundsException) { null } catch (e: IllegalArgumentException) { null }

    private fun tsCandidates(m: Bytes, limit: Int): List<Pair<Long, String>> {
        val out = ArrayList<Pair<Long, String>>()
        var p = 0L
        val sync = byteArrayOf(0x47)
        while (out.size < limit) {
            p = m.find(sync, p)
            if (p < 0 || p + 188 * 8 > m.size) break
            if ((1..7).all { m[p + 188L * it] == 0x47 }) {
                out += p to "mpegts"
                p += 188 * 64
                while (p < m.size && m[p] == 0x47) p += 188
            } else p++
        }
        return out
    }

    /** (offset, length, container) of every structurally valid container. */
    fun carve(m: Bytes, limit: Int = 64): List<Triple<Long, Long, String>> {
        if (m.size < 64) return emptyList()
        val cands = ArrayList<Pair<Long, String>>()
        for ((sig, delta, kind) in SIGNATURES) {
            var p = 0L
            while (cands.size < limit * 8) {
                val i = m.find(sig, p)
                if (i < 0) break
                p = i + 1
                if (i - delta >= 0) cands += (i - delta) to kind
            }
        }
        cands += tsCandidates(m, limit)
        val hits = ArrayList<Triple<Long, Long, String>>()
        val covered = ArrayList<LongRange>()
        var wholeKind: String? = null
        for ((off, kind) in cands.sortedBy { it.first }) {
            if (covered.any { off in it }) continue
            if (wholeKind == kind && kind in STREAMLIKE) continue
            if (kind != "mpegts" && sniff(m.slice(off, 400)) != kind) continue
            val ln = measure(m, off, kind, m.size) ?: continue
            if (ln <= 1024) continue
            hits += Triple(off, ln, kind)
            if (off == 0L && ln >= m.size - 16) wholeKind = kind else covered += off until off + ln
            if (hits.size >= limit) break
        }
        return hits
    }

    private fun materialize(cacheDir: File, data: ByteArray, tag: String): File {
        cacheDir.mkdirs()
        val md = MessageDigest.getInstance("SHA-1").apply { update(data, 0, minOf(data.size, 1 shl 20)); update(data.size.toString().toByteArray()) }
        val name = md.digest().joinToString("") { "%02x".format(it) }.take(16) + "_" + tag.replace(Regex("[^\\w.]+"), "_").takeLast(60)
        return File(cacheDir, name).also { if (!it.exists()) it.writeBytes(data) }
    }

    private fun fromZip(path: String, cacheDir: File, prefix: String = ""): List<Embedded> {
        val out = ArrayList<Embedded>()
        val offsets by lazy { localHeaderOffsets(path) }
        ZipFile(path).use { z ->
            for (e in z.entries()) {
                if (e.isDirectory || e.size in 0..1023) continue
                val ext = e.name.substringAfterLast('.', "").lowercase()
                val head = z.getInputStream(e).use { it.readNBytes(512) }
                val kind = sniff(head)
                if (kind == null && ext !in VIDEO_EXT) {
                    if (head.size >= 4 && head[0] == 'P'.code.toByte() && head[1] == 'K'.code.toByte() && e.size < (2L shl 30)) {
                        val inner = materialize(cacheDir, z.getInputStream(e).use { it.readBytes() }, e.name.substringAfterLast('/'))
                        out += fromZip(inner.path, cacheDir, "$prefix${e.name} ▸ ").map { it.copy(source = path) }
                    }
                    continue
                }
                if (e.method == java.util.zip.ZipEntry.STORED) {                    // play in place, zero copy
                    val lho = offsets[e.name] ?: continue
                    RandomAccessFile(path, "r").use { raf ->
                        val hdr = ByteArray(30)
                        raf.seek(lho); raf.readFully(hdr)
                        val bb = ByteBuffer.wrap(hdr).order(ByteOrder.LITTLE_ENDIAN)
                        val n = bb.getShort(26).toInt() and 0xFFFF; val x = bb.getShort(28).toInt() and 0xFFFF
                        out += Embedded(path, prefix + e.name, kind ?: ext, path, lho + 30 + n + x, e.size)
                    }
                } else {
                    val f = materialize(cacheDir, z.getInputStream(e).use { it.readBytes() }, e.name.substringAfterLast('/'))
                    out += Embedded(path, prefix + e.name, kind ?: ext, f.path, 0, f.length())
                }
            }
        }
        return out
    }

    /** java.util.zip hides local header offsets; read them all once from the central directory. */
    private fun localHeaderOffsets(path: String): Map<String, Long> {
        val out = HashMap<String, Long>()
        Bytes.of(path).use { m ->
            val eocd = run {
                var p = m.size - 22
                while (p >= maxOf(0, m.size - 65557)) { if (m.le32(p) == 0x06054b50L) return@run p; p-- }
                error("no EOCD")
            }
            var p = m.le32(eocd + 16)
            val count = (m[eocd + 10] or (m[eocd + 11] shl 8))
            repeat(count) {
                val nameLen = m[p + 28] or (m[p + 29] shl 8)
                val extra = m[p + 30] or (m[p + 31] shl 8)
                val comment = m[p + 32] or (m[p + 33] shl 8)
                out[String(m.slice(p + 46, nameLen), Charsets.UTF_8)] = m.le32(p + 42)
                p += 46 + nameLen + extra + comment
            }
        }
        return out
    }

    private val PDF_STREAM = Regex("(\\d+)\\s+(\\d+)\\s+obj\\s*<<(.*?)>>\\s*stream\\r?\\n", RegexOption.DOT_MATCHES_ALL)

    private fun fromPdf(path: String, cacheDir: File): List<Embedded> {
        val data = File(path).readBytes()
        val text = String(data, Charsets.ISO_8859_1)
        val out = ArrayList<Embedded>()
        for (m in PDF_STREAM.findAll(text)) {
            val obj = m.groupValues[1]; val dict = m.groupValues[3]
            val start = m.range.last + 1
            val len = Regex("/Length\\s+(\\d+)(?!\\s+\\d+\\s+R)").find(dict)?.groupValues?.get(1)?.toIntOrNull()
            val stop = len?.let { start + it } ?: text.indexOf("endstream", start)
            if (stop <= start || stop > data.size) continue
            var raw = data.copyOfRange(start, stop)
            if ("/FlateDecode" in dict) raw = runCatching { inflate(raw) }.getOrNull() ?: continue
            else if ("/Filter" in dict) continue                     // DCT/JBIG2: images
            val kind = sniff(raw.copyOf(minOf(512, raw.size)))
            val isFile = "/EmbeddedFile" in dict
            if (kind != null || (isFile && raw.size > 4096)) {
                val f = materialize(cacheDir, raw, "pdf_obj$obj")
                out += Embedded(path, "PDF object $obj" + if (isFile) " (attached file)" else "", kind ?: "file", f.path, 0, f.length())
            } else if (raw.size > (1 shl 16)) {
                Bytes.of(raw).use { b ->
                    for ((off, n, k) in carve(b, 8)) {
                        val f = materialize(cacheDir, raw.copyOfRange(off.toInt(), (off + n).toInt()), "pdf_obj${obj}_${off.toString(16)}")
                        out += Embedded(path, "PDF object $obj @ 0x${off.toString(16)}", k, f.path, 0, f.length())
                    }
                }
            }
        }
        return out
    }

    private fun inflate(b: ByteArray): ByteArray {
        val inf = Inflater()
        inf.setInput(b)
        val out = java.io.ByteArrayOutputStream(b.size * 3)
        val buf = ByteArray(1 shl 16)
        while (!inf.finished()) {
            val n = inf.inflate(buf)
            if (n == 0 && (inf.needsInput() || inf.needsDictionary())) break
            out.write(buf, 0, n)
        }
        inf.end()
        return out.toByteArray()
    }

    /** True when the file starts with a known container signature. */
    fun startsWithContainer(path: String): Boolean = Bytes.of(path).use { sniff(it.slice(0, 1024)) != null }

    /** Every embedded video candidate in [path], structure-validated, largest first. */
    fun scan(path: String, cacheDir: File): List<Embedded> {
        val found = ArrayList<Embedded>()
        val head = Bytes.of(path).use { it.slice(0, 1024) }
        val own = sniff(head)
        if (head.size >= 4 && head[0] == 'P'.code.toByte() && head[1] == 'K'.code.toByte())
            runCatching { found += fromZip(path, cacheDir) }
        if (String(head, 0, minOf(5, head.size), Charsets.ISO_8859_1) == "%PDF-") found += fromPdf(path, cacheDir)
        val known = found.map { it.path to it.offset }.toSet()
        Bytes.of(path).use { m ->
            for ((off, ln, kind) in carve(m)) {
                if (off == 0L && own == kind) continue                 // that's the file itself
                if (found.any { it.path == path && off >= it.offset && off < it.offset + it.length }) continue
                if ((path to off) !in known) found += Embedded(path, "offset 0x${off.toString(16)}", kind, path, off, ln)
            }
        }
        // the same bytes can surface twice (uncompressed PDF stream also carved): keep first sighting
        val seen = HashSet<String>()
        return found.filter { e ->
            val head64 = Bytes.of(e.path).use { it.slice(e.offset, 1 shl 16) }
            seen.add(MessageDigest.getInstance("SHA-1").digest(head64).joinToString("") { "%02x".format(it) } + ":" + e.length)
        }.sortedByDescending { it.length }
    }
}
