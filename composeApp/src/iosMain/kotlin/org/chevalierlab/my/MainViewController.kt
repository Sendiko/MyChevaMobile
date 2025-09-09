package org.chevalierlab.my

import androidx.compose.ui.window.ComposeUIViewController
import org.chevalierlab.my.core.App
import org.chevalierlab.my.core.di.initKoin
import org.chevalierlab.my.core.ui.theme.MyChevaTheme

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) {
    MyChevaTheme { App() }
}