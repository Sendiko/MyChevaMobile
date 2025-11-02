package org.chevalierlab.my.announcement.main.domain

import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.announcement.main.domain.models.Announcement
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result

interface AnnouncementRepository {

    fun getToken(): Flow<String>

    suspend fun fetchAnnouncements(token: String): Result<List<Announcement>, DataError.Remote>

    fun loadAnnouncements(): Flow<List<Announcement>>

    suspend fun addBookmark(announcement: Announcement): Boolean

    suspend fun removeBookmark(announcement: Announcement): Boolean

}