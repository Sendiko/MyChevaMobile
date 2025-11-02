package org.chevalierlab.my.announcement.main.data.datasource

import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.announcement.main.data.core.AnnouncementDao
import org.chevalierlab.my.announcement.main.data.core.AnnouncementEntity

class AnnouncementLocalDataSourceImpl(
    private val announcementDao: AnnouncementDao
): org.chevalierlab.my.announcement.main.data.datasource.AnnouncementLocalDataSource {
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