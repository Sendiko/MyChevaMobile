package org.chevalierlab.my.core.di

import org.chevalierlab.my.auth.login.data.datasource.LoginDataSource
import org.chevalierlab.my.auth.login.data.datasource.LoginDataSourceImpl
import org.chevalierlab.my.auth.login.data.repository.LoginRepositoryImpl
import org.chevalierlab.my.auth.login.domain.LoginRepository
import org.chevalierlab.my.auth.login.presentation.LoginViewModel
import org.chevalierlab.my.auth.resetpassword.data.datasource.ResetPasswordDataSource
import org.chevalierlab.my.auth.resetpassword.data.datasource.ResetPasswordDatasourceImpl
import org.chevalierlab.my.auth.resetpassword.data.repository.ResetPasswordRepositoryImpl
import org.chevalierlab.my.auth.resetpassword.presentation.ResetPasswordViewModel
import org.chevalierlab.my.core.network.HttpClientFactory
import org.chevalierlab.my.core.preferences.AppPreferences
import org.chevalierlab.my.splashscreen.data.SplashRepositoryImpl
import org.chevalierlab.my.splashscreen.domain.SplashRepository
import org.chevalierlab.my.splashscreen.presentation.SplashViewModel
import org.koin.core.context.loadKoinModules
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

expect val platformModules: Module

val sharedModules = module {
    single { HttpClientFactory.create(get()) }

    singleOf(::SplashRepositoryImpl).bind<SplashRepository>()
    singleOf(::LoginDataSourceImpl).bind<LoginDataSource>()
    singleOf(::LoginRepositoryImpl).bind<LoginRepository>()
    singleOf(::ResetPasswordDatasourceImpl).bind<ResetPasswordDataSource>()
    singleOf(::ResetPasswordRepositoryImpl).bind<ResetPasswordRepositoryImpl>()

    factory { AppPreferences(get()) }
    factory { SplashViewModel(get()) }
    factory { LoginViewModel(get()) }
    factory { ResetPasswordViewModel(get()) }
}