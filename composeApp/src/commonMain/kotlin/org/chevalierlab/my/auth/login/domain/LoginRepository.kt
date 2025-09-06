package org.chevalierlab.my.auth.login.domain

import org.chevalierlab.my.auth.login.domain.models.UserWithToken
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result

interface LoginRepository {

    suspend fun login(
        username: String,
        password: String,
    ): Result<UserWithToken, DataError.Remote>

    suspend fun saveToken(token: String)

    suspend fun saveUserId(userId: String)

}