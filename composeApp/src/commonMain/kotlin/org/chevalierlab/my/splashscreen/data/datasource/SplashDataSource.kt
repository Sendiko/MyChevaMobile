package org.chevalierlab.my.splashscreen.data.datasource

import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.splashscreen.data.dto.AppVersionsResponse

interface SplashDataSource {
    suspend fun getLatestAppVer(token: String): Result<AppVersionsResponse, DataError.Remote>
}