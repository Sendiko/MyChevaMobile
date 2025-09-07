package org.chevalierlab.my.auth.resetpassword.data.datasource

import io.ktor.client.HttpClient
import io.ktor.client.request.bearerAuth
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import org.chevalierlab.my.auth.resetpassword.data.dto.ResetPasswordRequest
import org.chevalierlab.my.auth.resetpassword.data.dto.ResetPasswordResponse
import org.chevalierlab.my.core.network.LIVE_SERVER
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.core.network.utils.safeCall
import org.chevalierlab.my.core.preferences.AppPreferences

class ResetPasswordDatasourceImpl(
    private val client: HttpClient
): ResetPasswordDataSource {
    override suspend fun resetPassword(
        request: ResetPasswordRequest
    ): Result<ResetPasswordResponse, DataError.Remote> {
        return safeCall<ResetPasswordResponse> {
            client.post("$LIVE_SERVER/reset_password") {
                setBody(request)
            }
        }
    }

}