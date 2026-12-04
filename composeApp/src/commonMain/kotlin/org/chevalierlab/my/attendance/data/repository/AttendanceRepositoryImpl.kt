package org.chevalierlab.my.attendance.data.repository

import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.attendance.data.datasource.AttendanceDataSource
import org.chevalierlab.my.attendance.data.dto.AttendanceRequest
import org.chevalierlab.my.attendance.data.dto.AttendanceResponse
import org.chevalierlab.my.attendance.domain.AttendanceRepository
import org.chevalierlab.my.attendance.domain.AttendanceStatus
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.core.preferences.AppPreferences

class AttendanceRepositoryImpl(
    private val appPreferences: AppPreferences,
    private val dataSource: AttendanceDataSource
) : AttendanceRepository {
    override fun getToken(): Flow<String> {
        return appPreferences.getToken()
    }

    override fun getUserId(): Flow<String> {
        return appPreferences.getUserId()
    }

    override suspend fun postAttendance(
        token: String,
        eventId: String,
        userId: String
    ): Result<AttendanceResponse, DataError.Remote> {
        val parsedEventId = eventId.trim().toIntOrNull()
            ?: return Result.Error(DataError.Remote.BAD_REQUEST)
        val parsedUserId = userId.trim().toIntOrNull()
            ?: return Result.Error(DataError.Remote.BAD_REQUEST)

        val request = AttendanceRequest(
            eventId = parsedEventId,
            userId = parsedUserId,
            status = AttendanceStatus.PRESENT.name.lowercase()
        )

        return when (val response = dataSource.postAttendance(token, request)) {
            is Result.Success -> Result.Success(response.data)
            is Result.Error -> Result.Error(response.error)
        }
    }
}
