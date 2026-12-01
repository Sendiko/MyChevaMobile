package org.chevalierlab.my.core.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val MyChevaColorScheme = lightColorScheme(
    primary = LightPrimary,
    onPrimary = LightOnPrimary,
    primaryContainer = LightPrimaryContainer,
    onPrimaryContainer = LightOnPrimaryContainer,
    secondary = LightSecondary,
    onSecondary = LightOnSecondary,
    secondaryContainer = LightSecondaryContainer,
    onSecondaryContainer = LightOnSecondaryContainer,
    tertiary = LightTertiary,
    onTertiary = LightOnTertiary,
    tertiaryContainer = LightTertiaryContainer,
    onTertiaryContainer = LightOnTertiaryContainer,
    error = LightError,
    onError = LightOnError,
    errorContainer = LightErrorContainer,
    onErrorContainer = LightOnErrorContainer,
    background = LightBackground,
    onBackground = LightOnBackground,
    surface = LightSurface,
    onSurface = LightOnSurface,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightOnSurfaceVariant,
    surfaceDim = LightSurfaceDim,
    surfaceBright = LightSurfaceBright,
    surfaceContainerLowest = LightSurfaceContainerLowest,
    surfaceContainerLow = LightSurfaceContainerLow,
    surfaceContainer = LightSurfaceContainer,
    surfaceContainerHigh = LightSurfaceContainerHigh,
    surfaceContainerHighest = LightSurfaceContainerHighest,
    outline = LightOutline,
    outlineVariant = LightOutlineVariant,
    inverseSurface = LightInverseSurface,
    inverseOnSurface = LightInverseOnSurface,
    inversePrimary = LightInversePrimary,
    scrim = LightScrim,
)

val LocalChevaColors = staticCompositionLocalOf { ChevaExtendedColors() }

val LocalChevaTypography = staticCompositionLocalOf {
    ChevaExtendedTypography(
        displayMdMobile = TextStyle(
            fontWeight = FontWeight.Bold,
            fontSize = 28.sp,
            lineHeight = 36.sp,
            letterSpacing = (-0.25).sp,
        ),
        monoSm = TextStyle(
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Medium,
            fontSize = 12.sp,
            lineHeight = 16.sp,
            letterSpacing = 0.sp,
        ),
    )
}

object ChevaTheme {
    val colors: ChevaExtendedColors
        @Composable
        @ReadOnlyComposable
        get() = LocalChevaColors.current

    val typography: ChevaExtendedTypography
        @Composable
        @ReadOnlyComposable
        get() = LocalChevaTypography.current

    val spacing: ChevaSpacing = ChevaSpacing
    val shapes: ChevaShapes = ChevaShapes
    val motion: ChevaMotion = ChevaMotion
    val elevation: ChevaElevation = ChevaElevation
}

@Composable
internal fun MyChevaThemeContent(
    content: @Composable () -> Unit
) {
    val poppinsFamily = PoppinsFamily()
    val typography = PoppinsTypography()
    val extendedTypography = chevaExtendedTypography(poppinsFamily)
    val extendedColors = ChevaExtendedColors()

    CompositionLocalProvider(
        LocalChevaColors provides extendedColors,
        LocalChevaTypography provides extendedTypography,
    ) {
        MaterialTheme(
            colorScheme = MyChevaColorScheme,
            typography = typography,
            shapes = MyChevaShapes,
            content = content,
        )
    }
}

@Composable
expect fun MyChevaTheme(
    content: @Composable () -> Unit
)
