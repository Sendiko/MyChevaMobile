package org.chevalierlab.my.profile.data.dto.changeusername

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.chevalierlab.my.core.network.dto.AuthUserDto

@Serializable
data class ChangeUsernameResponse(

    @SerialName("user")
    val user: AuthUserDto,
) {
    val message: String
        get() = "Username berhasil diubah."
}
