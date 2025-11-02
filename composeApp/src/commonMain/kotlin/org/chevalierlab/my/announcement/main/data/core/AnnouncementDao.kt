package org.chevalierlab.my.announcement.main.data.core

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface AnnouncementDao {

    @Query("SELECT * FROM announcement")
    fun getAllAnnouncements(): Flow<List<org.chevalierlab.my.announcement.main.data.core.AnnouncementEntity>>

    @Upsert
    suspend fun insertAnnouncement(announcement: org.chevalierlab.my.announcement.main.data.core.AnnouncementEntity)

    @Delete
    suspend fun deleteAnnouncement(announcement: org.chevalierlab.my.announcement.main.data.core.AnnouncementEntity)

}