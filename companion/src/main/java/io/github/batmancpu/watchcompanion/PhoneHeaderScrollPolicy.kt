package io.github.batmancpu.watchcompanion

internal object PhoneHeaderScrollPolicy {
    fun titleOpacity(scrollPx: Int, fadeDistancePx: Float, reduceMotion: Boolean): Float {
        if (reduceMotion || fadeDistancePx <= 0f) return 1f
        return (1f - (scrollPx.coerceAtLeast(0) / fadeDistancePx).coerceIn(0f, 1f) * .16f)
            .coerceIn(.84f, 1f)
    }
}
