package org.chevalierlab.my.dashboard.data.repository

import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.core.preferences.AppPreferences
import org.chevalierlab.my.dashboard.data.datasource.DashboardDataSource
import org.chevalierlab.my.dashboard.domain.DashboardRepository
import org.chevalierlab.my.meeting.core.data.dto.toDomain
import org.chevalierlab.my.meeting.core.domain.Meeting
import org.chevalierlab.my.profile.data.dto.getuser.toDomain
import org.chevalierlab.my.profile.domain.models.User

class DashboardRepositoryImpl(
    private val dataSource: DashboardDataSource,
    private val appPreferences: AppPreferences,
) : DashboardRepository {

    override fun getToken(): Flow<String> {
        return appPreferences.getToken()
    }

    override fun getUserId(): Flow<String> {
        return appPreferences.getUserId()
    }

    override suspend fun getUser(token: String, userId: String): Result<User, DataError.Remote> {
        return when (val response = dataSource.getUser(token, userId)) {
            is Result.Success -> Result.Success(response.data.user.toDomain())
            is Result.Error -> Result.Error(response.error)
        }
    }

    override suspend fun getEvents(token: String): Result<List<Meeting>, DataError.Remote> {
        return when (val response = dataSource.getMeetings(token)) {
            is Result.Success -> {
                val data = response.data
                Result.Success(data.events.map { it.toDomain() })
            }

            is Result.Error -> {
                Result.Error(response.error)
            }
        }
    }

}