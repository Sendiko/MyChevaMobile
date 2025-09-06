package org.chevalierlab.my.core.di

import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.darwin.Darwin
import org.chevalierlab.my.core.preferences.createDataStore
import org.koin.core.module.Module
import org.koin.dsl.module

actual val platformModules: Module
    get() = module {
        single { createDataStore() }
        single<HttpClientEngine> { Darwin.create() }
    }