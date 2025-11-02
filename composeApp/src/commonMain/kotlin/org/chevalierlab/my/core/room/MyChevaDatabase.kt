package org.chevalierlab.my.core.room

import androidx.room.Database
import androidx.room.RoomDatabase
import org.chevalierlab.my.announcement.core.data.core.AnnouncementDao
import org.chevalierlab.my.announcement.core.data.core.AnnouncementEntity

@Database(
    entities = [
        AnnouncementEntity::class
    ],
    version = 1
)
abstract class MyChevaDatabase : RoomDatabase() {

    abstract fun announcementDao(): AnnouncementDao

}