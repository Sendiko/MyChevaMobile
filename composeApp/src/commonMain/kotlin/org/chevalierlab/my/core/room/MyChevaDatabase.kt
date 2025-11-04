package org.chevalierlab.my.core.room

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor
import org.chevalierlab.my.announcement.core.data.core.AnnouncementDao
import org.chevalierlab.my.announcement.core.data.core.AnnouncementEntity

@ConstructedBy(MyChevaDatabaseConstructor::class)
@Database(
    entities = [
        AnnouncementEntity::class
    ],
    version = 1
)
abstract class MyChevaDatabase : RoomDatabase() {

    abstract fun announcementDao(): AnnouncementDao

}

@Suppress("KotlinNoActualForExpect")
expect object MyChevaDatabaseConstructor: RoomDatabaseConstructor<MyChevaDatabase> {
    override fun initialize(): MyChevaDatabase
}