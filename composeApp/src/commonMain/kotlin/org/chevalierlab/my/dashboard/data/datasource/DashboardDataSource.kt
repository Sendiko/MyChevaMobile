package org.chevalierlab.my.dashboard.data.datasource

import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.meeting.core.data.dto.GetMeetingsResponse
import org.chevalierlab.my.profile.data.dto.getuser.GetUserResponse

interface DashboardDataSource {

    suspend fun getUser(
        token: String,
        id: String
    ): Result<GetUserResponse, DataError.Remote>

    suspend fun getMeetings(
        token: String,
    ): Result<GetMeetingsResponse, DataError.Remote>

}