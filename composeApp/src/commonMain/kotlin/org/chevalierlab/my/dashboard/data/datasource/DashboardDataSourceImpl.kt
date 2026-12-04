package org.chevalierlab.my.dashboard.data.datasource

import io.ktor.client.*
import io.ktor.client.request.*
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.core.network.utils.safeCall
import org.chevalierlab.my.meeting.core.data.dto.GetMeetingsResponse
import org.chevalierlab.my.profile.data.dto.getuser.GetUserResponse

class DashboardDataSourceImpl(
    private val client: HttpClient
) : DashboardDataSource {
    override suspend fun getUser(
        token: String,
        id: String
    ): Result<GetUserResponse, DataError.Remote> {
        return safeCall<GetUserResponse> {
            client.get("users/$id") {
                bearerAuth(token)
            }
        }
    }

    override suspend fun getMeetings(token: String): Result<GetMeetingsResponse, DataError.Remote> {
        return safeCall<GetMeetingsResponse> {
            client.get("events?per_page=100") {
                bearerAuth(token)
            }
        }
    }
}
