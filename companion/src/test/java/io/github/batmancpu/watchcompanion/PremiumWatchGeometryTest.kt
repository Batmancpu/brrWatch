package io.github.batmancpu.watchcompanion

import org.junit.Assert.assertEquals
import org.junit.Test

class PremiumWatchGeometryTest {
    @Test fun defaultScreenRatioMatchesVerifiedDisplayProfile() {
        assertEquals(240, PremiumWatchGeometry.DISPLAY_WIDTH_PX)
        assertEquals(286, PremiumWatchGeometry.DISPLAY_HEIGHT_PX)
        assertEquals(120f / 143f, 240f / 286f, 0f)
    }

    @Test fun rendererScalesDisplayHeightWithoutChangingAspectRatio() {
        assertEquals(228.8f, PremiumWatchGeometry.displayHeightForWidth(192f), 0.001f)
        assertEquals(114.4f, PremiumWatchGeometry.displayHeightForWidth(96f), 0.001f)
    }

    @Test fun rendererHonorsAReportedDisplayProfile() {
        assertEquals(195.0f, PremiumWatchGeometry.displayHeightForWidth(160f, 256, 312), 0.001f)
    }
}
