package org.chevalierlab.my.core.di

import org.chevalierlab.my.auth.login.data.datasource.LoginDataSource
import org.chevalierlab.my.auth.login.data.datasource.LoginDataSourceImpl
import org.chevalierlab.my.auth.login.data.repository.LoginRepositoryImpl
import org.chevalierlab.my.auth.login.domain.LoginRepository
import org.chevalierlab.my.auth.login.presentation.LoginViewModel
import org.chevalierlab.my.core.network.HttpClientFactory
import org.chevalierlab.my.core.preferences.AppPreferences
import org.koin.core.context.loadKoinModules
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

expect val platformModules: Module

val sharedModules = module {
    single { HttpClientFactory.create(get()) }

    singleOf(::LoginDataSourceImpl).bind<LoginDataSource>()
    singleOf(::LoginRepositoryImpl).bind<LoginRepository>()

    factory { AppPreferences(get()) }
    factory { LoginViewModel(get()) }
}