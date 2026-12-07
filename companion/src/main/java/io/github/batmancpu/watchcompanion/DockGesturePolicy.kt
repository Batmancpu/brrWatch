package io.github.batmancpu.watchcompanion

import kotlin.math.roundToInt

internal object DockGesturePolicy {
    fun indexAt(x: Float, tabWidth: Float, count: Int): Float {
        if (count <= 1 || tabWidth <= 0f) return 0f
        return (x / tabWidth).coerceIn(0f, (count - 1).toFloat())
    }

    fun snapIndex(position: Float, count: Int): Int {
        if (count <= 1) return 0
        return position.roundToInt().coerceIn(0, count - 1)
    }
}
