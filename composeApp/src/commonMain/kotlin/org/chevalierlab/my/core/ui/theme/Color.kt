package org.chevalierlab.my.core.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/* Brand Core Tokens (DESIGN.md) */
val ChevaOrange = Color(0xFFEF8619)
val ChevaCream = Color(0xFFFEF9EE)
val ChevaEspresso = Color(0xFF401A0A)
val NeutralWhite = Color(0xFFFFFFFF)
val NeutralDark = Color(0xFF212121)

/* Material 3 Light Color Tokens (DESIGN.md) */
val LightPrimary = Color(0xFF914D00)
val LightOnPrimary = Color(0xFFFFFFFF)
val LightPrimaryContainer = Color(0xFFEF8619)
val LightOnPrimaryContainer = Color(0xFF401A0A)

val LightSecondary = Color(0xFF83532B)
val LightOnSecondary = Color(0xFFFFFFFF)
val LightSecondaryContainer = Color(0xFFFFE0C7)
val LightOnSecondaryContainer = Color(0xFF401A0A)

val LightTertiary = Color(0xFF006494)
val LightOnTertiary = Color(0xFFFFFFFF)
val LightTertiaryContainer = Color(0xFFCAE6FF)
val LightOnTertiaryContainer = Color(0xFF001E30)

val LightError = Color(0xFFBF0715)
val LightOnError = Color(0xFFFFFFFF)
val LightErrorContainer = Color(0xFFFFDAD6)
val LightOnErrorContainer = Color(0xFF93000B)

val LightSuccess = Color(0xFF006E2D)
val LightOnSuccess = Color(0xFFFFFFFF)
val LightSuccessContainer = Color(0xFFC5FFC8)
val LightOnSuccessContainer = Color(0xFF002109)

val LightInfo = Color(0xFF006398)
val LightOnInfo = Color(0xFFFFFFFF)
val LightInfoContainer = Color(0xFFCCE5FF)
val LightOnInfoContainer = Color(0xFF001D31)

val LightWarning = Color(0xFF904D00)
val LightOnWarning = Color(0xFFFFFFFF)
val LightWarningContainer = Color(0xFFFFDCC3)
val LightOnWarningContainer = Color(0xFF2F1500)

val LightBackground = Color(0xFFFFFFFF)
val LightOnBackground = Color(0xFF212121)
val LightSurface = Color(0xFFFFFFFF)
val LightSurfaceDim = Color(0xFFF3ECE6)
val LightSurfaceBright = Color(0xFFFFFFFF)
val LightSurfaceContainerLowest = Color(0xFFFFFFFF)
val LightSurfaceContainerLow = Color(0xFFFEF9EE)
val LightSurfaceContainer = Color(0xFFFFF3E4)
val LightSurfaceContainerHigh = Color(0xFFFCEAD6)
val LightSurfaceContainerHighest = Color(0xFFF5DEC7)
val LightOnSurface = Color(0xFF212121)
val LightSurfaceVariant = Color(0xFFF9E5D2)
val LightOnSurfaceVariant = Color(0xFF554335)

val LightOutline = Color(0xFF897363)
val LightOutlineVariant = Color(0xFFE3CFC0)
val LightInverseSurface = Color(0xFF312822)
val LightInverseOnSurface = Color(0xFFFEF9EE)
val LightInversePrimary = Color(0xFFFFB77E)
val LightShadow = Color(0xFF401A0A)
val LightScrim = Color(0xFF212121)

@Immutable
data class ChevaExtendedColors(
    val chevaOrange: Color = ChevaOrange,
    val chevaCream: Color = ChevaCream,
    val chevaEspresso: Color = ChevaEspresso,
    val success: Color = LightSuccess,
    val onSuccess: Color = LightOnSuccess,
    val successContainer: Color = LightSuccessContainer,
    val onSuccessContainer: Color = LightOnSuccessContainer,
    val info: Color = LightInfo,
    val onInfo: Color = LightOnInfo,
    val infoContainer: Color = LightInfoContainer,
    val onInfoContainer: Color = LightOnInfoContainer,
    val warning: Color = LightWarning,
    val onWarning: Color = LightOnWarning,
    val warningContainer: Color = LightWarningContainer,
    val onWarningContainer: Color = LightOnWarningContainer,
    val shadow: Color = LightShadow,
)

/* Legacy Primary Color Shades (kept for backwards compatibility) */
val Primary50 = ChevaCream
val Primary100 = Color(0xFFFDF1D7)
val Primary200 = Color(0xFFFADFAE)
val Primary300 = Color(0xFFF7C67A)
val Primary400 = Color(0xFFF3A444)
val Primary500 = ChevaOrange
val Primary600 = Color(0xFFE16F15)
val Primary700 = Color(0xFFBA5514)
val Primary800 = Color(0xFF944318)
val Primary900 = Color(0xFF783916)
val Primary950 = ChevaEspresso

/* Semantic Alert & Status Aliases */
val Success = LightSuccess
val Info = LightInfo
val Warning = LightWarning
val Error = LightError
val Disabled = Color(0xFFD8D8D8)
val ButtonDisabled = Color(0xFF879AC1)

/* Legacy Neutral Color Shades (kept for backwards compatibility) */
val Neutral900 = NeutralDark
val Neutral800 = Color(0xFF424242)
val Neutral700 = Color(0xFF616161)
val Neutral600 = Color(0xFF757575)
val Neutral500 = Color(0xFF9E9E9E)
val Neutral400 = Color(0xFFBDBDBD)
val Neutral300 = Color(0xFFE0E0E0)
val Neutral200 = Color(0xFFEEEEEE)
val Neutral100 = Color(0xFFF5F5F5)
val Neutral50 = NeutralWhite
