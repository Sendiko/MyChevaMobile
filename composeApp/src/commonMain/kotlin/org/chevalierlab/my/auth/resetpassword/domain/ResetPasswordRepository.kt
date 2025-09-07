package org.chevalierlab.my.auth.resetpassword.domain

import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result

interface ResetPasswordRepository {
    suspend fun resetPassword(email: String): Result<String, DataError.Remote>

}