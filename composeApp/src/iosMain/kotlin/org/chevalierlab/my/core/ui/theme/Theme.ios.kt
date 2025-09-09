package org.chevalierlab.my.core.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

@Composable
actual fun MyChevaTheme(content: @Composable (() -> Unit)) {
    MaterialTheme(
        colorScheme = MyChevaColorScheme,
        typography = PoppinsTypography()
    ) {
        content()
    }
}