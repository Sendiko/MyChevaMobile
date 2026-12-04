package org.chevalierlab.my.splashscreen.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DataItem(

	@SerialName("id")
	val id: Int,

	@SerialName("ios_ver")
	val iosVer: String,

	@SerialName("android_ver")
	val androidVer: String,

	@SerialName("created_at")
	val createdAt: String = "",

	@SerialName("updated_at")
	val updatedAt: String = "",
)
