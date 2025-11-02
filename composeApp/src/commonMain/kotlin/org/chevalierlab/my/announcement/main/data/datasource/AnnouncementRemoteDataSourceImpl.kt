package org.chevalierlab.my.announcement.main.data.datasource

import io.ktor.client.HttpClient
import io.ktor.client.request.bearerAuth
import io.ktor.client.request.get
import org.chevalierlab.my.announcement.main.data.dto.AnnouncementResponse
import org.chevalierlab.my.core.network.LIVE_SERVER
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.core.network.utils.safeCall

class AnnouncementRemoteDataSourceImpl(
    private val client: HttpClient
): AnnouncementRemoteDataSource {
    override suspend fun getAnnouncements(token: String): Result<AnnouncementResponse, DataError.Remote> {
        return safeCall<AnnouncementResponse> {
            client.get("$LIVE_SERVER/announcement") {
                bearerAuth(token)
            }
        }
    }
}