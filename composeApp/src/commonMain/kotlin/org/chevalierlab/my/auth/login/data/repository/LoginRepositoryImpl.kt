package org.chevalierlab.my.auth.login.data.repository

import org.chevalierlab.my.auth.login.data.datasource.LoginDataSource
import org.chevalierlab.my.auth.login.data.dto.LoginRequest
import org.chevalierlab.my.auth.login.data.dto.toDomain
import org.chevalierlab.my.auth.login.domain.LoginRepository
import org.chevalierlab.my.auth.login.domain.models.UserWithToken
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.core.preferences.AppPreferences

class LoginRepositoryImpl(
    private val appPreferences: AppPreferences,
    private val client: LoginDataSource,
) : LoginRepository {
    override suspend fun login(
        username: String,
        password: String,
        fcmToken: String
    ): Result<UserWithToken, DataError.Remote> {
        val request = LoginRequest(
            name = username,
            password = password,
            fcmToken = fcmToken.ifBlank { null }
        )
        return when (val response = client.login(request)) {
            is Result.Success -> Result.Success(response.data.toDomain())
            is Result.Error -> Result.Error(response.error)
        }
    }

    override suspend fun saveToken(token: String) = appPreferences.saveToken(token)

    override suspend fun saveFcmToken(fcmToken: String) {
        appPreferences.saveFcmToken(fcmToken)
    }

    override fun getFcmToken() = appPreferences.getFcmToken()

    override suspend fun saveUserId(userId: String) = appPreferences.saveUserId(userId)
}
