package org.chevalierlab.my.profile.data.datasource

import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.profile.data.dto.LogoutResponse
import org.chevalierlab.my.profile.data.dto.changepassword.ChangePasswordRequest
import org.chevalierlab.my.profile.data.dto.changepassword.ChangePasswordResponse
import org.chevalierlab.my.profile.data.dto.changeusername.ChangeUsernameRequest
import org.chevalierlab.my.profile.data.dto.changeusername.ChangeUsernameResponse
import org.chevalierlab.my.profile.data.dto.getuser.GetUserResponse

interface ProfileDataSource {
    suspend fun changePassword(
        token: String,
        userId: String,
        request: ChangePasswordRequest
    ): Result<ChangePasswordResponse, DataError.Remote>

    suspend fun changeUsername(
        token: String,
        userId: String,
        request: ChangeUsernameRequest
    ): Result<ChangeUsernameResponse, DataError.Remote>

    suspend fun logout(
        token: String
    ): Result<LogoutResponse, DataError.Remote>

    suspend fun getUser(
        token: String,
        id: String
    ): Result<GetUserResponse, DataError.Remote>
}