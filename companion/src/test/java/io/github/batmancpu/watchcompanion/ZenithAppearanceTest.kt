package io.github.batmancpu.watchcompanion

import androidx.compose.ui.graphics.Color
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ZenithAppearanceTest {
    @Test fun approvedAppearanceDefaultsArePreserved() {
        val p = ZenithAppearancePreset.APPROVED
        assertTrue(p.liquidGlass)
        assertFalse(p.frostedGlass)
        assertEquals(0f, p.glassClarityLevel, 0f)
        assertFalse(p.reduceAnimation)
        assertTrue(p.liquidFlowMotion)
        assertFalse(p.reduceDynamicBlur)
        assertFalse(p.progressiveBlur)
        assertFalse(p.highPerformanceMode)
        assertTrue(p.canvasLiveBlurPanels)
        assertEquals("SYSTEM", p.themeMode)
        assertEquals("DEFAULT", p.appFont)
        assertEquals("RED", p.accentColor)
    }

    @Test fun presetRetainsSourceFloatPrecisionAndNonWatchGeometry() {
        val p = ZenithAppearancePreset.APPROVED
        assertEquals(0.7986394762992859f, p.custom.refractionWidth, 0f)
        assertEquals(0.9662677645683289f, p.custom.rim, 0f)
        assertEquals(-1f, p.custom.rainbow, 0f)
        assertEquals(0.20000000298023224f, p.indicator.restRefractionWidth, 0f)
        assertEquals(1.0189095735549927f, p.indicator.brightness, 0f)
        assertEquals(2.000732421875f, p.indicator.squash, 0f)
        assertEquals(23.5f, p.bar.tabIconSize, 0f)
        assertEquals(18f, p.bar.sideMargin, 0f)
        assertEquals(42.5f, p.bar.playerHeight, 0f)
    }

    @Test fun healthAndConnectionColorsRemainIndependentOfAccent() {
        val dark = ZenithColorTokens.forTheme(dark = true)
        assertEquals(Color(0xFFFF453A), dark.accent)
        assertEquals(Color(0xFF35D479), dark.connected)
        assertEquals(Color(0xFFFFAD32), dark.warning)
        assertEquals(Color(0xFFFF4655), dark.error)
    }
    @Test fun sharedInteractiveControlsKeepFortyEightDpMinimumTargets() {
        assertEquals(48, ZenithComponentMetrics.MIN_TOUCH_TARGET_DP)
    }
}

