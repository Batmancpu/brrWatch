package io.github.batmancpu.watchcompanion

import android.content.SharedPreferences
import java.math.BigDecimal
import java.math.RoundingMode

internal data class ActivityGoals(
    val steps: Long? = null,
    val distanceMeters: Long? = null,
    val calories: Long? = null
)

internal object ActivityGoalsCodec {
    fun parse(stepsText: String, distanceKmText: String, caloriesText: String): ActivityGoals? {
        val steps = optionalPositiveLong(stepsText) ?: if (stepsText.isBlank()) null else return null
        val calories = optionalPositiveLong(caloriesText) ?: if (caloriesText.isBlank()) null else return null
        val distance = if (distanceKmText.isBlank()) null else {
            val decimal = distanceKmText.trim().toBigDecimalOrNull() ?: return null
            if (!distanceKmText.trim().matches(Regex("""[0-9]+(?:[.][0-9]{1,3})?"""))) return null
            if (decimal <= BigDecimal.ZERO) return null
            try {
                decimal.setScale(3, RoundingMode.UNNECESSARY).movePointRight(3).longValueExact()
            } catch (_: ArithmeticException) {
                return null
            }
        }
        return ActivityGoals(steps, distance, calories)
    }

    private fun optionalPositiveLong(text: String): Long? {
        if (text.isBlank()) return null
        return text.trim().toLongOrNull()?.takeIf { it > 0L }
    }
}

internal object ActivityGoalsStore {
    private const val STEPS = "steps"
    private const val DISTANCE_METERS = "distance_meters"
    private const val CALORIES = "calories"

    fun read(preferences: SharedPreferences): ActivityGoals = ActivityGoals(
        steps = preferences.takeIf { it.contains(STEPS) }?.getLong(STEPS, 0L)?.takeIf { it > 0L },
        distanceMeters = preferences.takeIf { it.contains(DISTANCE_METERS) }?.getLong(DISTANCE_METERS, 0L)?.takeIf { it > 0L },
        calories = preferences.takeIf { it.contains(CALORIES) }?.getLong(CALORIES, 0L)?.takeIf { it > 0L }
    )

    fun write(preferences: SharedPreferences, goals: ActivityGoals) {
        preferences.edit().apply {
            if (goals.steps == null) remove(STEPS) else putLong(STEPS, goals.steps)
            if (goals.distanceMeters == null) remove(DISTANCE_METERS) else putLong(DISTANCE_METERS, goals.distanceMeters)
            if (goals.calories == null) remove(CALORIES) else putLong(CALORIES, goals.calories)
            apply()
        }
    }
}
