package org.chevalierlab.my.announcement.core.data.datasource

import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.announcement.core.data.core.AnnouncementDao
import org.chevalierlab.my.announcement.core.data.core.AnnouncementEntity

class AnnouncementLocalDataSourceImpl(
    private val announcementDao: AnnouncementDao
): AnnouncementLocalDataSource {
    override fun getAnnouncementsList(): Flow<List<AnnouncementEntity>> {
        return announcementDao.getAllAnnouncements()
    }

    override suspend fun addAnnouncement(announcement: AnnouncementEntity) {
        announcementDao.insertAnnouncement(announcement)
    }

    override suspend fun deleteAnnouncement(announcement: AnnouncementEntity) {
        announcementDao.deleteAnnouncement(announcement)
    }
}