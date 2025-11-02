package org.chevalierlab.my.announcement.main.domain

import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.announcement.main.domain.models.Announcement
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result

interface AnnouncementRepository {

    fun getToken(): Flow<String>

    suspend fun fetchAnnouncements(token: String): Result<List<org.chevalierlab.my.announcement.main.domain.models.Announcement>, DataError.Remote>

    fun loadAnnouncements(): Flow<List<org.chevalierlab.my.announcement.main.domain.models.Announcement>>

    suspend fun addBookmark(announcement: org.chevalierlab.my.announcement.main.domain.models.Announcement): Boolean

    suspend fun removeBookmark(announcement: org.chevalierlab.my.announcement.main.domain.models.Announcement): Boolean

}