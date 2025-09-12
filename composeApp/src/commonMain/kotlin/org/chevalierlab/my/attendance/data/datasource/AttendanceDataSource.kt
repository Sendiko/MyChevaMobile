package org.chevalierlab.my.attendance.data.datasource

import org.chevalierlab.my.attendance.data.dto.AttendanceRequest
import org.chevalierlab.my.attendance.data.dto.AttendanceResponse
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result

interface AttendanceDataSource {

    suspend fun postAttendance(
        token: String,
        request: AttendanceRequest
    ): Result<AttendanceResponse, DataError.Remote>

}