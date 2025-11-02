package org.chevalierlab.my.announcement.main.data.datasource

import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.announcement.main.data.core.AnnouncementEntity

interface AnnouncementLocalDataSource {

    fun getAnnouncementsList(): Flow<List<AnnouncementEntity>>

    suspend fun addAnnouncement(announcement: AnnouncementEntity)

    suspend fun deleteAnnouncement(announcement: AnnouncementEntity)

}