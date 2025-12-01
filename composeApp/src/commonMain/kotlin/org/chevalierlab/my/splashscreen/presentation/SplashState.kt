package org.chevalierlab.my.splashscreen.presentation

import org.chevalierlab.my.splashscreen.domain.AppVersion

data class SplashScreenState(
    val token: String = "",
    val appVersion: AppVersion? = null,
    val isLoading: Boolean = true
)
