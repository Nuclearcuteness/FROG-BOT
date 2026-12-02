package app.lumen.core

import org.junit.jupiter.api.Assumptions.assumeTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import java.io.ByteArrayOutputStream
import java.io.File
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

/** Drives the real libdvdnav bridge (host build) against the authored menu-test DVD. */
class DvdTest {
    private val iso = File(System.getProperty("lumen.samples") ?: "../../tests/samples", "dvd/menu_test.iso")
    private val lib = File(System.getProperty("lumen.dvdlib") ?: "native/linux-x86_64/liblumendvd.so")

    @BeforeEach fun need() {
        assumeTrue(iso.exists(), "run tests/make_dvd.py first")
        assumeTrue(lib.exists() && DvdNative.load(lib.absolutePath), "build dvd-native/build.sh host first")
    }

    private fun segment(s: DvdSession, g: Int = s.newSegment()): Pair<DvdSession.End, ByteArray> {
        val out = ByteArrayOutputStream()
        val end = s.pump(g, out)
        return end to out.toByteArray()
    }

    private fun ffprobe(bytes: ByteArray): String {
        val f = File.createTempFile("seg", ".mpg").apply { writeBytes(bytes); deleteOnExit() }
        val p = ProcessBuilder("ffprobe", "-v", "error", "-select_streams", "v:0", "-show_entries",
            "stream=codec_name,width,height", "-of", "csv=p=0", f.path).redirectErrorStream(true).start()
        return p.inputStream.bufferedReader().readText().trim().trimEnd(',')
    }

    @Test fun menuThenButtonsThenTitles() {
        val s = assertNotNull(DvdSession.open(iso.path))
        s.use {
            assertEquals(2, s.title.titles)
            val restarts = ArrayList<Int>()
            val titlesSeen = LinkedHashSet<Int>()
            s.onRestart = { restarts += it }
            s.onTitle = { titlesSeen += it.title }

            val (end, menuBytes) = segment(s)
            assertEquals(DvdSession.End.STILL, end)                      // menu segment ends on its still frame
            assertEquals("mpeg2video,720,480", ffprobe(menuBytes))
            assertEquals(listOf(DvdSession.Button(1, 160, 300, 340, 360), DvdSession.Button(2, 380, 300, 560, 360)), s.menu.buttons)
            assertEquals(1, s.menu.selected)
            assertTrue(s.still == Double.POSITIVE_INFINITY)

            assertTrue(s.select("right")); assertEquals(2, s.menu.selected)
            assertTrue(s.activate())                                     // → title 2
            assertEquals(listOf(s.gen), restarts)
            val (end2, t2) = segment(s, restarts.last())
            assertTrue(2 in titlesSeen, "title 2 played")
            assertEquals("mpeg2video,720,480", ffprobe(t2))
            // title 2 ends → post command returns to the menu: PTS reset cuts the segment cleanly
            assertEquals(DvdSession.End.PTS_RESET, end2)
            val (end3, _) = segment(s, restarts.last())
            assertEquals(DvdSession.End.STILL, end3)
            assertTrue(s.menu.inMenu)
        }
    }

    @Test fun titleTablesAndChapterJumps() {
        DvdSession.open(iso.path)!!.use { s ->
            val t = s.titles()
            assertEquals(2, t.size)
            assertEquals(6.0, t[0].second, 0.6); assertEquals(3, t[0].third)
            assertEquals(4.0, t[1].second, 0.6)
            val seen = ArrayList<DvdSession.Title>()
            s.onTitle = { seen += it }
            segment(s)                                                    // into the menu
            assertTrue(s.playTitle(1))
            assertTrue(s.nextChapter())                                   // jump to chapter 2 before reading
            segment(s, s.gen)
            val t1 = seen.first { it.title == 1 }
            assertEquals(3, t1.chapterStarts.size); assertEquals(0.0, t1.chapterStarts[0], 1e-9)
            assertEquals(2, t1.chapter, "next-chapter landed in chapter 2")
            assertTrue(s.playTitle(2))                                    // single-chapter title:
            val g = s.gen
            assertTrue(s.prevChapter(), "previous on chapter 1 restarts the title")
            assertTrue(s.gen > g)
        }
    }

    @Test fun staleGenerationNeverStealsSectors() {
        DvdSession.open(iso.path)!!.use { s ->
            val old = s.newSegment(); s.newSegment()
            assertEquals(DvdSession.End.SUPERSEDED, s.pump(old, ByteArrayOutputStream()))
        }
    }

    @Test fun opensFromAFileDescriptor() {
        java.io.FileInputStream(iso).use { fis ->
            val fd = java.io.FileDescriptor::class.java.getDeclaredField("fd").apply { isAccessible = true }.getInt(fis.fd)
            DvdSession.open(fd)!!.use { s ->                              // what Android's picker gives us: a raw fd
                assertEquals(2, s.title.titles)
                assertEquals(DvdSession.End.STILL, segment(s).first)
                assertEquals(2, s.menu.buttons.size)
            }
        }
    }
}
