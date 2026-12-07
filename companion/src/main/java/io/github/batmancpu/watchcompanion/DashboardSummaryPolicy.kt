package io.github.batmancpu.watchcompanion

internal object DashboardSummaryPolicy {
    fun timeSyncLabel(enabled: Boolean, pending: Boolean, result: String): String {
        if (pending) return "Sending"
        return when {
            result.startsWith("Watch ACK received") -> "ACK · verify watch display"
            result.contains("reported rejection", ignoreCase = true) -> "Rejected"
            result.contains("Timed out", ignoreCase = true) ||
                result.contains("acceptance unknown", ignoreCase = true) -> "Unconfirmed"
            result.contains("awaiting", ignoreCase = true) -> "Awaiting reply"
            result == "Not attempted" -> if (enabled) "On · not run" else "Off"
            enabled -> "On · unconfirmed"
            else -> "Off"
        }
    }
}
