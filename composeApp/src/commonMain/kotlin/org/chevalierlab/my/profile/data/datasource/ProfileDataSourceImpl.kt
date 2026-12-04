package org.chevalierlab.my.profile.data.datasource

import io.ktor.client.*
import io.ktor.client.request.*
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.core.network.utils.safeCall
import org.chevalierlab.my.profile.data.dto.changepassword.ChangePasswordRequest
import org.chevalierlab.my.profile.data.dto.changeusername.ChangeUsernameRequest
import org.chevalierlab.my.profile.data.dto.changeusername.ChangeUsernameResponse
import org.chevalierlab.my.profile.data.dto.getuser.GetUserResponse

class ProfileDataSourceImpl(
    private val client: HttpClient
): ProfileDataSource {
    override suspend fun changePassword(
        token: String,
        userId: String,
        request: ChangePasswordRequest
    ): Result<Unit, DataError.Remote> {
        return safeCall<Unit> {
            client.put("profile/password") {
                bearerAuth(token)
                setBody(request)
            }
        }
    }

    override suspend fun changeUsername(
        token: String,
        userId: String,
        request: ChangeUsernameRequest
    ): Result<ChangeUsernameResponse, DataError.Remote> {
        return safeCall<ChangeUsernameResponse> {
            client.put("profile") {
                bearerAuth(token)
                setBody(request)
            }
        }
    }

    override suspend fun logout(token: String): Result<Unit, DataError.Remote> {
        return safeCall<Unit> {
            client.post("auth/logout") {
                bearerAuth(token)
            }
        }
    }

    override suspend fun getUser(
        token: String,
        id: String
    ): Result<GetUserResponse, DataError.Remote> {
        return safeCall<GetUserResponse> {
            client.get("users/$id") {
                bearerAuth(token)
            }
        }
    }
}
