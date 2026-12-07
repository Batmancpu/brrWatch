package io.github.batmancpu.watchcompanion

import java.math.BigInteger
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ActivityRingMathTest {
    @Test fun absentOrInvalidValuesDoNotCreateProgress() {
        assertNull(ActivityRingMath.progress(null, 100L))
        assertNull(ActivityRingMath.progress(10L, null))
        assertNull(ActivityRingMath.progress(-1L, 100L))
        assertNull(ActivityRingMath.progress(10L, 0L))
        assertNull(ActivityRingMath.progress(10L, -1L))
    }

    @Test fun validProgressIsCalculatedAndBounded() {
        assertEquals(0f, ActivityRingMath.progress(0L, 100L)!!.fraction, 0f)
        assertEquals("0", ActivityRingMath.progress(0L, 100L)!!.percentLabel)
        assertEquals(.5f, ActivityRingMath.progress(50L, 100L)!!.fraction, 0.0001f)
        assertEquals("50", ActivityRingMath.progress(50L, 100L)!!.percentLabel)
        assertEquals(1f, ActivityRingMath.progress(100L, 100L)!!.fraction, 0f)
        assertEquals("100", ActivityRingMath.progress(100L, 100L)!!.percentLabel)
        assertFalse(ActivityRingMath.progress(100L, 100L)!!.overGoal)
    }

    @Test fun overGoalRetainsExactPercentButNeverExceedsRingBounds() {
        val result = ActivityRingMath.progress(250L, 100L)!!
        assertEquals("250", result.percentLabel)
        assertEquals(1f, result.fraction, 0f)
        assertTrue(result.overGoal)
    }

    @Test fun extremeLongValuesDoNotOverflowPercentageMath() {
        val result = ActivityRingMath.progress(Long.MAX_VALUE, 1L)!!
        assertEquals(BigInteger.valueOf(Long.MAX_VALUE).multiply(BigInteger.valueOf(100L)).toString(),
            result.percentLabel)
        assertEquals(1f, result.fraction, 0f)
        assertTrue(result.overGoal)
    }
}
