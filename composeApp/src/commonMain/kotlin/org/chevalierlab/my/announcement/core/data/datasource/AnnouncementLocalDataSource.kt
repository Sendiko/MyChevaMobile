package org.chevalierlab.my.announcement.core.data.datasource

import kotlinx.coroutines.flow.Flow
import org.chevalierlab.my.announcement.core.data.core.AnnouncementEntity

interface AnnouncementLocalDataSource {

    fun getAnnouncementsList(): Flow<List<AnnouncementEntity>>

    suspend fun addAnnouncement(announcement: AnnouncementEntity)

    suspend fun deleteAnnouncement(announcement: AnnouncementEntity)

}