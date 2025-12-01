package org.chevalierlab.my.splashscreen.domain

import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result

interface SplashRepository {
    fun getToken(): Flow<String>

    suspend fun getLatestAppVersion(token: String): Result<AppVersion, DataError.Remote>
}