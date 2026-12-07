package io.github.batmancpu.watchcompanion

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ActivityGoalsCodecTest {
    @Test fun blankFieldsMeanGoalsAreUnset() {
        assertEquals(ActivityGoals(), ActivityGoalsCodec.parse("", " ", ""))
    }

    @Test fun unitsAreConvertedWithoutFloatingPointDrift() {
        assertEquals(ActivityGoals(steps = 8_000L, distanceMeters = 1_250L, calories = 420L),
            ActivityGoalsCodec.parse("8000", "1.250", "420"))
    }

    @Test fun rejectsZeroNegativeMalformedAndUnrepresentableGoals() {
        assertNull(ActivityGoalsCodec.parse("0", "", ""))
        assertNull(ActivityGoalsCodec.parse("-1", "", ""))
        assertNull(ActivityGoalsCodec.parse("1.5", "", ""))
        assertNull(ActivityGoalsCodec.parse("", "0", ""))
        assertNull(ActivityGoalsCodec.parse("", "-0.2", ""))
        assertNull(ActivityGoalsCodec.parse("", "0.0001", ""))
        assertNull(ActivityGoalsCodec.parse("", "999999999999999999999999", ""))
        assertNull(ActivityGoalsCodec.parse("", "", "1e3"))
    }
}
