package org.chevalierlab.my.profile.data.dto.changepassword

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ChangePasswordRequest(

    @SerialName("current_password")
    val oldPassword: String,

    @SerialName("password")
    val password: String,

    @SerialName("password_confirmation")
    val passwordConfirmation: String,
)
