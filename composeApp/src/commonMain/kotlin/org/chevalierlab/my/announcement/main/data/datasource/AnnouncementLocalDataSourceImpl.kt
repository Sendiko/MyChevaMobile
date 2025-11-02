package org.chevalierlab.my.announcement.main.data.datasource

import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.announcement.main.data.core.AnnouncementDao
import org.chevalierlab.my.announcement.main.data.core.AnnouncementEntity

class AnnouncementLocalDataSourceImpl(
    private val announcementDao: org.chevalierlab.my.announcement.main.data.core.AnnouncementDao
): org.chevalierlab.my.announcement.main.data.datasource.AnnouncementLocalDataSource {
    override fun getAnnouncementsList(): Flow<List<org.chevalierlab.my.announcement.main.data.core.AnnouncementEntity>> {
        return announcementDao.getAllAnnouncements()
    }

    override suspend fun addAnnouncement(announcement: org.chevalierlab.my.announcement.main.data.core.AnnouncementEntity) {
        announcementDao.insertAnnouncement(announcement)
    }

    override suspend fun deleteAnnouncement(announcement: org.chevalierlab.my.announcement.main.data.core.AnnouncementEntity) {
        announcementDao.deleteAnnouncement(announcement)
    }
}