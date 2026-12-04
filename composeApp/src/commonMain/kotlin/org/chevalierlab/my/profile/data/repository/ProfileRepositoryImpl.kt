package org.chevalierlab.my.profile.data.repository

import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.core.preferences.AppPreferences
import org.chevalierlab.my.profile.data.datasource.ProfileDataSource
import org.chevalierlab.my.profile.data.dto.changepassword.ChangePasswordRequest
import org.chevalierlab.my.profile.data.dto.changeusername.ChangeUsernameRequest
import org.chevalierlab.my.profile.data.dto.getuser.toDomain
import org.chevalierlab.my.profile.domain.ProfileRepository
import org.chevalierlab.my.profile.domain.models.User

class ProfileRepositoryImpl(
    private val appPreferences: AppPreferences,
    private val dataSource: ProfileDataSource
) : ProfileRepository {

    override fun getToken(): Flow<String> {
        return appPreferences.getToken()
    }

    override fun getUserId(): Flow<String> {
        return appPreferences.getUserId()
    }

    override suspend fun deleteToken() {
        appPreferences.deleteToken()
    }

    override suspend fun getUser(
        token: String,
        userId: String
    ): Result<User, DataError.Remote> {
        return when (val response = dataSource.getUser(token, userId)) {
            is Result.Success -> {
                Result.Success(response.data.user.toDomain())
            }
            is Result.Error -> {
                Result.Error(response.error)
            }
        }
    }

    override suspend fun logout(token: String): Result<String, DataError.Remote> {
        return when (val response = dataSource.logout(token)) {
            is Result.Success -> {
                Result.Success("Logout success.")
            }
            is Result.Error -> {
                Result.Error(response.error)
            }
        }
    }

    override suspend fun changeUsername(
        token: String,
        userId: String,
        username: String
    ): Result<String, DataError.Remote> {
        val currentUser = when (val userResponse = dataSource.getUser(token, userId)) {
            is Result.Success -> userResponse.data.user
            is Result.Error -> return Result.Error(userResponse.error)
        }
        val request = ChangeUsernameRequest(
            name = username,
            fullName = currentUser.fullName,
            email = currentUser.email,
            nim = currentUser.nim,
            faculty = currentUser.faculty,
            major = currentUser.major,
            divisionId = currentUser.divisionId,
        )
        return when (val response = dataSource.changeUsername(token, userId, request)) {
            is Result.Success -> {
                Result.Success(response.data.message)
            }
            is Result.Error -> {
                Result.Error(response.error)
            }
        }
    }

    override suspend fun changePassword(
        token: String,
        userId: String,
        password: String,
        oldPassword: String
    ): Result<String, DataError.Remote> {
        val request = ChangePasswordRequest(
            oldPassword = oldPassword,
            password = password,
            passwordConfirmation = password,
        )
        return when (val response = dataSource.changePassword(token, userId, request)) {
            is Result.Success -> {
                Result.Success("Password berhasil diubah.")
            }
            is Result.Error -> {
                Result.Error(response.error)
            }
        }
    }
}
