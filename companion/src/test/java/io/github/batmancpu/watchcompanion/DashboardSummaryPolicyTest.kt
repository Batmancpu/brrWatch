package io.github.batmancpu.watchcompanion

import org.junit.Assert.assertEquals
import org.junit.Test

class DashboardSummaryPolicyTest {
    @Test fun separatesTimeSyncPreferenceFromDeliveryEvidence() {
        assertEquals("Off", DashboardSummaryPolicy.timeSyncLabel(false, false, "Not attempted"))
        assertEquals("On · not run", DashboardSummaryPolicy.timeSyncLabel(true, false, "Not attempted"))
        assertEquals("Sending", DashboardSummaryPolicy.timeSyncLabel(true, true, "Awaiting GATT result"))
        assertEquals("ACK · verify watch display", DashboardSummaryPolicy.timeSyncLabel(true, false,
            "Watch ACK received. Check the displayed time to confirm."))
        assertEquals("Unconfirmed", DashboardSummaryPolicy.timeSyncLabel(true, false,
            "Timed out; watch acceptance unknown. Reconnect before retrying."))
        assertEquals("Rejected", DashboardSummaryPolicy.timeSyncLabel(false, false,
            "Watch reported rejection."))
    }
}
