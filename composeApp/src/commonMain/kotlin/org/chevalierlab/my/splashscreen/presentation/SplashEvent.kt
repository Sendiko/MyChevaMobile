package org.chevalierlab.my.splashscreen.presentation

sealed interface SplashEvent {
    data object OnGetLatestAppVersion: SplashEvent
}