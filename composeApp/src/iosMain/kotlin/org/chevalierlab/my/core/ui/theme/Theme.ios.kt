package org.chevalierlab.my.core.ui.theme

import androidx.compose.runtime.Composable

@Composable
actual fun MyChevaTheme(content: @Composable (() -> Unit)) {
    MyChevaThemeContent(content = content)
}
