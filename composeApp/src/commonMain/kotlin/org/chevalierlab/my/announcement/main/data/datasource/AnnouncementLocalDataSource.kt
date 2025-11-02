package org.chevalierlab.my.announcement.main.data.datasource

import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.announcement.main.data.core.AnnouncementEntity

interface AnnouncementLocalDataSource {

    fun getAnnouncementsList(): Flow<List<org.chevalierlab.my.announcement.main.data.core.AnnouncementEntity>>

    suspend fun addAnnouncement(announcement: org.chevalierlab.my.announcement.main.data.core.AnnouncementEntity)

    suspend fun deleteAnnouncement(announcement: org.chevalierlab.my.announcement.main.data.core.AnnouncementEntity)

}