package org.chevalierlab.my.core.di

import io.ktor.client.engine.*
import io.ktor.client.engine.darwin.*
import org.chevalierlab.my.announcement.data.GetMyChevaDatabase
import org.chevalierlab.my.announcement.core.data.core.AnnouncementDao
import org.chevalierlab.my.core.preferences.createDataStore
import org.koin.core.module.Module
import org.koin.dsl.module

actual val platformModules: Module
    get() = module {
        single { createDataStore() }
        single<HttpClientEngine> { Darwin.create() }
        single<AnnouncementDao> { GetMyChevaDatabase.create().announcementDao() }
    }