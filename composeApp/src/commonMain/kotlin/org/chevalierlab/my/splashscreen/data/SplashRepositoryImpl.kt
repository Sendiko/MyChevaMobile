package org.chevalierlab.my.splashscreen.data

import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.core.preferences.AppPreferences
import org.chevalierlab.my.splashscreen.data.datasource.SplashDataSource
import org.chevalierlab.my.splashscreen.domain.AppVersion
import org.chevalierlab.my.splashscreen.domain.SplashRepository

class SplashRepositoryImpl(
    private val appPreferences: AppPreferences,
    private val dataSource: SplashDataSource
): SplashRepository {
    override fun getToken(): Flow<String> {
        return appPreferences.getToken()
    }

    override suspend fun getLatestAppVersion(token: String): Result<AppVersion, DataError.Remote> {
        return when (val response = dataSource.getLatestAppVer(token)) {
            is Result.Success -> Result.Success(response.data.toDomain())
            is Result.Error -> Result.Error(response.error)
        }
    }
}