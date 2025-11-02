package org.chevalierlab.my.core.di

import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.okhttp.OkHttp
import org.chevalierlab.my.announcement.data.GetMyChevaDatabase
import org.chevalierlab.my.announcement.main.data.core.AnnouncementDao
import org.chevalierlab.my.core.preferences.createDataStore
import org.chevalierlab.my.core.room.MyChevaDatabase
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.Module
import org.koin.dsl.module

actual val platformModules: Module
    get() = module {
        single { createDataStore(androidContext()) }
        single<HttpClientEngine> { OkHttp.create() }
        single<org.chevalierlab.my.announcement.main.data.core.AnnouncementDao> { GetMyChevaDatabase.create(androidContext()).announcementDao() }
    }