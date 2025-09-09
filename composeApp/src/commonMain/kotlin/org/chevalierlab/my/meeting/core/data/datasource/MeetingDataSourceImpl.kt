package org.chevalierlab.my.meeting.core.data.datasource

import io.ktor.client.HttpClient
import io.ktor.client.request.bearerAuth
import io.ktor.client.request.get
import org.chevalierlab.my.core.network.LIVE_SERVER
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.core.network.utils.safeCall
import org.chevalierlab.my.core.preferences.AppPreferences
import org.chevalierlab.my.meeting.core.data.dto.GetMeetingResponse
import org.chevalierlab.my.meeting.core.data.dto.GetMeetingsResponse

class MeetingDataSourceImpl(
    private val client: HttpClient
): MeetingDataSource {
    override suspend fun getMeetings(token: String): Result<GetMeetingsResponse, DataError.Remote> {
        return safeCall<GetMeetingsResponse> {
            client.get("$LIVE_SERVER/event") {
                bearerAuth(token)
            }
        }
    }

    override suspend fun getMeeting(
        token: String,
        eventId: String
    ): Result<GetMeetingResponse, DataError.Remote> {
        return safeCall<GetMeetingResponse> {
            client.get("$LIVE_SERVER/event/$eventId") {
                bearerAuth(token)
            }
        }
    }
}