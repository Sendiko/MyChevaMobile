package org.chevalierlab.my

import androidx.compose.ui.window.ComposeUIViewController
import org.chevalierlab.my.core.App
import org.chevalierlab.my.core.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) { App() }