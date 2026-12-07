package io.github.batmancpu.watchcompanion

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/**
 * The approved Zenith appearance payload, represented with Float precision to
 * match the source renderer. Values are retained even where brrWatch has no
 * corresponding music-player surface; such fields remain unapplied.
 */
internal data class ZenithGlassCustom(
    val blur: Float, val saturation: Float, val tint: Float, val refraction: Float,
    val refractionWidth: Float, val depth: Boolean, val rainbow: Float,
    val rim: Float, val shadow: Float, val quality: Float
)
internal data class ZenithIndicator(
    val restLens: Boolean, val restRefraction: Float, val restRefractionWidth: Float,
    val liftRefraction: Float, val liftRefractionWidth: Float, val rainbow: Float,
    val depth: Boolean, val blur: Float, val saturation: Float, val brightness: Float,
    val fill: Float, val rim: Float, val innerShadow: Float, val innerRadius: Float,
    val shadow: Float, val lift: Float, val iconLift: Float, val squash: Float
)
internal data class ZenithBarGeometry(
    val tabIconSize: Float, val tabPadding: Float, val labelGap: Float,
    val pillInset: Float, val playerHeight: Float, val playerArt: Float,
    val playerTitleSize: Float, val playerArtistSize: Float, val componentGap: Float,
    val sideMargin: Float, val bottomLift: Float, val inlineGutter: Float,
    val inlineGap: Float, val inlineLift: Float, val edgeDepth: Float
)
internal data class ZenithAppearancePreset(
    val liquidGlass: Boolean, val frostedGlass: Boolean, val glassClarityLevel: Float,
    val reduceAnimation: Boolean, val liquidFlowMotion: Boolean,
    val reduceDynamicBlur: Boolean, val progressiveBlur: Boolean,
    val highPerformanceMode: Boolean, val canvasLiveBlurPanels: Boolean,
    val themeMode: String, val appFont: String, val accentColor: String,
    val level: Int, val frosted: Boolean, val custom: ZenithGlassCustom,
    val indicator: ZenithIndicator, val bar: ZenithBarGeometry
) {
    companion object {
        val APPROVED = ZenithAppearancePreset(
            liquidGlass = true, frostedGlass = false, glassClarityLevel = 0.0f,
            reduceAnimation = false, liquidFlowMotion = true, reduceDynamicBlur = false,
            progressiveBlur = false, highPerformanceMode = false, canvasLiveBlurPanels = true,
            themeMode = "SYSTEM", appFont = "DEFAULT", accentColor = "RED",
            level = 0, frosted = false,
            custom = ZenithGlassCustom(
                blur = 1f, saturation = 1f, tint = 1f, refraction = 1f,
                refractionWidth = 0.7986394762992859f, depth = false, rainbow = -1f,
                rim = 0.9662677645683289f, shadow = 1f, quality = 1f
            ),
            indicator = ZenithIndicator(
                restLens = false, restRefraction = 0f, restRefractionWidth = 0.20000000298023224f,
                liftRefraction = 0.9300000071525574f, liftRefractionWidth = 0.46000000834465027f,
                rainbow = 1f, depth = true, blur = 1.0042724609375f,
                saturation = 1.005046010017395f, brightness = 1.0189095735549927f,
                fill = 1.00146484375f, rim = 0f, innerShadow = 0f, innerRadius = 0f,
                shadow = 1f, lift = 0f, iconLift = 0f, squash = 2.000732421875f
            ),
            bar = ZenithBarGeometry(
                tabIconSize = 23.5f, tabPadding = 4f, labelGap = 1.5f, pillInset = 4.5f,
                playerHeight = 42.5f, playerArt = 30.399999618530273f,
                playerTitleSize = 12.5f, playerArtistSize = 12f, componentGap = 8.5f,
                sideMargin = 18f, bottomLift = 6f, inlineGutter = 23.5f,
                inlineGap = 6f, inlineLift = 7f, edgeDepth = 1.7000000476837158f
            )
        )
    }
}

internal val LocalZenithAppearance = staticCompositionLocalOf { ZenithAppearancePreset.APPROVED }

internal object ZenithComponentMetrics {
    const val MIN_TOUCH_TARGET_DP = 48
}

internal data class ZenithColorTokens(
    val background: Color, val elevated: Color, val glassTint: Color,
    val primaryText: Color, val secondaryText: Color, val accent: Color,
    val connected: Color, val warning: Color, val error: Color
) {
    companion object {
        fun forTheme(dark: Boolean): ZenithColorTokens = if (dark) ZenithColorTokens(
            background = Color(0xFF08090B), elevated = Color(0xFF15161A),
            glassTint = Color(0xFF30323A), primaryText = Color(0xFFF5F5F7),
            secondaryText = Color(0xFF9698A2), accent = Color(0xFFFF453A),
            connected = Color(0xFF35D479), warning = Color(0xFFFFAD32), error = Color(0xFFFF4655)
        ) else ZenithColorTokens(
            background = Color(0xFFF4F4F7), elevated = Color(0xFFFFFFFF),
            glassTint = Color(0xFFE7E7EC), primaryText = Color(0xFF17171B),
            secondaryText = Color(0xFF65656D), accent = Color(0xFFFF3B30),
            connected = Color(0xFF198754), warning = Color(0xFF9A5B00), error = Color(0xFFD92D3A)
        )
    }
}
