package org.chevalierlab.my.core.ui.theme

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.EaseOut
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.tween

/**
 * Motion & micro-interaction tokens from DESIGN.md.
 */
object ChevaMotion {
    const val StateChangeDurationMs: Int = 120
    const val SurfaceEnterDurationMs: Int = 250
    const val SurfaceExitDurationMs: Int = 180

    val StateChangeEasing = EaseOut
    val SurfaceEnterEasing = CubicBezierEasing(0.2f, 0f, 0f, 1f)
    val SurfaceExitEasing = CubicBezierEasing(0.3f, 0f, 1f, 1f)

    fun <T> stateChangeSpec(): FiniteAnimationSpec<T> = tween(
        durationMillis = StateChangeDurationMs,
        delayMillis = 0,
        easing = StateChangeEasing,
    )

    fun <T> surfaceEnterSpec(): FiniteAnimationSpec<T> = tween(
        durationMillis = SurfaceEnterDurationMs,
        delayMillis = 0,
        easing = SurfaceEnterEasing,
    )

    fun <T> surfaceExitSpec(): FiniteAnimationSpec<T> = tween(
        durationMillis = SurfaceExitDurationMs,
        delayMillis = 0,
        easing = SurfaceExitEasing,
    )
}
