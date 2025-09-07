package org.chevalierlab.my.auth.resetpassword.data.datasource

import org.chevalierlab.my.auth.resetpassword.data.dto.ResetPasswordRequest
import org.chevalierlab.my.auth.resetpassword.data.dto.ResetPasswordResponse
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result

interface ResetPasswordDataSource {
    suspend fun resetPassword(
        request: ResetPasswordRequest
    ): Result<ResetPasswordResponse, DataError.Remote>
}