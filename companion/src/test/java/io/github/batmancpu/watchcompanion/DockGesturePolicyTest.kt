package io.github.batmancpu.watchcompanion

import org.junit.Assert.assertEquals
import org.junit.Test

class DockGesturePolicyTest {
    @Test fun mapsPointerPositionToClampedTabSteps() {
        assertEquals(0f, DockGesturePolicy.indexAt(-20f, 25f, 4), 0f)
        assertEquals(.5f, DockGesturePolicy.indexAt(12.5f, 25f, 4), 0f)
        assertEquals(3f, DockGesturePolicy.indexAt(200f, 25f, 4), 0f)
    }

    @Test fun releaseSnapsToNearestValidTab() {
        assertEquals(0, DockGesturePolicy.snapIndex(.49f, 4))
        assertEquals(1, DockGesturePolicy.snapIndex(.51f, 4))
        assertEquals(2, DockGesturePolicy.snapIndex(1.5f, 4))
        assertEquals(3, DockGesturePolicy.snapIndex(20f, 4))
    }

    @Test fun degenerateDockAlwaysSelectsOnlyAvailableTab() {
        assertEquals(0f, DockGesturePolicy.indexAt(100f, 0f, 1), 0f)
        assertEquals(0, DockGesturePolicy.snapIndex(8f, 1))
        assertEquals(0, DockGesturePolicy.snapIndex(8f, 0))
    }
}
