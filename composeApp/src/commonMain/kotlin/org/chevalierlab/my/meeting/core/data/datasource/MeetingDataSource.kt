package org.chevalierlab.my.meeting.core.data.datasource

import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.meeting.core.data.dto.GetMeetingResponse
import org.chevalierlab.my.meeting.core.data.dto.GetMeetingsResponse

interface MeetingDataSource {
    suspend fun getMeetings(
        token: String,
    ): Result<GetMeetingsResponse, DataError.Remote>

    suspend fun getMeeting(
        token: String,
        eventId: String
    ): Result<GetMeetingResponse, DataError.Remote>
}