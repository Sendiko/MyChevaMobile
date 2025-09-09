package org.chevalierlab.my.profile.data.datasource

import io.ktor.client.HttpClient
import io.ktor.client.request.bearerAuth
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import org.chevalierlab.my.core.network.LIVE_SERVER
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.core.network.utils.safeCall
import org.chevalierlab.my.core.preferences.AppPreferences
import org.chevalierlab.my.profile.data.dto.LogoutResponse
import org.chevalierlab.my.profile.data.dto.changepassword.ChangePasswordRequest
import org.chevalierlab.my.profile.data.dto.changepassword.ChangePasswordResponse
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
    ): Result<ChangePasswordResponse, DataError.Remote> {
        return safeCall<ChangePasswordResponse> {
            client.post("$LIVE_SERVER/change_password/$userId") {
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
            client.post("$LIVE_SERVER/change_username/$userId") {
                bearerAuth(token)
                setBody(request)
            }
        }
    }

    override suspend fun logout(token: String): Result<LogoutResponse, DataError.Remote> {
        return safeCall<LogoutResponse> {
            client.get("$LIVE_SERVER/logout") {
                bearerAuth(token)
            }
        }
    }

    override suspend fun getUser(
        token: String,
        id: String
    ): Result<GetUserResponse, DataError.Remote> {
        return safeCall<GetUserResponse> {
            client.get("$LIVE_SERVER/userdata/$id") {
                bearerAuth(token)
            }
        }
    }
}