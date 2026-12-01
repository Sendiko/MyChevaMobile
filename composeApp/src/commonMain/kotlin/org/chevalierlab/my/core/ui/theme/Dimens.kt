package org.chevalierlab.my.core.ui.theme

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

object ChevaSpacing {
    val gutterXs: Dp = 4.dp
    val gutterSm: Dp = 8.dp
    val gutterMd: Dp = 12.dp
    val gutterLg: Dp = 16.dp
    val gutterXl: Dp = 24.dp
    val pageMargin: Dp = 20.dp
    val section: Dp = 32.dp
    val minTouchTarget: Dp = 48.dp
}

object ChevaElevation {
    const val SubtleAlpha: Float = 0.06f
    const val AmbientAlpha: Float = 0.08f
    const val EmphasisAlpha: Float = 0.10f

    val None: Dp = 0.dp
    val Subtle: Dp = 2.dp
    val Card: Dp = 6.dp
    val Featured: Dp = 10.dp
    val Modal: Dp = 16.dp
}

/**
 * Applies soft ambient elevation tinted with warm espresso (#401A0A) as specified in DESIGN.md.
 */
fun Modifier.chevaShadow(
    elevation: Dp = ChevaElevation.Card,
    shape: Shape = ChevaShapes.Md,
    shadowColor: Color = LightShadow,
    alpha: Float = ChevaElevation.AmbientAlpha,
): Modifier {
    val tinted = shadowColor.copy(alpha = alpha)
    return shadow(
        elevation = elevation,
        shape = shape,
        ambientColor = tinted,
        spotColor = tinted,
    )
}
