package org.chevalierlab.my.announcement.data.repository

import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.announcement.data.datasource.AnnouncementDataSource
import org.chevalierlab.my.announcement.data.dto.toDomain
import org.chevalierlab.my.announcement.domain.AnnouncementRepository
import org.chevalierlab.my.announcement.domain.models.Announcement
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.core.network.utils.safeCall
import org.chevalierlab.my.core.preferences.AppPreferences

class AnnouncementRepositoryImpl(
    private val appPreferences: AppPreferences,
    private val dataSource: AnnouncementDataSource
): AnnouncementRepository {
    override fun getToken(): Flow<String> {
        return appPreferences.getToken()
    }

    override suspend fun getAnnouncements(token: String): Result<List<Announcement>, DataError.Remote> {
        return when (val response = dataSource.getAnnouncements(token)) {
            is Result.Success -> {
                val data = response.data
                Result.Success(data.announcements.map { it.toDomain() })
            }
            is Result.Error -> {
                Result.Error(response.error)
            }
        }
    }

    override suspend fun addBookmark(announcement: Announcement): Boolean {
        TODO("Not yet implemented")
    }
}