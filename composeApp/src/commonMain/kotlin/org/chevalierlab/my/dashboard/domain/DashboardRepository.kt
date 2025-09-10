package org.chevalierlab.my.dashboard.domain

import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.meeting.core.domain.Meeting
import org.chevalierlab.my.profile.domain.models.User

interface DashboardRepository {

    fun getToken(): Flow<String>

    fun getUserId(): Flow<String>

    suspend fun getUser(
        token: String,
        userId: String
    ): Result<User, DataError.Remote>

    suspend fun getEvents(token: String): Result<List<Meeting>, DataError.Remote>

}