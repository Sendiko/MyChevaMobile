package org.chevalierlab.my.meeting.detail.domain


import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.meeting.core.domain.Meeting

interface DetailMeetingRepository {

    fun getToken(): Flow<String>

    suspend fun getMeeting(token: String, meetingId: String): Result<Meeting, DataError.Remote>

}