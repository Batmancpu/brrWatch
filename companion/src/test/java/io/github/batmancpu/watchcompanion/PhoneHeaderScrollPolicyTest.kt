package io.github.batmancpu.watchcompanion

import org.junit.Assert.assertEquals
import org.junit.Test

class PhoneHeaderScrollPolicyTest {
    @Test fun titleFadeStartsAtRestAndSettlesAtBoundedAlpha() {
        assertEquals(1f, PhoneHeaderScrollPolicy.titleOpacity(0, 160f, false), 0f)
        assertEquals(.92f, PhoneHeaderScrollPolicy.titleOpacity(80, 160f, false), .0001f)
        assertEquals(.84f, PhoneHeaderScrollPolicy.titleOpacity(160, 160f, false), .0001f)
        assertEquals(.84f, PhoneHeaderScrollPolicy.titleOpacity(800, 160f, false), .0001f)
    }

    @Test fun reducedMotionAndInvalidDistanceKeepTitleVisible() {
        assertEquals(1f, PhoneHeaderScrollPolicy.titleOpacity(120, 160f, true), 0f)
        assertEquals(1f, PhoneHeaderScrollPolicy.titleOpacity(120, 0f, false), 0f)
        assertEquals(1f, PhoneHeaderScrollPolicy.titleOpacity(-10, 160f, false), 0f)
    }
}
