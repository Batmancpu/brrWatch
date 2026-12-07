package io.github.batmancpu.watchcompanion

import android.os.Build
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.BlurEffect
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.RenderEffect
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.layer.GraphicsLayer
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.graphics.rememberGraphicsLayer
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp

/**
 * Local GPU display lists only: no screenshot bitmap, file, network or watch IO.
 * Only the page (never the navigation itself) is recorded, preventing recursion.
 */
internal class PhoneBackdrop(val source: GraphicsLayer) {
    var sourceOrigin by mutableStateOf(Offset.Zero)
}

@Composable
internal fun rememberPhoneBackdrop(enabled: Boolean): PhoneBackdrop? {
    val preset = LocalZenithAppearance.current
    val canUseGlass = preset.liquidGlass || preset.frostedGlass
    if (!enabled || Build.VERSION.SDK_INT < 31 || !canUseGlass || !preset.canvasLiveBlurPanels ||
        preset.reduceDynamicBlur || preset.highPerformanceMode) return null
    val source = rememberGraphicsLayer()
    return remember(source) { PhoneBackdrop(source) }
}

internal fun Modifier.capturePhoneBackdrop(backdrop: PhoneBackdrop?, base: Color, accent: Color): Modifier {
    if (backdrop == null) return this
    return onGloballyPositioned { backdrop.sourceOrigin = it.positionInRoot() }
        .drawWithContent {
            if (size.width < 1f || size.height < 1f) {
                drawContent()
            } else {
                backdrop.source.record {
                    drawRect(base)
                    drawRect(Brush.verticalGradient(listOf(accent.copy(alpha = .42f), base, base)))
                    this@drawWithContent.drawContent()
                }
                drawLayer(backdrop.source)
            }
        }
}

internal fun Modifier.samplePhoneBackdrop(backdrop: PhoneBackdrop?, indicatorLift: Boolean = false): Modifier {
    if (backdrop == null) return this
    return composed {
        val preset = LocalZenithAppearance.current
        val sample = rememberGraphicsLayer()
        var origin by remember { mutableStateOf(Offset.Zero) }
        Modifier.onGloballyPositioned { origin = it.positionInRoot() }.drawWithCache {
            val quality = (preset.custom.quality * (if (preset.highPerformanceMode) .45f else 1f))
                .coerceIn(.2f, 1f)
            val baseRadius = (12.dp.toPx() * quality * preset.custom.blur.coerceIn(0f, 2f) * preset.indicator.blur.coerceIn(0f, 2f))
                .coerceIn(.5f, 24f)
            val radius = if (preset.frostedGlass) baseRadius * 1.4f else baseRadius
            val indicator = preset.indicator
            val refraction = if (indicatorLift) indicator.liftRefraction else indicator.restRefraction
            val refractionWidth = if (indicatorLift) indicator.liftRefractionWidth else indicator.restRefractionWidth
            val indicatorAllowsLens = if (indicatorLift) refraction > 0f else indicator.restLens && refraction > 0f
            val lensEnabled = Build.VERSION.SDK_INT >= 33 && preset.liquidGlass && !preset.frostedGlass &&
                !preset.reduceDynamicBlur && !preset.highPerformanceMode && indicatorAllowsLens
            val effect = if (lensEnabled && size.width > 1f && size.height > 1f) {
                runCatching {
                    lensEffect(
                        size.width,
                        size.height,
                        radius,
                        3.dp.toPx() * quality * refraction.coerceIn(0f, 2f),
                        refractionWidth.coerceIn(.1f, 1.5f),
                        indicator.saturation.coerceIn(0f, 2f)
                    )
                }.getOrNull()
            } else null
            // Cache this bounded effect by layout/preset inputs, not per frame.
            sample.renderEffect = effect ?: BlurEffect(radius, radius, TileMode.Clamp)
            onDrawWithContent {
                if (size.width >= 1f && size.height >= 1f && backdrop.source.size != IntSize.Zero) {
                    val offset = origin - backdrop.sourceOrigin
                    sample.record {
                        translate(-offset.x, -offset.y) { drawLayer(backdrop.source) }
                    }
                    drawLayer(sample)
                }
                drawContent()
            }
        }
    }
}

// Original bounded lens displacement: distorts only the sampled navigation
// backdrop, never icons, text, input coordinates or device content.
@android.annotation.TargetApi(33)
private fun lensEffect(width: Float, height: Float, blur: Float, strength: Float, refractionWidth: Float, saturation: Float): RenderEffect {
    val shader = android.graphics.RuntimeShader("""
        uniform shader image;
        uniform float2 resolution;
        uniform float strength;
        uniform float refractionWidth;
        uniform float saturation;
        half4 main(float2 p) {
            float2 halfSize = max(resolution * 0.5, float2(1.0));
            float2 q = (p - halfSize) / halfSize;
            float edgeStart = clamp(1.0 - refractionWidth * 0.65, 0.2, 0.95);
            float edge = smoothstep(edgeStart, 1.0, max(abs(q.x), abs(q.y)));
            float2 warped = clamp(p - q * edge * strength, float2(0.0), resolution - float2(1.0));
            half4 sampled = image.eval(warped);
            float luminance = dot(sampled.rgb, float3(0.2126, 0.7152, 0.0722));
            sampled.rgb = mix(float3(luminance), sampled.rgb, saturation);
            return sampled;
        }
    """.trimIndent())
    shader.setFloatUniform("resolution", width, height)
    shader.setFloatUniform("strength", strength)
    shader.setFloatUniform("refractionWidth", refractionWidth)
    shader.setFloatUniform("saturation", saturation)
    val blurred = android.graphics.RenderEffect.createBlurEffect(blur, blur, android.graphics.Shader.TileMode.CLAMP)
    val lens = android.graphics.RenderEffect.createRuntimeShaderEffect(shader, "image")
    return android.graphics.RenderEffect.createChainEffect(lens, blurred).asComposeRenderEffect()
}
