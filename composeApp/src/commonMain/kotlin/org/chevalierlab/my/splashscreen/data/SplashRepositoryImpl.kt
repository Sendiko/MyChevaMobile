package org.chevalierlab.my.splashscreen.data

import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.core.preferences.AppPreferences
import org.chevalierlab.my.splashscreen.domain.SplashRepository

class SplashRepositoryImpl(
    private val appPreferences: AppPreferences,
): SplashRepository {
    override fun getToken(): Flow<String> {
        return appPreferences.getToken()
    }
}