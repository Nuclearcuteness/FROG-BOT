package gel
import android.graphics.Bitmap
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.activity.ComponentActivity
import androidx.compose.ui.unit.dp
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.io.File

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35], qualifiers = "w420dp-h200dp-xxxhdpi")
class GelShot {
    @get:Rule val rule = createAndroidComposeRule<ComponentActivity>()

    @Test fun shot() {
        var clicks = 0
        lateinit var modes: androidx.compose.ui.input.InputModeManager
        rule.setContent {
            modes = androidx.compose.ui.platform.LocalInputModeManager.current
            Column(Modifier.testTag("root").background(Color(0xFF071014)).padding(24.dp).width(372.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
                ResumeGelButton("Resume E7", .38f, { clicks++ }, Modifier.testTag("gel"))
                ResumeGelButton("Resume E7", .38f, {}, reducedEffects = true)
            }
        }
        val out = File(System.getProperty("out")).apply { mkdirs() }
        fun save(n: String) { val v = rule.activity.window.decorView
            val b = Bitmap.createBitmap(v.width, v.height, Bitmap.Config.ARGB_8888); v.draw(android.graphics.Canvas(b))
            b.compress(Bitmap.CompressFormat.PNG, 100, File(out, "$n.png").outputStream()) }
        save("rest")
        rule.mainClock.autoAdvance = false
        rule.onNodeWithTag("gel").performTouchInput { down(center) }
        rule.mainClock.advanceTimeBy(120); save("pressed")
        rule.onNodeWithTag("gel").performTouchInput { up() }
        rule.mainClock.advanceTimeBy(400); rule.mainClock.autoAdvance = true
        rule.onNodeWithTag("gel").assertHasClickAction().assertIsDisplayed()
        check(clicks == 1) { "clicks=$clicks" }
        rule.runOnIdle { modes.requestInputMode(androidx.compose.ui.input.InputMode.Keyboard) }
        rule.onNodeWithTag("gel").requestFocus().assertIsFocused(); rule.mainClock.advanceTimeBy(300); rule.waitForIdle(); save("focused")
    }
}
