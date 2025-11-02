package org.chevalierlab.my.announcement.data

import android.content.Context
import androidx.room.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import org.chevalierlab.my.core.room.MyChevaDatabase

object GetMyChevaDatabase {

    fun create(context: Context): MyChevaDatabase {
        val dbFile = context.getDatabasePath("my_cheva.db")
        return Room.databaseBuilder(
            context,
            MyChevaDatabase::class.java,
            dbFile.path
        )
            .setDriver(BundledSQLiteDriver())
            .build()
    }

}