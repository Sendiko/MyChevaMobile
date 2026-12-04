package org.chevalierlab.my.announcement.core.data.datasource

import io.ktor.client.*
import io.ktor.client.request.*
import org.chevalierlab.my.announcement.core.data.dto.AnnouncementResponse
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.core.network.utils.safeCall

class AnnouncementRemoteDataSourceImpl(
    private val client: HttpClient
): AnnouncementRemoteDataSource {
    override suspend fun getAnnouncements(token: String): Result<AnnouncementResponse, DataError.Remote> {
        return safeCall<AnnouncementResponse> {
            client.get("announcements") {
                bearerAuth(token)
            }
        }
    }
}
