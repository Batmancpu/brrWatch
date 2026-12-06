package io.github.batmancpu.watchcompanion

import android.graphics.Bitmap
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp

/**
 * One cached, phone-only physical-watch illustration used on Watch and Customize.
 * The view decorates the exact device display ratio; it never receives BLE state.
 */
internal object PremiumWatchGeometry {
    const val DISPLAY_WIDTH_PX = 240
    const val DISPLAY_HEIGHT_PX = 286

    fun displayHeightForWidth(widthDp: Float, pixelWidth: Int = DISPLAY_WIDTH_PX,
                              pixelHeight: Int = DISPLAY_HEIGHT_PX): Float =
        widthDp * pixelHeight.coerceAtLeast(1) / pixelWidth.coerceAtLeast(1)
}

@Composable
internal fun PremiumWatchRenderer(
    width: Int,
    height: Int,
    modifier: Modifier = Modifier,
    screenContent: @Composable BoxScope.() -> Unit
) {
    val caseBrush = remember {
        Brush.linearGradient(listOf(
            Color(0xFF36383D), Color(0xFF17191C), Color(0xFF08090B),
            Color(0xFF222429), Color(0xFF101114)
        ))
    }
    val bezelBrush = remember {
        Brush.linearGradient(listOf(Color(0xFF08090B), Color(0xFF1D1F23), Color(0xFF050607)))
    }
    val lugBrush = remember {
        Brush.verticalGradient(listOf(Color(0xFF282A2F), Color(0xFF0B0C0E), Color(0xFF202226)))
    }
    val displayRatio = width.coerceAtLeast(1).toFloat() / height.coerceAtLeast(1)
    BoxWithConstraints(modifier.widthIn(max = 236.dp).fillMaxWidth(), contentAlignment = Alignment.Center) {
        val caseWidth = ((maxWidth - 16.dp).coerceAtLeast(64.dp)).coerceAtMost(220.dp)
        val caseHeight = caseWidth * (260f / 220f)
        val displayWidth = caseWidth * (192f / 220f)
        val displayHeight = (displayWidth.value / displayRatio).dp
        val displayCorner = (displayWidth.value * 0.185f).dp
        val strapWidth = caseWidth * (136f / 220f)
        val strapHeight = caseWidth * (0.28f)
        val bodyShape = RoundedCornerShape(caseWidth * (52f / 220f))
        Column(
            Modifier.width(caseWidth + 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy((-2).dp)
        ) {
            WatchStrapSegment(strapWidth, strapHeight)
            Row(
                Modifier.fillMaxWidth().height(caseHeight),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Box(
                    Modifier.width(caseWidth).height(caseHeight)
                        .shadow(16.dp, bodyShape, clip = false)
                ) {
                    Canvas(Modifier.matchParentSize()) {
                        val radius = size.width * (52f / 220f)
                        drawRoundRect(caseBrush, cornerRadius = CornerRadius(radius))
                        // Narrow, low-contrast edge reflections suggest polished black
                        // metal without the broad silver rim of a generic chrome frame.
                        drawRoundRect(
                            Brush.verticalGradient(listOf(Color.White.copy(alpha = .22f), Color.Transparent, Color.Black.copy(alpha = .4f))),
                            topLeft = Offset(0f, 0f),
                            size = Size(size.width, size.height),
                            cornerRadius = CornerRadius(radius)
                        )
                        val lugWidth = size.width * .27f
                        val lugHeight = size.height * .045f
                        val lugRadius = lugHeight * .38f
                        // Short attachment bridges visually join the matte strap to the case.
                        drawRoundRect(lugBrush, topLeft = Offset(size.width * .12f, 0f),
                            size = Size(lugWidth, lugHeight), cornerRadius = CornerRadius(lugRadius))
                        drawRoundRect(lugBrush, topLeft = Offset(size.width * .61f, 0f),
                            size = Size(lugWidth, lugHeight), cornerRadius = CornerRadius(lugRadius))
                        drawRoundRect(lugBrush, topLeft = Offset(size.width * .12f, size.height - lugHeight),
                            size = Size(lugWidth, lugHeight), cornerRadius = CornerRadius(lugRadius))
                        drawRoundRect(lugBrush, topLeft = Offset(size.width * .61f, size.height - lugHeight),
                            size = Size(lugWidth, lugHeight), cornerRadius = CornerRadius(lugRadius))
                        val inset = size.width * (5f / 220f)
                        drawRoundRect(
                            bezelBrush,
                            topLeft = Offset(inset, inset),
                            size = Size(size.width - inset * 2f, size.height - inset * 2f),
                            cornerRadius = CornerRadius((radius - inset).coerceAtLeast(0f))
                        )
                        drawRoundRect(
                            Brush.verticalGradient(listOf(Color.White.copy(alpha = .14f), Color.Transparent, Color.Black.copy(alpha = .30f))),
                            topLeft = Offset(inset, inset),
                            size = Size(size.width - inset * 2f, size.height - inset * 2f),
                            cornerRadius = CornerRadius((radius - inset).coerceAtLeast(0f)),
                            style = Stroke(width = size.width * .0035f)
                        )
                    }
                    Box(
                        Modifier.width(displayWidth).height(displayHeight).align(Alignment.Center)
                            .clip(RoundedCornerShape(displayCorner))
                            .background(Brush.linearGradient(listOf(Color(0xFF11141A), Color(0xFF050608))))
                    ) {
                        screenContent()
                    }
                }
                WatchCrown(caseWidth, caseHeight)
            }
            WatchStrapSegment(strapWidth, strapHeight * 1.06f)
        }
    }
}

@Composable
private fun WatchStrapSegment(width: androidx.compose.ui.unit.Dp, height: androidx.compose.ui.unit.Dp) {
    val strapBrush = remember {
        Brush.horizontalGradient(listOf(Color(0xFF090A0C), Color(0xFF202227), Color(0xFF111316), Color(0xFF08090A)))
    }
    Canvas(Modifier.width(width).height(height)) {
        val radius = 9.dp.toPx()
        drawRoundRect(strapBrush, cornerRadius = CornerRadius(radius))
        val inset = 2.dp.toPx()
        drawRoundRect(Color.Black.copy(alpha = .42f), topLeft = Offset(inset, inset),
            size = Size(size.width - inset * 2f, size.height - inset * 2f),
            cornerRadius = CornerRadius((radius - inset).coerceAtLeast(0f)))
        val groove = size.width * .16f
        drawLine(Color.White.copy(alpha = .055f), Offset(groove, radius), Offset(groove, size.height - radius), 1.dp.toPx())
        drawLine(Color.Black.copy(alpha = .50f), Offset(size.width - groove, radius), Offset(size.width - groove, size.height - radius), 1.dp.toPx())
        val step = 9.dp.toPx()
        var y = step
        while (y < size.height - step) {
            drawLine(Color.White.copy(alpha = .035f), Offset(size.width * .27f, y), Offset(size.width * .73f, y), .7.dp.toPx())
            y += step
        }
    }
}

@Composable
private fun WatchCrown(caseWidth: androidx.compose.ui.unit.Dp, caseHeight: androidx.compose.ui.unit.Dp) {
    val crownHeight = caseHeight * .16f
    val crownWidth = caseWidth * (16f / 220f)
    Canvas(Modifier.width(crownWidth).height(crownHeight)) {
        val left = size.width * .06f
        val buttonHeight = size.height * .75f
        val top = (size.height - buttonHeight) / 2f
        drawRoundRect(
            Brush.horizontalGradient(listOf(Color(0xFF090A0C), Color(0xFF3A3C41), Color(0xFF111215))),
            topLeft = Offset(left, top),
            size = Size(size.width - left, buttonHeight),
            cornerRadius = CornerRadius(5.dp.toPx())
        )
        for (i in 0..3) {
            val x = left + size.width * (.22f + i * .15f)
            drawLine(Color.White.copy(alpha = .10f), Offset(x, top + buttonHeight * .16f), Offset(x, top + buttonHeight * .84f), size.width * .045f)
        }
    }
}
@Composable
internal fun WatchFacePreview(bitmap: Bitmap?, crop: FaceCrop, width: Int, height: Int, onCrop: (FaceCrop) -> Unit) {
    val latestCrop by rememberUpdatedState(crop)
    val latestUpdate by rememberUpdatedState(onCrop)
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
        PremiumWatchRenderer(width, height) {
            if (bitmap != null) {
                Canvas(Modifier.matchParentSize()
                    .pointerInput(bitmap) {
                        detectTransformGestures { _, pan, zoom, _ ->
                            val old = latestCrop
                            val nextZoom = (old.zoom * zoom).coerceIn(1f, 5f)
                            val rect = FaceLab.cropRect(bitmap.width, bitmap.height, size.width.toFloat(), size.height.toFloat(), old.copy(zoom = nextZoom))
                            val dx = ((rect.width - size.width) / 2f).coerceAtLeast(1f)
                            val dy = ((rect.height - size.height) / 2f).coerceAtLeast(1f)
                            latestUpdate(FaceCrop(nextZoom,
                                (old.x + pan.x / dx).coerceIn(-1f, 1f),
                                (old.y + pan.y / dy).coerceIn(-1f, 1f)))
                        }
                    }) {
                    drawIntoCanvas { FaceLab.draw(it.nativeCanvas, bitmap, size.width, size.height, crop) }
                }
            } else {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("LOCAL WALLPAPER\nPREVIEW", textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.labelMedium)
                }
            }
        }
    }
    if (bitmap != null) {
        Text("Pinch to zoom, drag to position")
        PhoneCropSlider("Zoom", crop.zoom, 1f..5f, String.format(java.util.Locale.getDefault(), "%.1f×", crop.zoom)) { onCrop(crop.copy(zoom = it)) }
        PhoneCropSlider("Horizontal position", crop.x, -1f..1f, "${(crop.x * 100).toInt()}%") { onCrop(crop.copy(x = it)) }
        PhoneCropSlider("Vertical position", crop.y, -1f..1f, "${(crop.y * 100).toInt()}%") { onCrop(crop.copy(y = it)) }
        GlassOutlineButton(onClick = { onCrop(FaceCrop()) }) { Text("Reset crop") }
    }
}
