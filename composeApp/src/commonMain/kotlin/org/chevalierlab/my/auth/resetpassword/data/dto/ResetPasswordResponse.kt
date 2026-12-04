package org.chevalierlab.my.auth.resetpassword.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ResetPasswordResponse(

	@SerialName("message")
	val message: String,

	@SerialName("status")
	val status: Int? = null,
)
