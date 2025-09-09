package org.chevalierlab.my.meeting.detail.data

import io.ktor.client.HttpClient
import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.core.preferences.AppPreferences
import org.chevalierlab.my.meeting.core.data.datasource.MeetingDataSource
import org.chevalierlab.my.meeting.core.data.dto.toDomain
import org.chevalierlab.my.meeting.core.domain.Meeting
import org.chevalierlab.my.meeting.detail.domain.DetailMeetingRepository

class DetailMeetingRepositoryImpl(
    private val appPreferences: AppPreferences,
    private val dataSource: MeetingDataSource
): DetailMeetingRepository {
    override fun getToken(): Flow<String> {
        return appPreferences.getToken()
    }

    override suspend fun getMeeting(
        token: String,
        meetingId: String
    ): Result<Meeting, DataError.Remote> {
        return when (val response = dataSource.getMeeting(token, meetingId)) {
            is Result.Success -> {
                Result.Success(response.data.event.toDomain())
            }
            is Result.Error -> {
                Result.Error(response.error)
            }
        }
    }
}