package org.chevalierlab.my.meeting.main.data

import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.core.preferences.AppPreferences
import org.chevalierlab.my.meeting.core.data.datasource.MeetingDataSource
import org.chevalierlab.my.meeting.core.data.dto.toDomain
import org.chevalierlab.my.meeting.core.domain.Meeting
import org.chevalierlab.my.meeting.main.domain.MeetingsRepository

class MeetingsRepositoryImpl(
    private val appPreferences: AppPreferences,
    private val dataSource: MeetingDataSource
): MeetingsRepository {
    override fun getToken(): Flow<String> {
        return appPreferences.getToken()
    }

    override suspend fun getEvents(token: String): Result<List<Meeting>, DataError.Remote> {
        return when (val response = dataSource.getMeetings(token)) {
            is Result.Success -> {
                Result.Success(response.data.events.map { it.toDomain() })
            }

            is Result.Error -> {
                Result.Error(response.error)
            }
        }
    }
}