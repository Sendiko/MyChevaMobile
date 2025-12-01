package org.chevalierlab.my.splashscreen.data.datasource

import io.ktor.client.*
import io.ktor.client.request.*
import org.chevalierlab.my.core.network.DEV_SERVER
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.core.network.utils.safeCall
import org.chevalierlab.my.splashscreen.data.dto.AppVersionsResponse

class SplashDataSourceImpl(
    private val client: HttpClient
): SplashDataSource {
    override suspend fun getLatestAppVer(token: String): Result<AppVersionsResponse, DataError.Remote> {
        return safeCall<AppVersionsResponse> {
            client.get("$DEV_SERVER/app-version") {
                bearerAuth(token)
            }
        }
    }
}