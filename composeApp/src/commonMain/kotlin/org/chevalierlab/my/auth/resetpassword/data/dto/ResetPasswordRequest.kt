package org.chevalierlab.my.auth.resetpassword.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ResetPasswordRequest(

	@SerialName("email")
	val email: String,
)
