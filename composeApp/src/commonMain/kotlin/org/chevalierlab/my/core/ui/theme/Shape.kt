package org.chevalierlab.my.core.ui.theme

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

/**
 * Material 3 shape tokens defined in DESIGN.md:
 * - sm (extraSmall): 8dp
 * - DEFAULT (small): 12dp
 * - md (medium): 16dp — standard cards, inputs, and buttons
 * - lg (large): 20dp
 * - xl (extraLarge): 24dp — featured hero cards, bottom sheets, and modals
 */
val MyChevaShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(24.dp),
)

object ChevaShapes {
    val Sm: Shape = RoundedCornerShape(8.dp)
    val Default: Shape = RoundedCornerShape(12.dp)
    val Md: Shape = RoundedCornerShape(16.dp)
    val Lg: Shape = RoundedCornerShape(20.dp)
    val Xl: Shape = RoundedCornerShape(24.dp)
    val SheetTop: Shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
    val Full: Shape = CircleShape
}
