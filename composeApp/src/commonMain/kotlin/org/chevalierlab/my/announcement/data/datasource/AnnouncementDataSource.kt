package org.chevalierlab.my.announcement.data.datasource

import org.chevalierlab.my.announcement.data.dto.AnnouncementResponse
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result

interface AnnouncementDataSource {
    suspend fun getAnnouncements(
        token: String,
    ): Result<AnnouncementResponse, DataError.Remote>
}