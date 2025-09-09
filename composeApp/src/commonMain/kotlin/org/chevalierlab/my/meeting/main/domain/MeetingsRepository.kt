package org.chevalierlab.my.meeting.main.domain


import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.meeting.core.domain.Meeting

interface MeetingsRepository {

    fun getToken(): Flow<String>

    suspend fun getEvents(token: String): Result<List<Meeting>, DataError.Remote>
}