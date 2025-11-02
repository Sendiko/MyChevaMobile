package org.chevalierlab.my.announcement.core.data.datasource

import org.chevalierlab.my.announcement.core.data.dto.AnnouncementResponse
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result

interface AnnouncementRemoteDataSource {
    suspend fun getAnnouncements(
        token: String,
    ): Result<AnnouncementResponse, DataError.Remote>
}