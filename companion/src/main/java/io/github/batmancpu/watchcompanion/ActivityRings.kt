package io.github.batmancpu.watchcompanion

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import java.math.BigInteger
import java.text.NumberFormat
import java.util.Locale
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.roundToLong

internal data class ActivityRingProgress(
    val fraction: Float,
    val percentLabel: String,
    val overGoal: Boolean
)

internal object ActivityRingMath {
    fun progress(value: Long?, goal: Long?): ActivityRingProgress? {
        if (value == null || goal == null || value < 0L || goal <= 0L) return null
        val valueInteger = BigInteger.valueOf(value)
        val goalInteger = BigInteger.valueOf(goal)
        val percent = valueInteger.multiply(BigInteger.valueOf(100L))
            .add(goalInteger.divide(BigInteger.valueOf(2L)))
            .divide(goalInteger)
        val fraction = (value.toDouble() / goal.toDouble()).coerceIn(0.0, 1.0).toFloat()
        return ActivityRingProgress(
            fraction = fraction,
            percentLabel = percent.toString(),
            overGoal = valueInteger > goalInteger
        )
    }
}

@Composable
internal fun rememberAnimatedActivityValue(
    target: Long?,
    sessionKey: String,
    entranceDelayMs: Int,
    reduceMotion: Boolean,
    foreground: Boolean
): Long? {
    var displayed by androidx.compose.runtime.saveable.rememberSaveable(sessionKey) {
        androidx.compose.runtime.mutableStateOf<Long?>(null)
    }
    var hasAnimatedValidData by androidx.compose.runtime.saveable.rememberSaveable(sessionKey) {
        androidx.compose.runtime.mutableStateOf(false)
    }
    androidx.compose.runtime.LaunchedEffect(target, reduceMotion, foreground) {
        if (target == null) {
            if (!hasAnimatedValidData) displayed = null
        } else if (!foreground) {
            displayed = target
            hasAnimatedValidData = true
        } else {
            val plan = ActivityRingAnimationPolicy.plan(
                hasAnimatedValidData = hasAnimatedValidData,
                reduceMotion = reduceMotion,
                entranceDelayMs = entranceDelayMs
            )
            val start = displayed ?: 0L
            hasAnimatedValidData = true
            if (plan.durationMillis == 0 || start == target) {
                displayed = target
            } else {
                androidx.compose.animation.core.Animatable(0f).animateTo(
                    targetValue = 1f,
                    animationSpec = androidx.compose.animation.core.tween(
                        durationMillis = plan.durationMillis,
                        delayMillis = plan.delayMillis
                    )
                ) {
                    displayed = (start.toDouble() + (target.toDouble() - start.toDouble()) * value)
                        .roundToLong()
                }
            }
        }
    }
    return displayed
}

@Composable
private fun rememberAnimatedRingProgress(
    target: Float?,
    sessionKey: String,
    entranceDelayMs: Int,
    reduceMotion: Boolean,
    foreground: Boolean
): Float {
    var displayed by androidx.compose.runtime.saveable.rememberSaveable(sessionKey) {
        androidx.compose.runtime.mutableFloatStateOf(0f)
    }
    var hasAnimatedValidData by androidx.compose.runtime.saveable.rememberSaveable(sessionKey) {
        androidx.compose.runtime.mutableStateOf(false)
    }
    androidx.compose.runtime.LaunchedEffect(target, reduceMotion, foreground) {
        if (target == null) {
            if (!hasAnimatedValidData) displayed = 0f
        } else if (!foreground) {
            displayed = target
            hasAnimatedValidData = true
        } else {
            val plan = ActivityRingAnimationPolicy.plan(
                hasAnimatedValidData = hasAnimatedValidData,
                reduceMotion = reduceMotion,
                entranceDelayMs = entranceDelayMs
            )
            hasAnimatedValidData = true
            if (plan.durationMillis == 0 || kotlin.math.abs(displayed - target) < 0.0001f) {
                displayed = target
            } else {
                androidx.compose.animation.core.Animatable(displayed).animateTo(
                    targetValue = target,
                    animationSpec = androidx.compose.animation.core.tween(
                        durationMillis = plan.durationMillis,
                        delayMillis = plan.delayMillis
                    )
                ) { displayed = value }
            }
        }
    }
    return displayed
}

private data class ActivityRingLayer(
    val label: String,
    val valueDescription: String,
    val radiusDp: Float,
    val progress: ActivityRingProgress?,
    val track: Color,
    val colors: List<Color>
)

@Composable
internal fun ActivityRings(
    steps: Long?,
    distanceMeters: Long?,
    calories: Long?,
    sessionKey: String,
    reduceMotion: Boolean,
    foreground: Boolean,
    stepGoal: Long? = null,
    distanceGoalMeters: Long? = null,
    calorieGoal: Long? = null
) {
    val numberFormat = NumberFormat.getIntegerInstance()
    val distance = distanceMeters?.let {
        String.format(Locale.getDefault(), "%.2f km", it / 1000.0)
    } ?: "no reading"
    val stepText = steps?.let { numberFormat.format(it) + " steps" } ?: "no reading"
    val calorieText = calories?.let { numberFormat.format(it) + " kcal" } ?: "no reading"
    fun ringStatus(value: String, goal: Long?, progress: ActivityRingProgress?): String =
        when {
            goal == null -> "$value, local goal not set; track only."
            progress == null -> "$value, goal configured but reading unavailable."
            else -> "$value, ${progress.percentLabel}% of local goal" +
                if (progress.overGoal) ", goal exceeded." else "."
        }
    val stepProgress = ActivityRingMath.progress(steps, stepGoal)
    val energyProgress = ActivityRingMath.progress(calories, calorieGoal)
    val distanceProgress = ActivityRingMath.progress(distanceMeters, distanceGoalMeters)
    val visibleStepProgress = rememberAnimatedRingProgress(stepProgress?.fraction, sessionKey + ":steps", 100, reduceMotion, foreground)
    val visibleEnergyProgress = rememberAnimatedRingProgress(energyProgress?.fraction, sessionKey + ":energy", 160, reduceMotion, foreground)
    val visibleDistanceProgress = rememberAnimatedRingProgress(distanceProgress?.fraction, sessionKey + ":distance", 220, reduceMotion, foreground)
    val description = listOf(
        "Outer ring, steps: " + ringStatus(stepText, stepGoal, stepProgress),
        "Middle ring, energy: " + ringStatus(calorieText, calorieGoal, energyProgress),
        "Inner ring, distance: " + ringStatus(distance, distanceGoalMeters, distanceProgress)
    ).joinToString(" ")
    val layers = listOf(
        ActivityRingLayer(
            label = "Steps", valueDescription = stepText, radiusDp = 116f,
            progress = stepProgress?.copy(fraction = visibleStepProgress), track = Color(0xFF40101D),
            colors = listOf(Color(0xFFFF375F), Color(0xFFFF1654), Color(0xFFFF0038))
        ),
        ActivityRingLayer(
            label = "Energy", valueDescription = calorieText, radiusDp = 84f,
            progress = energyProgress?.copy(fraction = visibleEnergyProgress), track = Color(0xFF293B09),
            colors = listOf(Color(0xFFD4FF00), Color(0xFFA8FF00), Color(0xFF70E800))
        ),
        ActivityRingLayer(
            label = "Distance", valueDescription = distance, radiusDp = 52f,
            progress = distanceProgress?.copy(fraction = visibleDistanceProgress), track = Color(0xFF073638),
            colors = listOf(Color(0xFF00E5D4), Color(0xFF00D6E7), Color(0xFF00B8D4))
        )
    )
    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
        Canvas(Modifier.size(280.dp).semantics { contentDescription = description }) {
            val centerPoint = Offset(size.width / 2f, size.height / 2f)
            val strokeWidth = 28.dp.toPx()
            layers.forEach { layer ->
                val radius = layer.radiusDp.dp.toPx()
                drawCircle(
                    color = layer.track,
                    radius = radius,
                    center = centerPoint,
                    style = Stroke(width = strokeWidth)
                )
                val progress = layer.progress ?: return@forEach
                if (progress.fraction <= 0f) return@forEach
                val sweep = progress.fraction * 360f
                val brush = Brush.sweepGradient(layer.colors, centerPoint)
                drawArc(
                    brush = brush,
                    startAngle = -90f,
                    sweepAngle = sweep,
                    useCenter = false,
                    topLeft = Offset(centerPoint.x - radius, centerPoint.y - radius),
                    size = Size(radius * 2f, radius * 2f),
                    style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                )
                if (progress.overGoal) {
                    val radians = Math.toRadians((-90f + sweep).toDouble())
                    val endpoint = Offset(
                        centerPoint.x + cos(radians).toFloat() * radius,
                        centerPoint.y + sin(radians).toFloat() * radius
                    )
                    drawCircle(
                        color = Color.White,
                        radius = strokeWidth * 0.14f,
                        center = endpoint
                    )
                }
            }
        }
        Text("ACTIVITY", color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.labelSmall)
    }
}
