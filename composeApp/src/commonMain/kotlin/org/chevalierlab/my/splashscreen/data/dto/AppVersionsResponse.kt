package org.chevalierlab.my.splashscreen.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.chevalierlab.my.splashscreen.domain.AppVersion

@Serializable
data class AppVersionsResponse(

	@SerialName("data")
	val data: List<DataItem>,

	@SerialName("message")
	val message: String,

	@SerialName("status")
	val status: Int
) {
    fun toDomain(): AppVersion {
        return AppVersion(
            androidVersion = data.last().androidVer,
            iosVersion = data.last().iosVer
        )
    }
}