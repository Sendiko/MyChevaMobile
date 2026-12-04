package org.chevalierlab.my.attendance.data.datasource

import io.ktor.client.*
import io.ktor.client.request.*
import org.chevalierlab.my.attendance.data.dto.AttendanceRequest
import org.chevalierlab.my.attendance.data.dto.AttendanceResponse
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.core.network.utils.safeCall

class AttendanceDataSourceImpl(
    val client: HttpClient
): AttendanceDataSource {
    override suspend fun postAttendance(
        token: String,
        request: AttendanceRequest
    ): Result<AttendanceResponse, DataError.Remote> {
        return safeCall<AttendanceResponse> {
            client.post("attendances") {
                bearerAuth(token)
                setBody(request)
            }
        }
    }
}
