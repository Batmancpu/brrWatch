package io.github.batmancpu.watchcompanion

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.border
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt

// Phone-only glass foundation. No device state, permissions or BLE dependencies.
// Lightweight layered gradients work on API 26+ without a shader dependency.
internal enum class PhoneAppearance(val title: String) {
    SYSTEM("System"), LIGHT("Light"), DARK("Dark")
}

internal val LocalPhoneReducedMotion = staticCompositionLocalOf { false }

@Composable
internal fun BRLiquidTheme(appearance: PhoneAppearance = PhoneAppearance.SYSTEM, reducedMotion: Boolean = false,
                           preset: ZenithAppearancePreset = ZenithAppearancePreset.APPROVED,
                           content: @Composable () -> Unit) {
    val dark = when (appearance) {
        PhoneAppearance.SYSTEM -> isSystemInDarkTheme()
        PhoneAppearance.LIGHT -> false
        PhoneAppearance.DARK -> true
    }
    val tokens = ZenithColorTokens.forTheme(dark)
    val colors = if (dark) darkColorScheme(
        primary = tokens.accent, onPrimary = Color.White,
        primaryContainer = Color(0xFF40201F), onPrimaryContainer = Color(0xFFFFDAD5),
        background = tokens.background, onBackground = tokens.primaryText,
        surface = tokens.elevated, onSurface = tokens.primaryText,
        surfaceVariant = tokens.glassTint, onSurfaceVariant = tokens.secondaryText,
        outline = Color(0xFF77777F)
    ) else lightColorScheme(
        primary = tokens.accent, onPrimary = Color.White,
        primaryContainer = Color(0xFFFFDAD5), onPrimaryContainer = Color(0xFF410002),
        background = tokens.background, onBackground = tokens.primaryText,
        surface = tokens.elevated, onSurface = tokens.primaryText,
        surfaceVariant = tokens.glassTint, onSurfaceVariant = tokens.secondaryText,
        outline = Color(0xFF79777A)
    )
    MaterialTheme(colorScheme = colors) {
        Box(Modifier.fillMaxSize().background(colors.background).background(
            Brush.verticalGradient(listOf(colors.primaryContainer.copy(alpha = if (dark) .42f else .72f), colors.background, colors.background))
        )) {
            // Explicit base prevents transparent content from inheriting window color.
            CompositionLocalProvider(LocalContentColor provides colors.onBackground, LocalPhoneReducedMotion provides reducedMotion,
                LocalZenithAppearance provides preset.copy(reduceAnimation = reducedMotion)) {
                content()
            }
        }
    }
}

@Composable
internal fun GlassPanel(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    val colors = MaterialTheme.colorScheme
    val preset = LocalZenithAppearance.current
    val shape = RoundedCornerShape(26.dp)
    val dark = colors.background == Color(0xFF08090B)
    val panelTint = if (preset.liquidGlass) preset.custom.tint else if (preset.frostedGlass) 0.82f else 1f
    val staticFallback = preset.reduceDynamicBlur || preset.highPerformanceMode
    val panelBrush = if (staticFallback) {
        Brush.verticalGradient(listOf(colors.surface, colors.surface, colors.surfaceVariant.copy(alpha = .86f)))
    } else {
        Brush.verticalGradient(listOf(colors.surface.copy(alpha = (.98f * panelTint).coerceIn(0f, 1f)),
            colors.surface.copy(alpha = (.87f * panelTint).coerceIn(0f, 1f)), colors.surfaceVariant.copy(alpha = (.47f * panelTint).coerceIn(0f, 1f))))
    }
    Box(modifier.shadow((preset.custom.shadow.coerceIn(0f, 2f) * 3f).dp, shape, clip = false).clip(shape).background(panelBrush)
        .border(1.dp, Brush.linearGradient(listOf(
        Color.White.copy(alpha = (if (dark) .24f else .92f) * preset.custom.rim),
        colors.outline.copy(alpha = (if (dark) .30f else .18f) * preset.custom.rim),
        colors.outline.copy(alpha = .09f)
    )), shape)) {
        CompositionLocalProvider(LocalContentColor provides colors.onSurface) { content() }
    }
}

@Composable
internal fun GlassTabBar(items: List<String>, selectedIndex: Int, backdrop: PhoneBackdrop? = null, onSelect: (Int) -> Unit) {
    if (items.isEmpty()) return
    val colors = MaterialTheme.colorScheme
    val shape = RoundedCornerShape(40.dp)
    val appearance = LocalZenithAppearance.current
    val bar = appearance.bar
    val indicator = appearance.indicator
    val reduced = LocalPhoneReducedMotion.current
    val currentOnSelect = androidx.compose.runtime.rememberUpdatedState(onSelect)
    var dragging by androidx.compose.runtime.remember { androidx.compose.runtime.mutableStateOf(false) }
    var selectionInMotion by androidx.compose.runtime.remember { androidx.compose.runtime.mutableStateOf(false) }
    var dragPosition by androidx.compose.runtime.remember(items.size) {
        androidx.compose.runtime.mutableFloatStateOf(selectedIndex.coerceIn(0, items.lastIndex).toFloat())
    }
    Box(Modifier.fillMaxWidth().navigationBarsPadding().padding(
        start = bar.sideMargin.dp,
        end = bar.sideMargin.dp,
        top = 8.dp,
        bottom = bar.bottomLift.dp
    ), contentAlignment = Alignment.Center) {
        BoxWithConstraints(
            Modifier.widthIn(max = 580.dp).fillMaxWidth()
                .shadow(6.dp, shape, clip = false).clip(shape)
                .samplePhoneBackdrop(backdrop, indicatorLift = dragging || selectionInMotion)
                .background(Brush.verticalGradient(listOf(
                    colors.surface.copy(alpha = if (backdrop != null) .70f else 1f),
                    colors.surfaceVariant.copy(alpha = if (backdrop != null) .56f else .96f)
                )))
                .border(1.dp, Brush.verticalGradient(listOf(colors.outline.copy(alpha = .70f), colors.outline.copy(alpha = .24f))), shape)
                .padding(bar.tabPadding.dp)
        ) {
            val width = maxWidth / items.size
            val density = androidx.compose.ui.platform.LocalDensity.current
            val tabWidthPx = with(density) { width.toPx() }
            val targetIndex = selectedIndex.coerceIn(0, items.lastIndex)
            val targetOffset = width * targetIndex
            val offset by animateDpAsState(
                targetValue = targetOffset,
                animationSpec = if (reduced) snap() else spring(dampingRatio = .62f, stiffness = 320f),
                label = "phoneTabSelection",
                finishedListener = { selectionInMotion = false }
            )
            val animatedOffsetPx = with(density) { offset.toPx() }
            androidx.compose.runtime.LaunchedEffect(targetIndex, dragging) {
                if (!dragging) {
                    dragPosition = targetIndex.toFloat()
                    selectionInMotion = !reduced && kotlin.math.abs((targetOffset - offset).value) > .1f
                }
            }
            val travelling = dragging || kotlin.math.abs((targetOffset - offset).value) > .1f
            val indicatorLift = dragging || travelling
            // The source preset has no refraction at rest; the raised selection
            // requests the exact lift refraction values while dragging/settling.
            Box(Modifier.matchParentSize()) {
                val drawnX = if (dragging) (dragPosition * tabWidthPx).roundToInt() else animatedOffsetPx.roundToInt()
                Box(Modifier.offset { androidx.compose.ui.unit.IntOffset(drawnX, 0) }
                    .width(width).fillMaxHeight()
                    .graphicsLayer {
                        val travel = if (dragging) kotlin.math.abs(dragPosition - targetIndex).coerceAtMost(1f)
                            else (kotlin.math.abs((targetOffset - offset).value) / width.value.coerceAtLeast(1f)).coerceIn(0f, 1f)
                        val squash = indicator.squash.coerceIn(0f, 2.5f)
                        scaleX = 1f + travel * .08f * squash
                        scaleY = 1f - travel * .04f * squash
                        translationY = -indicator.lift.coerceIn(0f, 12f) * travel
                    }
                    .padding(bar.pillInset.dp).clip(shape)
                    .background(Brush.verticalGradient(listOf(
                        androidx.compose.ui.graphics.lerp(colors.primaryContainer, Color.White,
                            (indicator.brightness - 1f).coerceIn(0f, .08f)),
                        colors.primaryContainer.copy(alpha = (.68f * indicator.fill).coerceIn(0f, 1f))
                    )))
                    .border(1.dp, colors.primary.copy(
                        alpha = (indicator.rim * if (indicatorLift) .48f else .18f).coerceIn(0f, 1f)
                    ), shape))
            }
            val gestureModifier = Modifier.pointerInput(items.size, tabWidthPx) {
                detectDragGestures(
                    onDragStart = { position ->
                        dragging = true
                        dragPosition = DockGesturePolicy.indexAt(position.x, tabWidthPx, items.size)
                    },
                    onDragEnd = {
                        val next = DockGesturePolicy.snapIndex(dragPosition, items.size)
                        dragging = false
                        currentOnSelect.value(next)
                    },
                    onDragCancel = { dragging = false },
                    onDrag = { change, amount ->
                        change.consume()
                        dragPosition = (dragPosition + amount.x / tabWidthPx.coerceAtLeast(1f))
                            .coerceIn(0f, items.lastIndex.toFloat())
                    }
                )
            }
            Row(gestureModifier.fillMaxWidth().selectableGroup()) {
                items.forEachIndexed { index, title ->
                    val interactions = remember { MutableInteractionSource() }
                    val tint = if (index == targetIndex) colors.onPrimaryContainer else colors.onSurfaceVariant
                    Column(
                        Modifier.weight(1f).heightIn(min = 58.dp).elasticPress(interactions)
                            .clip(shape)
                            .selectable(selected = index == targetIndex, role = Role.Tab,
                                interactionSource = interactions, indication = null, onClick = { onSelect(index) })
                            .padding(horizontal = 2.dp, vertical = 7.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(bar.labelGap.dp, Alignment.CenterVertically)
                    ) {
                        PhoneTabIcon(index, tint, bar.tabIconSize.dp)
                        Text(title, style = MaterialTheme.typography.labelSmall,
                            fontWeight = if (index == targetIndex) FontWeight.SemiBold else FontWeight.Normal,
                            color = tint, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
                    }
                }
            }
        }
    }
}

internal data class PhoneSettingsEntry(val id: String, val title: String, val subtitle: String, val group: String, val keywords: String) {
    fun matches(query: String): Boolean = query.trim().split(Regex("\\s+")).all {
        "$title $subtitle $group $keywords".contains(it, ignoreCase = true)
    }
}

@Composable
internal fun PhoneSettingsRow(title: String, subtitle: String, kind: String, onClick: () -> Unit) {
    val interactions = remember { MutableInteractionSource() }
    Row(Modifier.fillMaxWidth().elasticPress(interactions).clip(RoundedCornerShape(16.dp))
        .clickable(interactionSource = interactions, indication = null, role = Role.Button, onClick = onClick).heightIn(min = 56.dp).padding(10.dp),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        val colors = MaterialTheme.colorScheme
        Box(Modifier.size(40.dp).clip(RoundedCornerShape(13.dp))
            .background(Brush.verticalGradient(listOf(colors.primaryContainer, colors.primaryContainer.copy(alpha = .55f))))
            .border(1.dp, colors.primary.copy(alpha = .18f), RoundedCornerShape(13.dp)),
            contentAlignment = Alignment.Center) {
            SettingsGlyph(kind, colors.onPrimaryContainer)
        }
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Medium)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Text("›", style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.primary)
    }
}

@Composable
internal fun PhoneChoiceRow(title: String, selected: Boolean, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().heightIn(min = 48.dp).selectable(selected, role = Role.RadioButton, onClick = onClick),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        RadioButton(selected = selected, onClick = null)
        Text(title, style = MaterialTheme.typography.titleMedium)
    }
}


// The normal Material click/enable semantics still own all actions. This modifier
// only reads press state; it cannot consume a gesture or initiate a device operation.
@Composable
internal fun Modifier.elasticPress(interactions: MutableInteractionSource): Modifier {
    val pressed by interactions.collectIsPressedAsState()
    val reduced = LocalPhoneReducedMotion.current
    val scale by animateFloatAsState(
        targetValue = if (pressed && !reduced) .965f else 1f,
        animationSpec = if (reduced) snap() else spring(dampingRatio = if (pressed) .82f else .58f, stiffness = 420f),
        label = "phoneGlassPress"
    )
    return graphicsLayer { scaleX = scale; scaleY = scale }
}

@Composable
internal fun GlassActionButton(onClick: () -> Unit, enabled: Boolean = true, content: @Composable RowScope.() -> Unit) {
    val colors = MaterialTheme.colorScheme
    val preset = LocalZenithAppearance.current
    val shape = RoundedCornerShape(50)
    val interactions = remember { MutableInteractionSource() }
    val tint = preset.custom.tint.coerceIn(.35f, 1f)
    val fill = if (enabled) listOf(
        colors.primary.copy(alpha = .96f * tint),
        colors.primary.copy(alpha = .82f * tint),
        colors.primaryContainer.copy(alpha = .92f * tint)
    ) else listOf(colors.surfaceVariant, colors.surfaceVariant.copy(alpha = .82f))
    val rim = Brush.verticalGradient(listOf(
        Color.White.copy(alpha = if (enabled) .78f else .35f),
        colors.outline.copy(alpha = .22f)
    ))
    Surface(
        onClick = onClick,
        enabled = enabled,
        interactionSource = interactions,
        modifier = Modifier.heightIn(min = ZenithComponentMetrics.MIN_TOUCH_TARGET_DP.dp)
            .shadow(if (enabled) (preset.custom.shadow.coerceIn(0f, 2f) * 3f).dp else 0.dp, shape)
            .clip(shape)
            .background(Brush.verticalGradient(fill))
            .border(1.dp, rim, shape)
            .elasticPress(interactions),
        shape = shape,
        color = Color.Transparent,
        contentColor = if (enabled) Color.White else colors.onSurfaceVariant,
        shadowElevation = 0.dp
    ) {
        Row(
            Modifier.heightIn(min = ZenithComponentMetrics.MIN_TOUCH_TARGET_DP.dp)
                .padding(horizontal = 20.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            content = content
        )
    }
}

@Composable
internal fun GlassOutlineButton(onClick: () -> Unit, enabled: Boolean = true, content: @Composable RowScope.() -> Unit) {
    val colors = MaterialTheme.colorScheme
    val preset = LocalZenithAppearance.current
    val shape = RoundedCornerShape(50)
    val interactions = remember { MutableInteractionSource() }
    val rim = Brush.linearGradient(listOf(
        Color.White.copy(alpha = if (enabled) .76f else .32f),
        colors.primary.copy(alpha = if (enabled) .42f else .18f),
        colors.outline.copy(alpha = .28f)
    ))
    Surface(
        onClick = onClick,
        enabled = enabled,
        interactionSource = interactions,
        modifier = Modifier.heightIn(min = ZenithComponentMetrics.MIN_TOUCH_TARGET_DP.dp)
            .shadow(if (enabled) (preset.custom.shadow.coerceIn(0f, 2f) * 2f).dp else 0.dp, shape)
            .clip(shape)
            .background(Brush.verticalGradient(listOf(
                colors.surfaceVariant.copy(alpha = if (enabled) .60f else .30f),
                colors.surface.copy(alpha = if (enabled) .34f else .20f)
            )))
            .border(1.dp, rim, shape)
            .elasticPress(interactions),
        shape = shape,
        color = Color.Transparent,
        contentColor = colors.onSurface,
        shadowElevation = 0.dp
    ) {
        Row(
            Modifier.heightIn(min = ZenithComponentMetrics.MIN_TOUCH_TARGET_DP.dp)
                .padding(horizontal = 20.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            content = content
        )
    }
}

@Composable
private fun PhoneTabIcon(index: Int, color: Color, iconSize: androidx.compose.ui.unit.Dp = 22.dp) {
    Canvas(Modifier.size(iconSize)) {
        val u = size.width / 24f
        val stroke = Stroke(width = 1.8f * u, cap = StrokeCap.Round)
        fun point(x: Float, y: Float) = Offset(x * u, y * u)
        when (index) {
            0 -> {
                drawRoundRect(color, topLeft = point(6f, 5f), size = Size(12f*u, 14f*u), cornerRadius = CornerRadius(4f*u), style = stroke)
                drawLine(color, point(9f, 2f), point(15f, 2f), 1.8f*u, StrokeCap.Round)
                drawLine(color, point(9f, 22f), point(15f, 22f), 1.8f*u, StrokeCap.Round)
                drawLine(color, point(12f, 8f), point(12f, 12f), 1.8f*u, StrokeCap.Round)
                drawLine(color, point(12f, 12f), point(15f, 13f), 1.8f*u, StrokeCap.Round)
            }
            1 -> {
                val heart = Path().apply {
                    moveTo(12f*u, 20f*u)
                    cubicTo(10f*u, 18f*u, 2f*u, 13f*u, 3f*u, 8f*u)
                    cubicTo(4f*u, 3f*u, 10f*u, 3f*u, 12f*u, 8f*u)
                    cubicTo(14f*u, 3f*u, 20f*u, 3f*u, 21f*u, 8f*u)
                    cubicTo(22f*u, 13f*u, 14f*u, 18f*u, 12f*u, 20f*u)
                    close()
                }
                drawPath(heart, color, style = stroke)
            }
            2 -> {
                drawRoundRect(color, topLeft = point(3f, 4f), size = Size(18f*u, 16f*u), cornerRadius = CornerRadius(4f*u), style = stroke)
                drawCircle(color, 2f*u, point(8f, 9f), style = stroke)
                val hills = Path().apply { moveTo(5f*u, 17f*u); lineTo(11f*u, 12f*u); lineTo(15f*u, 15f*u); lineTo(19f*u, 11f*u) }
                drawPath(hills, color, style = stroke)
            }
            else -> {
                drawCircle(color, 7f*u, point(12f, 12f), style = stroke)
                drawCircle(color, 2.5f*u, point(12f, 12f), style = stroke)
                for (i in 0..7) {
                    val angle = i * kotlin.math.PI / 4
                    val x = kotlin.math.cos(angle).toFloat()
                    val y = kotlin.math.sin(angle).toFloat()
                    drawLine(color, point(12f + 8f*x, 12f + 8f*y), point(12f + 10.5f*x, 12f + 10.5f*y), 1.8f*u, StrokeCap.Round)
                }
            }
        }
    }
}


@Composable
internal fun PhoneFrostedHeader(title: String, subtitle: String?, scroll: ScrollState,
                               onBack: (() -> Unit)?, onCopyReport: () -> Unit) {
    val colors = MaterialTheme.colorScheme
    val reduced = LocalPhoneReducedMotion.current
    Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        if (onBack != null) {
            val interactions = remember { MutableInteractionSource() }
            GlassPanel(Modifier.size(48.dp).elasticPress(interactions)
                .clickable(interactionSource = interactions, indication = null, role = Role.Button, onClick = onBack)
                .semantics { contentDescription = "Back" }) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Canvas(Modifier.size(22.dp)) {
                        val u = size.width / 24f
                        drawLine(colors.onSurface, Offset(14f*u,5f*u), Offset(7f*u,12f*u), 2f*u, StrokeCap.Round)
                        drawLine(colors.onSurface, Offset(7f*u,12f*u), Offset(14f*u,19f*u), 2f*u, StrokeCap.Round)
                    }
                }
            }
        }
        GlassPanel(Modifier.weight(1f).graphicsLayer {
            alpha = PhoneHeaderScrollPolicy.titleOpacity(scroll.value, 160.dp.toPx(), reduced)
        }) {
            Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp)) {
                Crossfade(
                    targetState = title,
                    animationSpec = if (reduced) snap() else tween(durationMillis = 180),
                    label = "phoneHeaderTitle"
                ) { currentTitle ->
                    Text(
                        currentTitle,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                subtitle?.let { Text(it, style = MaterialTheme.typography.bodySmall, color = colors.onSurfaceVariant) }
            }
        }
        val interactions = remember { MutableInteractionSource() }
        GlassPanel(Modifier.size(48.dp).elasticPress(interactions)
            .clickable(interactionSource = interactions, indication = null, role = Role.Button, onClick = onCopyReport)
            .semantics { contentDescription = "Copy report" }) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Canvas(Modifier.size(22.dp)) {
                    val u = size.width / 24f
                    val stroke = Stroke(1.8f*u, cap = StrokeCap.Round)
                    drawRoundRect(colors.onSurface, topLeft = Offset(4f*u,3f*u), size = Size(12f*u,15f*u),
                        cornerRadius = CornerRadius(3f*u), style = stroke)
                    drawRoundRect(colors.onSurface, topLeft = Offset(9f*u,7f*u), size = Size(12f*u,15f*u),
                        cornerRadius = CornerRadius(3f*u), style = stroke)
                }
            }
        }
    }
}

@Composable
private fun SettingsGlyph(kind: String, tint: Color) {
    when (kind) {
        "device" -> PhoneTabIcon(0, tint)
        "appearance" -> PhoneTabIcon(2, tint)
        else -> Canvas(Modifier.size(22.dp)) {
            val u = size.width / 24f
            val stroke = Stroke(width = 1.8f * u, cap = StrokeCap.Round)
            fun p(x: Float, y: Float) = Offset(x * u, y * u)
            when (kind) {
                "activity" -> {
                    drawCircle(tint, 8f*u, p(12f,12f), style = stroke)
                    drawCircle(tint, 5.5f*u, p(12f,12f), style = stroke)
                    drawCircle(tint, 3f*u, p(12f,12f), style = stroke)
                }
                "diagnostics" -> {
                    val shield = Path().apply {
                        moveTo(12f*u, 2.5f*u); lineTo(20f*u, 6f*u); lineTo(20f*u, 12f*u)
                        quadraticTo(19f*u, 18f*u, 12f*u, 21.5f*u)
                        quadraticTo(5f*u, 18f*u, 4f*u, 12f*u)
                        lineTo(4f*u, 6f*u); close()
                    }
                    drawPath(shield, tint, style = stroke)
                    drawLine(tint, p(8f,12f), p(11f,15f), 1.8f*u, StrokeCap.Round)
                    drawLine(tint, p(11f,15f), p(16f,9f), 1.8f*u, StrokeCap.Round)
                }
                "media" -> {
                    drawRoundRect(tint, topLeft = p(3f,12f), size = Size(5f*u,8f*u), cornerRadius = CornerRadius(2f*u), style = stroke)
                    drawRoundRect(tint, topLeft = p(16f,12f), size = Size(5f*u,8f*u), cornerRadius = CornerRadius(2f*u), style = stroke)
                    drawArc(tint, 180f, 180f, false, topLeft = p(3f,3f), size = Size(18f*u,18f*u), style = stroke)
                }
                else -> {
                    drawCircle(tint, 9f*u, p(12f,12f), style = stroke)
                    drawCircle(tint, 1f*u, p(12f,7.5f))
                    drawLine(tint, p(12f,11f), p(12f,16.5f), 1.8f*u, StrokeCap.Round)
                }
            }
        }
    }
}

@Composable
internal fun PhoneSearchGlyph() {
    val tint = MaterialTheme.colorScheme.onSurfaceVariant
    Canvas(Modifier.size(20.dp)) {
        val u = size.width / 24f
        drawCircle(tint, 6.5f*u, Offset(10f*u,10f*u), style = Stroke(1.8f*u))
        drawLine(tint, Offset(15f*u,15f*u), Offset(21f*u,21f*u), 1.8f*u, StrokeCap.Round)
    }
}

// Material3 still owns click, drag, accessibility and disabled semantics.
@Composable
internal fun GlassSwitch(checked: Boolean, onCheckedChange: (Boolean) -> Unit, enabled: Boolean = true) {
    val colors = MaterialTheme.colorScheme
    val reduced = LocalPhoneReducedMotion.current
    val interactions = remember { MutableInteractionSource() }
    val thumbPosition by animateFloatAsState(
        targetValue = if (checked) .72f else .28f,
        animationSpec = if (reduced) snap() else spring(dampingRatio = .76f, stiffness = 520f),
        label = "glassSwitchThumb"
    )
    Box(
        Modifier.sizeIn(minWidth = 56.dp, minHeight = ZenithComponentMetrics.MIN_TOUCH_TARGET_DP.dp)
            .elasticPress(interactions)
            .toggleable(
                value = checked,
                enabled = enabled,
                role = Role.Switch,
                interactionSource = interactions,
                indication = null,
                onValueChange = onCheckedChange
            ),
        contentAlignment = Alignment.Center
    ) {
        Canvas(Modifier.size(width = 52.dp, height = 32.dp)) {
            val alpha = if (enabled) 1f else .42f
            val radius = size.height / 2f
            val track = if (checked) Brush.verticalGradient(listOf(
                colors.primary.copy(alpha = .98f * alpha),
                colors.primaryContainer.copy(alpha = .94f * alpha)
            )) else Brush.verticalGradient(listOf(
                colors.surfaceVariant.copy(alpha = .94f * alpha),
                colors.surfaceVariant.copy(alpha = .72f * alpha)
            ))
            drawRoundRect(track, cornerRadius = CornerRadius(radius))
            drawRoundRect(
                color = Color.White.copy(alpha = if (checked) .54f * alpha else .44f * alpha),
                cornerRadius = CornerRadius(radius),
                style = Stroke(width = 1.dp.toPx())
            )
            val thumbRadius = 10.5f.dp.toPx()
            val center = Offset(size.width * thumbPosition, size.height / 2f)
            drawCircle(Color.Black.copy(alpha = .16f * alpha), thumbRadius, center + Offset(0f, 1.dp.toPx()))
            drawCircle(
                brush = Brush.radialGradient(
                    listOf(Color.White.copy(alpha = alpha), colors.surface.copy(alpha = alpha * .93f)),
                    center = center,
                    radius = thumbRadius * 1.35f
                ),
                radius = thumbRadius,
                center = center
            )
            drawCircle(Color.White.copy(alpha = .86f * alpha), thumbRadius, center,
                style = Stroke(width = .7f.dp.toPx()))
        }
    }
}

@Composable
internal fun PhoneAppearanceSegments(selected: PhoneAppearance, onSelect: (PhoneAppearance) -> Unit) {
    val colors = MaterialTheme.colorScheme
    val preset = LocalZenithAppearance.current
    val reduced = LocalPhoneReducedMotion.current
    val shape = RoundedCornerShape(28.dp)
    val options = PhoneAppearance.values()
    Row(
        Modifier.fillMaxWidth().clip(shape)
            .background(Brush.verticalGradient(listOf(
                colors.surfaceVariant.copy(alpha = .68f * preset.custom.tint.coerceIn(.35f, 1f)),
                colors.surface.copy(alpha = .50f)
            )))
            .border(1.dp, Brush.linearGradient(listOf(
                Color.White.copy(alpha = .44f * preset.custom.rim),
                colors.outline.copy(alpha = .22f)
            )), shape)
            .padding(4.dp).selectableGroup(),
        horizontalArrangement = Arrangement.spacedBy(3.dp)
    ) {
        options.forEach { option ->
            val active = option == selected
            val interactions = remember { MutableInteractionSource() }
            val pillAlpha by animateFloatAsState(
                targetValue = if (active) 1f else 0f,
                animationSpec = if (reduced) snap() else spring(dampingRatio = .78f, stiffness = 440f),
                label = "glassSegmentSelection"
            )
            Box(
                Modifier.weight(1f).heightIn(min = ZenithComponentMetrics.MIN_TOUCH_TARGET_DP.dp)
                    .elasticPress(interactions).clip(shape)
                    .background(Brush.verticalGradient(listOf(
                        colors.primaryContainer.copy(alpha = pillAlpha * .98f),
                        colors.primaryContainer.copy(alpha = pillAlpha * .66f)
                    )))
                    .border(1.dp, colors.primary.copy(alpha = pillAlpha * .30f), shape)
                    .selectable(
                        selected = active,
                        role = Role.RadioButton,
                        interactionSource = interactions,
                        indication = null,
                        onClick = { onSelect(option) }
                    )
                    .padding(6.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(option.title, color = if (active) colors.onPrimaryContainer else colors.onSurfaceVariant,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = if (active) FontWeight.SemiBold else FontWeight.Normal)
            }
        }
    }
}

@Composable
internal fun PhoneCropSlider(label: String, value: Float, valueRange: ClosedFloatingPointRange<Float>,
                             displayValue: String, onValueChange: (Float) -> Unit) {
    val colors = MaterialTheme.colorScheme
    GlassPanel(Modifier.fillMaxWidth()) {
        Column(Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 6.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(label, style = MaterialTheme.typography.labelLarge)
                Text(displayValue, color = colors.primary, style = MaterialTheme.typography.labelLarge)
            }
            Slider(
                value = value,
                valueRange = valueRange,
                onValueChange = onValueChange,
                modifier = Modifier.semantics { contentDescription = label },
                colors = SliderDefaults.colors(
                    thumbColor = Color.White,
                    activeTrackColor = colors.primary,
                    inactiveTrackColor = colors.outline.copy(alpha = .28f),
                    activeTickColor = colors.onPrimary.copy(alpha = .55f),
                    inactiveTickColor = colors.onSurfaceVariant.copy(alpha = .38f)
                )
            )
        }
    }
}
