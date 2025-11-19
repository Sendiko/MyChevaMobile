package org.chevalierlab.my.announcement.data

import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import org.chevalierlab.my.core.room.MyChevaDatabase
import platform.Foundation.NSHomeDirectory

object GetMyChevaDatabase {
    fun createBuilder(): RoomDatabase.Builder<MyChevaDatabase> {
        val dbFile = NSHomeDirectory() + "/my_cheva.db"
        return Room.databaseBuilder<MyChevaDatabase>(
            name = dbFile,
        )
    }

    fun create(): MyChevaDatabase {
        return createBuilder()
            .setDriver(BundledSQLiteDriver())
            .build()
    }
}