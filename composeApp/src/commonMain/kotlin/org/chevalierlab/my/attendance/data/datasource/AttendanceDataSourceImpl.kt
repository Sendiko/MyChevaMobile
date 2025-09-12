package org.chevalierlab.my.attendance.data.datasource

import io.ktor.client.HttpClient
import io.ktor.client.request.bearerAuth
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import org.chevalierlab.my.attendance.data.dto.AttendanceRequest
import org.chevalierlab.my.attendance.data.dto.AttendanceResponse
import org.chevalierlab.my.core.network.LIVE_SERVER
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
            client.post("$LIVE_SERVER/attendance") {
                bearerAuth(token)
                setBody(request)
            }
        }
    }
}