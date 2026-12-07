package io.github.batmancpu.watchcompanion

internal data class ActivityRingAnimationPlan(
    val durationMillis: Int,
    val delayMillis: Int
)

internal object ActivityRingAnimationPolicy {
    const val ENTRANCE_DURATION_MS = 1_300
    const val RETARGET_DURATION_MS = 320

    fun plan(hasAnimatedValidData: Boolean, reduceMotion: Boolean, entranceDelayMs: Int): ActivityRingAnimationPlan =
        when {
            reduceMotion -> ActivityRingAnimationPlan(0, 0)
            !hasAnimatedValidData -> ActivityRingAnimationPlan(
                ENTRANCE_DURATION_MS,
                entranceDelayMs.coerceAtLeast(0)
            )
            else -> ActivityRingAnimationPlan(RETARGET_DURATION_MS, 0)
        }
}
