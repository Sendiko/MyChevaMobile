package org.chevalierlab.my.core.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = Primary500,
    secondary = Primary200,
    tertiary = Primary800,
    background = Neutral50,
    surface = Neutral50,
    onPrimary = Neutral50,
    onSecondary = Neutral900,
    onTertiary = Neutral50,
    onBackground = Neutral900,
    onSurface = Neutral50,
    error = Error,
    onError = Neutral50,
)

@Composable
fun MyChevaTheme(
    content: @Composable () -> Unit
) {
    val colorScheme = LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = PoppinsTypography(),
        content = content
    )
}