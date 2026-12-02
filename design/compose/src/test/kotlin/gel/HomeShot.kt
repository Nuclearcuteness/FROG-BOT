package gel

import android.graphics.Bitmap
import androidx.activity.ComponentActivity
import androidx.compose.runtime.*
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.input.InputMode
import androidx.compose.ui.input.InputModeManager
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalInputModeManager
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.io.File

@RunWith(RobolectricTestRunner::class)
class HomeShot {
    @get:Rule val rule = createAndroidComposeRule<ComponentActivity>()
    private val out = File(System.getProperty("out")).apply { mkdirs() }
    private lateinit var modes: InputModeManager
    private lateinit var focus: FocusManager

    private fun save(n: String) {
        rule.mainClock.advanceTimeBy(400); rule.waitForIdle()
        val v = rule.activity.window.decorView
        val b = Bitmap.createBitmap(v.width, v.height, Bitmap.Config.ARGB_8888); v.draw(android.graphics.Canvas(b))
        File(out, "$n.png").outputStream().use { b.compress(Bitmap.CompressFormat.PNG, 100, it) }
    }

    private fun show(tv: Boolean, initial: Brush?, reduced: Boolean = false): MutableState<Brush?> {
        val art = mutableStateOf(initial)
        rule.setContent {
            modes = LocalInputModeManager.current; focus = LocalFocusManager.current
            HomeSlice(art.value, tv, reducedEffects = reduced)
        }
        return art
    }

    @Test @Config(sdk = [35], qualifiers = "w412dp-h915dp-xxhdpi")
    fun phone() {
        val art = show(false, SampleArt.Bright)
        save("phone-bright")
        art.value = SampleArt.Dark; save("phone-dark")
        art.value = SampleArt.Green; save("phone-green")
        art.value = null; save("phone-missing")
        // nav: tapping Manga moves the selection, and the pill glides there
        rule.onNodeWithContentDescription("Manga").performClick().assertIsSelected()
        rule.onNodeWithContentDescription("Home").assertIsNotSelected()
        save("phone-nav-manga")
    }

    @Test @Config(sdk = [35], qualifiers = "w960dp-h540dp-land-television-xhdpi")
    fun tv() {
        show(true, SampleArt.Bright)
        rule.runOnIdle { modes.requestInputMode(InputMode.Keyboard) }
        rule.onNodeWithTag("resume").requestFocus().assertIsFocused()
        save("tv-resume-focus")
        // D-pad path: Right -> My list, Down -> first shelf card, Right -> next card, Up -> back to the hero
        rule.runOnIdle { focus.moveFocus(FocusDirection.Right) }; rule.onNodeWithTag("mylist").assertIsFocused()
        rule.runOnIdle { focus.moveFocus(FocusDirection.Down) }; rule.onNodeWithTag("card0").assertIsFocused()
        rule.runOnIdle { focus.moveFocus(FocusDirection.Right) }; rule.onNodeWithTag("card1").assertIsFocused()
        save("tv-card-focus")
        rule.runOnIdle { focus.moveFocus(FocusDirection.Up) }
        rule.onNode((hasTestTag("resume") or hasTestTag("mylist")) and isFocused()).assertExists()
        rule.runOnIdle { focus.moveFocus(FocusDirection.Up) }
        rule.onNode(hasAnyAncestor(hasTestTag("nav")) and isFocused()).assertExists()
    }

    @Test @Config(sdk = [35], qualifiers = "w412dp-h915dp-xxhdpi")
    fun reduced() {
        show(false, SampleArt.Bright, reduced = true)
        save("phone-reduced")
    }
}
