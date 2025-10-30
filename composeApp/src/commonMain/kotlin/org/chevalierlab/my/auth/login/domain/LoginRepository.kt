package org.chevalierlab.my.auth.login.domain

import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.auth.login.domain.models.UserWithToken
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result

interface LoginRepository {

    suspend fun login(
        username: String,
        password: String,
        fcmToken: String
    ): Result<UserWithToken, DataError.Remote>

    suspend fun saveToken(token: String)

    suspend fun saveFcmToken(fcmToken: String)

    fun getFcmToken(): Flow<String>

    suspend fun saveUserId(userId: String)

}