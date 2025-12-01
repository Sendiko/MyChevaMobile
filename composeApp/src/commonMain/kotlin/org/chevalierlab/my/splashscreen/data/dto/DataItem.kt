package org.chevalierlab.my.splashscreen.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DataItem(

	@SerialName("createdAt")
	val createdAt: String,

	@SerialName("androidVer")
	val androidVer: String,

	@SerialName("iosVer")
	val iosVer: String,

	@SerialName("id")
	val id: Int,

	@SerialName("updatedAt")
	val updatedAt: String
)