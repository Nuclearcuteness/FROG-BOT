package gel
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.interaction.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.*
import androidx.compose.ui.geometry.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
// Pond Glass · Active Gel. Gradients are built once per size (drawWithCache), so press
// and focus only change a graphicsLayer transform: no recomposition, no allocations per frame.
private val Gel = Color(0xFFA7F76A); private val GelTop = Color(0xFFBCFB8A); private val GelLow = Color(0xFF93E55A)
private val Seam = Color(0xFF5FB43A); private val Shoulder = Color(0xFF2F6B4A)
private val Glint = Color(0xFFBFFFD8); private val Ink = Color(0xFF102012); private val FocusRim = Color(0xFFECF5F0)

@Composable
fun ResumeGelButton(
    text: String, progress: Float, onClick: () -> Unit,
    modifier: Modifier = Modifier, reducedEffects: Boolean = false,
) {
    val source = remember { MutableInteractionSource() }
    val pressed by source.collectIsPressedAsState()
    val focused by source.collectIsFocusedAsState()
    val squash by animateFloatAsState(
        targetValue = if (pressed && !reducedEffects) 1f else 0f,
        animationSpec = if (pressed) tween(100, easing = FastOutLinearInEasing)
                        else spring(dampingRatio = 0.6f, stiffness = 1000f),   // ~200 ms, one overshoot
        label = "squash")
    val lift by animateFloatAsState(if (focused && !reducedEffects) 1.045f else 1f, tween(140), label = "lift")
    val pill = RoundedCornerShape(percent = 50)

    Box(
        modifier
            .heightIn(min = 52.dp)
            .graphicsLayer { scaleX = lift * (1f - 0.015f * squash); scaleY = lift * (1f - 0.028f * squash) }
            .drawWithCache {
                // Focus rim sits 3 dp outside the pill and appears on the first focused frame (no layout change).
                val gap = 3.dp.toPx(); val w = 3.dp.toPx(); val o = gap + w / 2
                val rim = RoundRect(-o, -o, size.width + o, size.height + o, CornerRadius(size.height / 2 + o))
                val path = Path().apply { addRoundRect(rim) }
                val shoulder = 2.dp.toPx()
                val base = RoundRect(0f, shoulder, size.width, size.height + shoulder, CornerRadius(size.height / 2))
                val basePath = Path().apply { addRoundRect(base) }
                onDrawWithContent {
                    if (!reducedEffects) drawPath(basePath, Shoulder)                 // teal shoulder, not black
                    drawContent()
                    if (focused) drawPath(path, FocusRim, style = Stroke(w))
                }
            }
            .clip(pill)
            .drawWithCache {
                val body = Brush.verticalGradient(0f to GelTop, 0.46f to Gel, 0.82f to GelLow, 1f to Seam)
                val glint = Brush.radialGradient(
                    0f to Glint.copy(alpha = .95f), 0.45f to Glint.copy(alpha = .35f), 1f to Color.Transparent,
                    center = Offset(size.width * .24f, size.height * .2f), radius = size.height * .6f)
                val glintPressed = Brush.radialGradient(
                    0f to Glint.copy(alpha = .8f), 1f to Color.Transparent,
                    center = Offset(size.width * .30f, size.height * .3f), radius = size.height * .55f)
                val seamH = 3.dp.toPx(); val rimW = 1.dp.toPx()
                val barH = 3.dp.toPx(); val barX = 22.dp.toPx(); val barY = size.height - 7.dp.toPx() - barH
                val barW = size.width - barX * 2; val r = CornerRadius(barH / 2)
                onDrawBehind {
                    if (reducedEffects) drawRect(if (pressed) GelLow else Gel)
                    else {
                        drawRect(body)
                        drawRect(if (pressed) glintPressed else glint)
                        drawRect(Shoulder.copy(alpha = .55f), Offset(0f, size.height - seamH), Size(size.width, seamH))
                        drawLine(Color.White.copy(alpha = .55f), Offset(size.height / 2, rimW), Offset(size.width * .6f, rimW), rimW)
                    }
                    drawRoundRect(Ink.copy(alpha = .18f), Offset(barX, barY), Size(barW, barH), r)          // progress track
                    drawRoundRect(Ink.copy(alpha = .6f), Offset(barX, barY), Size(barW * progress.coerceIn(0f, 1f), barH), r)
                }
            }
            .clickable(source, indication = null, role = Role.Button, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Row(Modifier.padding(start = 20.dp, end = 26.dp, bottom = 4.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Rounded.PlayArrow, null, tint = Ink)
            Spacer(Modifier.width(10.dp))
            Text(text, color = Ink, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}
// Wraps its content, so it never stretches. No blur anywhere: safe on TV boxes as-is.