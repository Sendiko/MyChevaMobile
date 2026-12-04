package org.chevalierlab.my.auth.login.data.datasource

import io.ktor.client.*
import io.ktor.client.request.*
import org.chevalierlab.my.auth.login.data.dto.LoginRequest
import org.chevalierlab.my.auth.login.data.dto.LoginResponse
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.core.network.utils.safeCall

class LoginDataSourceImpl(
    private val client: HttpClient
): LoginDataSource {
    override suspend fun login(loginRequest: LoginRequest): Result<LoginResponse, DataError.Remote> {
        return safeCall<LoginResponse> {
            client.post("auth/login") {
                setBody(loginRequest)
            }
        }
    }
}