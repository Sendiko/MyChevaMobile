package org.chevalierlab.my.auth.resetpassword.data.repository

import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.auth.resetpassword.data.datasource.ResetPasswordDataSource
import org.chevalierlab.my.auth.resetpassword.data.dto.ResetPasswordRequest
import org.chevalierlab.my.auth.resetpassword.domain.ResetPasswordRepository
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.core.preferences.AppPreferences

class ResetPasswordRepositoryImpl(
    private val dataSource: ResetPasswordDataSource,
): ResetPasswordRepository {

    override suspend fun resetPassword(
        email: String
    ): Result<String, DataError.Remote> {
        val request = ResetPasswordRequest(email)
        val response = dataSource.resetPassword(request)

        return when (response) {
            is Result.Success -> {
                Result.Success(response.data.message)
            }

            is Result.Error -> {
                Result.Error(response.error)
            }
        }
    }
}