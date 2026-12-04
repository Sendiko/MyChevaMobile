package org.chevalierlab.my.meeting.core.data.datasource

import io.ktor.client.*
import io.ktor.client.request.*
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.core.network.utils.safeCall
import org.chevalierlab.my.meeting.core.data.dto.GetMeetingResponse
import org.chevalierlab.my.meeting.core.data.dto.GetMeetingsResponse

class MeetingDataSourceImpl(
    private val client: HttpClient
): MeetingDataSource {
    override suspend fun getMeetings(token: String): Result<GetMeetingsResponse, DataError.Remote> {
        return safeCall<GetMeetingsResponse> {
            client.get("events?per_page=100") {
                bearerAuth(token)
            }
        }
    }

    override suspend fun getMeeting(
        token: String,
        eventId: String
    ): Result<GetMeetingResponse, DataError.Remote> {
        return safeCall<GetMeetingResponse> {
            client.get("events/$eventId") {
                bearerAuth(token)
            }
        }
    }
}
