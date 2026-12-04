package org.chevalierlab.my.splashscreen.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.chevalierlab.my.splashscreen.domain.AppVersion

@Serializable
data class AppVersionsResponse(

	@SerialName("data")
	val data: List<DataItem> = emptyList(),
) {
    fun toDomain(): AppVersion {
        val latest = data.lastOrNull()
        return AppVersion(
            androidVersion = latest?.androidVer ?: "",
            iosVersion = latest?.iosVer ?: ""
        )
    }
}
