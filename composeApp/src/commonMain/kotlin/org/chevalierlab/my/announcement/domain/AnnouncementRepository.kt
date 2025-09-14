package org.chevalierlab.my.announcement.domain

import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.announcement.domain.models.Announcement
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result

interface AnnouncementRepository {

    fun getToken(): Flow<String>

    suspend fun getAnnouncements(token: String): Result<List<Announcement>, DataError.Remote>

    suspend fun addBookmark(announcement: Announcement): Boolean

}