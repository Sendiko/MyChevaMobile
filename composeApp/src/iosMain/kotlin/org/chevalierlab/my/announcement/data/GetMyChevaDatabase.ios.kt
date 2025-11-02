package org.chevalierlab.my.announcement.data

import androidx.room.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import org.chevalierlab.my.core.room.MyChevaDatabase
import platform.Foundation.NSHomeDirectory

object GetMyChevaDatabase {
    fun create(): MyChevaDatabase {
        val dbFile = NSHomeDirectory() + "/my_cheva.db"
        return Room.databaseBuilder<MyChevaDatabase>(
            name = dbFile,
            factory = { MyChevaDatabase::class.instantiateImpl() }
        )
            .setDriver(BundledSQLiteDriver())
            .build()
    }
}