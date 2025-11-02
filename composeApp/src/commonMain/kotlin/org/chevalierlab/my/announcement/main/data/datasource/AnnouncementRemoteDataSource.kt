package org.chevalierlab.my.announcement.main.data.datasource

import org.chevalierlab.my.announcement.main.data.dto.AnnouncementResponse
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result

interface AnnouncementRemoteDataSource {
    suspend fun getAnnouncements(
        token: String,
    ): Result<org.chevalierlab.my.announcement.main.data.dto.AnnouncementResponse, DataError.Remote>
}