package org.chevalierlab.my.core.room

import androidx.room.Database
import androidx.room.RoomDatabase
import org.chevalierlab.my.announcement.main.data.core.AnnouncementDao
import org.chevalierlab.my.announcement.main.data.core.AnnouncementEntity

@Database(
    entities = [
        _root_ide_package_.org.chevalierlab.my.announcement.main.data.core.AnnouncementEntity::class
    ],
    version = 1
)
abstract class MyChevaDatabase : RoomDatabase() {

    abstract fun announcementDao(): org.chevalierlab.my.announcement.main.data.core.AnnouncementDao

}