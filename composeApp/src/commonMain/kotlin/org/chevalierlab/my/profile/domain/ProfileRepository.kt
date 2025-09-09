package org.chevalierlab.my.profile.domain

import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.profile.domain.models.User

interface ProfileRepository {
    fun getToken(): Flow<String>

    fun getUserId(): Flow<String>

    suspend fun deleteToken()

    suspend fun getUser(
        token: String,
        userId: String
    ): Result<User, DataError.Remote>

    suspend fun logout(token: String): Result<String, DataError.Remote>

    suspend fun changeUsername(
        token: String,
        userId: String,
        username: String
    ): Result<String, DataError.Remote>

    suspend fun changePassword(
        token: String,
        userId: String,
        password: String,
        oldPassword: String,
    ): Result<String, DataError.Remote>
}