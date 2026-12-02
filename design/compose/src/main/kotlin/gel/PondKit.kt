package gel

import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.gestures.BringIntoViewSpec
import androidx.compose.foundation.gestures.LocalBringIntoViewSpec
import androidx.compose.foundation.interaction.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.*
import androidx.compose.ui.geometry.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.onPlaced
import androidx.compose.ui.layout.positionInParent
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.*

/** Pond Glass tokens: one source for color, shape, spacing and motion. */
object Pond {
    val Canvas = Color(0xFF071014); val Card = Color(0xFF101D22); val CardHi = Color(0xFF18292F)
    val Text = Color(0xFFECF5F0); val Text2 = Color(0xFFA8BBB5)
    val Gel = Color(0xFFA7F76A); val Glint = Color(0xFFBFFFD8); val Ink = Color(0xFF102012); val Seam = Color(0xFF5FB43A)
    val Glass = Color(0xE00E1C1F)            // 88% tint: readable with or without blur
    val GlassRim = Color(0x29ECF5F0)
    val PillFill = Color(0xFF23383E)
    val Gutter = 20.dp; val TileGap = 12.dp; val ShelfGap = 28.dp
    val ArtCorner = 14.dp; val DockCorner = 22.dp
    const val GlideMs = 210; const val FocusScaleMs = 130
}

/** Crisp focus rim drawn [gap] outside the shape. Appears on the first focused frame and never moves layout. */
fun Modifier.pondFocusRim(focused: Boolean, corner: Dp, gap: Dp = 3.dp, width: Dp = 3.dp) = drawWithCache {
    val g = gap.toPx(); val w = width.toPx(); val o = g + w / 2
    val path = Path().apply { addRoundRect(RoundRect(-o, -o, size.width + o, size.height + o, CornerRadius(corner.toPx() + o))) }
    onDrawWithContent { drawContent(); if (focused) drawPath(path, Pond.Text, style = Stroke(w)) }
}

/** Matte secondary action: pairs with the one gel button in a cluster. */
@Composable
fun MatteButton(text: String, icon: ImageVector, onClick: () -> Unit, modifier: Modifier = Modifier, reducedEffects: Boolean = false) {
    val src = remember { MutableInteractionSource() }
    val focused by src.collectIsFocusedAsState(); val pressed by src.collectIsPressedAsState()
    val scale by animateFloatAsState(
        when { reducedEffects -> 1f; pressed -> .98f; focused -> 1.04f; else -> 1f }, tween(if (pressed) 90 else 140), label = "matte")
    val pill = RoundedCornerShape(50)
    Row(
        modifier.heightIn(min = 52.dp)
            .graphicsLayer { scaleX = scale; scaleY = scale }
            .pondFocusRim(focused, 26.dp)
            .clip(pill).background(Pond.Card.copy(alpha = .86f)).border(1.dp, Pond.Text.copy(alpha = .22f), pill)
            .clickable(src, indication = null, role = Role.Button, onClick = onClick)
            .padding(horizontal = 20.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(icon, null, tint = Pond.Text, modifier = Modifier.size(18.dp)); Spacer(Modifier.width(8.dp))
        Text(text, color = Pond.Text, fontSize = 15.sp, fontWeight = FontWeight.Medium)
    }
}

data class Destination(val label: String, val icon: ImageVector)

/**
 * Shared floating nav. The selected pill glides to its slot; the dock never moves.
 * [compact] (phone) shows labels only on the selected destination; others keep a content description.
 */
@Composable
fun PondNav(items: List<Destination>, selected: Int, onSelect: (Int) -> Unit, modifier: Modifier = Modifier,
            compact: Boolean = false, reducedEffects: Boolean = false) {
    val density = LocalDensity.current
    val slots = remember(items.size) { mutableStateListOf(*Array(items.size) { 0f to 0f }) }   // x, width in px
    val target = slots.getOrElse(selected) { 0f to 0f }
    val spec: AnimationSpec<Float> = if (reducedEffects) snap() else tween(Pond.GlideMs, easing = CubicBezierEasing(.3f, 1.15f, .5f, 1f))
    val x by animateFloatAsState(target.first, spec, label = "pillX")
    val w by animateFloatAsState(target.second, spec, label = "pillW")
    Box(
        modifier.shadow(16.dp, RoundedCornerShape(Pond.DockCorner), ambientColor = Color.Black, spotColor = Color.Black)
            .clip(RoundedCornerShape(Pond.DockCorner)).background(Pond.Glass)
            .border(1.dp, Brush.verticalGradient(listOf(Pond.GlassRim, Color.Transparent, Color.Black.copy(alpha = .45f))), RoundedCornerShape(Pond.DockCorner))
            .padding(5.dp)
            .selectableGroup(),
    ) {
        if (target.second > 0f) Box(
            Modifier.offset { IntOffset(x.toInt(), 0) }.width(with(density) { w.toDp() }).height(48.dp)
                .clip(RoundedCornerShape(17.dp)).background(Pond.PillFill))
        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            items.forEachIndexed { i, d ->
                val src = remember { MutableInteractionSource() }
                val focused by src.collectIsFocusedAsState()
                val on = i == selected
                Row(
                    Modifier.heightIn(min = 48.dp).widthIn(min = 48.dp)
                        .onPlaced { slots[i] = it.positionInParent().x to it.size.width.toFloat() }
                        .pondFocusRim(focused, 17.dp, gap = 1.dp, width = 2.dp)
                        .clip(RoundedCornerShape(17.dp))
                        .selectable(on, src, indication = null, role = Role.Tab) { onSelect(i) }
                        .semantics { contentDescription = d.label }
                        .padding(horizontal = if (compact && !on) 12.dp else 16.dp),
                    verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center,
                ) {
                    Icon(d.icon, null, tint = if (on) Pond.Gel else Pond.Text2, modifier = Modifier.size(20.dp))
                    if (!compact || on) {
                        Spacer(Modifier.width(8.dp))
                        Text(d.label, color = if (on) Pond.Text else Pond.Text2, fontSize = 14.sp, fontWeight = FontWeight.Medium, maxLines = 1)
                    }
                }
            }
        }
    }
}

data class Episode(val title: String, val meta: String, val progress: Float, val art: Brush?)

/** 16:9 progress card. Focus: rim at once, scale follows; missing art keeps the same box. */
@Composable
fun ShelfCard(e: Episode, onClick: () -> Unit, modifier: Modifier = Modifier, width: Dp = 220.dp, reducedEffects: Boolean = false) {
    val src = remember { MutableInteractionSource() }
    val focused by src.collectIsFocusedAsState()
    val scale by animateFloatAsState(if (focused && !reducedEffects) 1.04f else 1f, tween(Pond.FocusScaleMs), label = "card")
    Column(
        modifier.width(width).clickable(src, indication = null, role = Role.Button, onClick = onClick),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Box(
            Modifier.fillMaxWidth().aspectRatio(16f / 9)
                .graphicsLayer { scaleX = scale; scaleY = scale; transformOrigin = TransformOrigin(.5f, 1f) }
                .pondFocusRim(focused, Pond.ArtCorner)
                .clip(RoundedCornerShape(Pond.ArtCorner))
                .then(if (e.art != null) Modifier.background(e.art) else Modifier.background(Pond.Card))
                .drawWithCache {
                    val h = 4.dp.toPx(); val y = size.height - h
                    val fill = if (reducedEffects) SolidColor(Pond.Gel)
                               else Brush.verticalGradient(0f to Pond.Glint, .6f to Pond.Gel, 1f to Pond.Seam, startY = y, endY = size.height)
                    onDrawWithContent {
                        drawContent()
                        if (e.progress > 0f) {
                            drawRect(Pond.Text.copy(alpha = .22f), Offset(0f, y), Size(size.width, h))
                            drawRect(fill, Offset(0f, y), Size(size.width * e.progress.coerceIn(0f, 1f), h))
                        }
                    }
                },
            contentAlignment = Alignment.Center,
        ) { if (e.art == null) Icon(Icons.Rounded.Movie, null, tint = Pond.Text2.copy(alpha = .5f), modifier = Modifier.size(32.dp)) }
        Text(e.title, color = Pond.Text, fontSize = 15.sp, fontWeight = FontWeight.Medium, lineHeight = 19.sp,
            maxLines = 2, overflow = TextOverflow.Ellipsis, minLines = 2)
        Text(e.meta, color = Pond.Text2, fontSize = 13.sp, maxLines = 1)
    }
}

/**
 * TV scrolling: keep the focused item at least 10% inside the viewport (overscan-safe),
 * so a focused card's title and metadata are never cut off at the screen edge.
 */
@OptIn(ExperimentalFoundationApi::class)
val TvBringIntoView = object : BringIntoViewSpec {
    override fun calculateScrollDistance(offset: Float, size: Float, containerSize: Float): Float {
        val margin = containerSize * .1f
        val lead = offset - margin
        val trail = offset + size - (containerSize - margin)
        return when {
            lead < 0f -> lead
            trail > 0f -> minOf(trail, lead)
            else -> 0f
        }
    }
}

/** Sample hero / poster art (stand-ins for real artwork). */
private val MissingWash = Brush.radialGradient(listOf(Color(0x2E50A096), Color.Transparent), Offset(900f, 380f), 900f)

object SampleArt {
    val Bright = Brush.linearGradient(listOf(Color(0xFFFFD36B), Color(0xFFFF8A3D), Color(0xFFF2614C), Color(0xFF7A2A4F)), Offset(2000f, 0f), Offset(600f, 1400f))
    val Dark = Brush.linearGradient(listOf(Color(0xFF3B4F8F), Color(0xFF17203D), Color(0xFF05070F)), Offset(2000f, 0f), Offset(500f, 1200f))
    val Green = Brush.linearGradient(listOf(Color(0xFFC8FF7A), Color(0xFF6CD44C), Color(0xFF1F6B3A), Color(0xFF072016)), Offset(2000f, 0f), Offset(400f, 1300f))
    val shelf = listOf(
        Episode("Lanternfall", "E8 · 24 min", 0f, Brush.linearGradient(listOf(Color(0xFFFFB45A), Color(0xFFF2614C), Color(0xFF7A2A4F)))),
        Episode("Moss Kingdom Chronicles: The Very Long Subtitle Edition", "Ch. 112 · page 9", .62f, Brush.linearGradient(listOf(Color(0xFF1F6B3A), Color(0xFF0E3B26)))),
        Episode("Night Ferry", "E3 · 41 min left", .3f, Brush.linearGradient(listOf(Color(0xFF1B2550), Color(0xFF05070F)))),
        Episode("Paper Comets", "E12 · 6 min left", .88f, Brush.linearGradient(listOf(Color(0xFFEDEBE4), Color(0xFFBFC6D4)))),
        Episode("Unknown upload", "E1 · no artwork", .1f, null),
    )
    val destinations = listOf(Destination("Home", Icons.Rounded.Home), Destination("Anime", Icons.Rounded.Tv),
        Destination("Manga", Icons.Rounded.MenuBook), Destination("Search", Icons.Rounded.Search))
}

/**
 * Home slice: one wide art moment with a left/bottom scrim, one gel action and one matte action,
 * the first shelf directly below, and the shared nav floating over the art.
 */
@Composable
@OptIn(ExperimentalFoundationApi::class)
fun HomeSlice(art: Brush?, tv: Boolean, modifier: Modifier = Modifier, reducedEffects: Boolean = false, onResume: () -> Unit = {}) {
    if (tv) CompositionLocalProvider(LocalBringIntoViewSpec provides TvBringIntoView) { HomeBody(art, true, modifier, reducedEffects, onResume) }
    else HomeBody(art, false, modifier, reducedEffects, onResume)
}

@Composable
private fun HomeBody(art: Brush?, tv: Boolean, modifier: Modifier, reducedEffects: Boolean, onResume: () -> Unit) {
    var tab by remember { mutableIntStateOf(0) }
    val gutter = if (tv) 48.dp else Pond.Gutter
    val artHeight = if (tv) 360.dp else 430.dp
    Box(modifier.fillMaxSize().background(Pond.Canvas)) {
        Box(
            Modifier.fillMaxWidth().height(artHeight)
                .then(if (art != null) Modifier.background(art) else Modifier.background(Pond.Card).background(MissingWash))
                .drawWithCache {
                    val side = Brush.horizontalGradient(0f to Pond.Canvas.copy(alpha = .94f), .34f to Pond.Canvas.copy(alpha = .72f), .7f to Color.Transparent)
                    val bottom = Brush.verticalGradient(.45f to Color.Transparent, .78f to Pond.Canvas.copy(alpha = .6f), 1f to Pond.Canvas)
                    onDrawWithContent { drawContent(); drawRect(side); drawRect(bottom) }
                })
        Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(bottom = if (tv) 27.dp else 24.dp)) {
            PondNav(SampleArt.destinations, tab, { tab = it }, Modifier.padding(start = gutter - 4.dp, top = if (tv) 27.dp else 12.dp).testTag("nav"),
                compact = !tv, reducedEffects = reducedEffects)
            Column(
                Modifier.padding(start = gutter, end = gutter, top = if (tv) 48.dp else 72.dp).widthIn(max = 520.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text("CONTINUE WATCHING", color = Pond.Text2, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 1.sp)
                Text("Lanternfall: The Long Tide", color = Pond.Text, fontSize = if (tv) 36.sp else 32.sp,
                    lineHeight = if (tv) 40.sp else 36.sp, fontWeight = FontWeight.SemiBold)
                Text("S1 · E7 “Where the reeds bend” · 14:52 left", color = Pond.Text2, fontSize = 14.sp)
                Row(Modifier.padding(top = 10.dp), horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                    ResumeGelButton("Resume E7", .38f, onResume, Modifier.testTag("resume"), reducedEffects)
                    MatteButton("My list", Icons.Rounded.Add, {}, Modifier.testTag("mylist"), reducedEffects)
                }
            }
            Text("Up next", color = Pond.Text, fontSize = 20.sp, fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(start = gutter, top = Pond.ShelfGap, bottom = 2.dp))
            LazyRow(
                contentPadding = PaddingValues(horizontal = gutter, vertical = 12.dp),   // room so scaled focus never clips
                horizontalArrangement = Arrangement.spacedBy(Pond.TileGap),
            ) {
                itemsIndexed(SampleArt.shelf) { i, e ->
                    ShelfCard(e, {}, Modifier.testTag("card$i"), width = if (tv) 232.dp else 220.dp, reducedEffects = reducedEffects)
                }
            }
        }
    }
}
