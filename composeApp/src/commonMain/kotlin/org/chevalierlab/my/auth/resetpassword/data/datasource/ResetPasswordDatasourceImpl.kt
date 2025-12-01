package org.chevalierlab.my.auth.resetpassword.data.datasource

import io.ktor.client.*
import io.ktor.client.request.*
import org.chevalierlab.my.auth.resetpassword.data.dto.ResetPasswordRequest
import org.chevalierlab.my.auth.resetpassword.data.dto.ResetPasswordResponse
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.core.network.utils.safeCall

class ResetPasswordDatasourceImpl(
    private val client: HttpClient
): ResetPasswordDataSource {
    override suspend fun resetPassword(
        request: ResetPasswordRequest
    ): Result<ResetPasswordResponse, DataError.Remote> {
        return safeCall<ResetPasswordResponse> {
            client.post("reset_password") {
                setBody(request)
            }
        }
    }

}