package org.chevalierlab.my.core.di

import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.darwin.Darwin
import org.chevalierlab.my.announcement.data.GetMyChevaDatabase
import org.chevalierlab.my.announcement.main.data.core.AnnouncementDao
import org.chevalierlab.my.core.preferences.createDataStore
import org.chevalierlab.my.core.room.MyChevaDatabase
import org.koin.core.module.Module
import org.koin.dsl.module

actual val platformModules: Module
    get() = module {
        single { createDataStore() }
        single<HttpClientEngine> { Darwin.create() }
        single<org.chevalierlab.my.announcement.main.data.core.AnnouncementDao> { GetMyChevaDatabase.create().announcementDao() }
    }