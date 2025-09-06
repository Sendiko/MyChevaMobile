package org.chevalierlab.my.auth.login.data.datasource

import org.chevalierlab.my.auth.login.data.dto.LoginRequest
import org.chevalierlab.my.auth.login.data.dto.LoginResponse
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result

interface LoginDataSource {

    suspend fun login(
        loginRequest: LoginRequest
    ): Result<LoginResponse, DataError.Remote>

}