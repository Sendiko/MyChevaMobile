package org.chevalierlab.my.announcement.main.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.chevalierlab.my.announcement.main.data.core.AnnouncementEntity
import org.chevalierlab.my.announcement.main.data.datasource.AnnouncementLocalDataSource
import org.chevalierlab.my.announcement.main.data.datasource.AnnouncementRemoteDataSource
import org.chevalierlab.my.announcement.main.data.dto.toDomain
import org.chevalierlab.my.announcement.main.domain.AnnouncementRepository
import org.chevalierlab.my.announcement.main.domain.models.Announcement
import org.chevalierlab.my.core.network.utils.DataError
import org.chevalierlab.my.core.network.utils.Result
import org.chevalierlab.my.core.preferences.AppPreferences
import kotlin.collections.map

class AnnouncementRepositoryImpl(
    private val appPreferences: AppPreferences,
    private val remoteDataSource: AnnouncementRemoteDataSource,
    private val localDataSource: AnnouncementLocalDataSource
): AnnouncementRepository {
    override fun getToken(): Flow<String> {
        return appPreferences.getToken()
    }

    override suspend fun fetchAnnouncements(token: String): Result<List<Announcement>, DataError.Remote> {
        return when (val response = remoteDataSource.getAnnouncements(token)) {
            is Result.Success -> {
                val data = response.data
                Result.Success(data.announcements.map { it.toDomain() })
            }
            is Result.Error -> {
                Result.Error(response.error)
            }
        }
    }

    override fun loadAnnouncements(): Flow<List<Announcement>> {
        return localDataSource.getAnnouncementsList().map { announcements ->
            announcements.map { it.toDomain() }
        }
    }

    override suspend fun addBookmark(announcement: Announcement): Boolean {
        try {
            val announcementEntity =
                AnnouncementEntity(
                    id = announcement.id,
                    profileUrl = announcement.profileUrl,
                    username = announcement.username,
                    timeStamp = announcement.timeStamp,
                    title = announcement.title,
                    content = announcement.content
                )
            localDataSource.addAnnouncement(announcementEntity)
            return true
        } catch (e: Exception) {
            return false
        }
    }

    override suspend fun removeBookmark(announcement: Announcement): Boolean {
        try {
            val announcementEntity =
                AnnouncementEntity(
                    id = announcement.id,
                    profileUrl = announcement.profileUrl,
                    username = announcement.username,
                    timeStamp = announcement.timeStamp,
                    title = announcement.title,
                    content = announcement.content
                )
            localDataSource.deleteAnnouncement(announcementEntity)
            return true
        } catch (e: Exception) {
            return false
        }
    }
}