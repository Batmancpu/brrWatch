package io.github.batmancpu.watchcompanion

import org.junit.Assert.assertEquals
import org.junit.Test

class ActivityRingAnimationPolicyTest {
    @Test fun freshValidDataUsesStaggeredEntrance() {
        assertEquals(ActivityRingAnimationPlan(1_300, 100),
            ActivityRingAnimationPolicy.plan(false, false, 100))
        assertEquals(ActivityRingAnimationPlan(1_300, 160),
            ActivityRingAnimationPolicy.plan(false, false, 160))
        assertEquals(ActivityRingAnimationPlan(1_300, 220),
            ActivityRingAnimationPolicy.plan(false, false, 220))
    }

    @Test fun subsequentTargetsRetargetWithoutRepeatingEntranceDelay() {
        assertEquals(ActivityRingAnimationPlan(320, 0),
            ActivityRingAnimationPolicy.plan(true, false, 100))
    }

    @Test fun reducedMotionSnapsAndDoesNotWaitForStagger() {
        assertEquals(ActivityRingAnimationPlan(0, 0),
            ActivityRingAnimationPolicy.plan(false, true, 220))
        assertEquals(ActivityRingAnimationPlan(0, 0),
            ActivityRingAnimationPolicy.plan(true, true, 100))
    }

    @Test fun negativeStaggerIsClamped() {
        assertEquals(ActivityRingAnimationPlan(1_300, 0),
            ActivityRingAnimationPolicy.plan(false, false, -20))
    }
}
