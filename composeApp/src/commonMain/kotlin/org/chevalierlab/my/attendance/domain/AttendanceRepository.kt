package org.chevalierlab.my.attendance.domain

import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.attendance.data.dto.AttendanceResponse
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result

interface AttendanceRepository {

    fun getToken(): Flow<String>

    fun getUserId(): Flow<String>

    suspend fun postAttendance(token: String, eventId: String, userId: String): Result<AttendanceResponse, DataError.Remote>

}