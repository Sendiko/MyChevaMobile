package org.chevalierlab.my.core.di

import org.chevalierlab.my.announcement.bookmark.presentation.BookmarkViewModel
import org.chevalierlab.my.announcement.core.data.datasource.AnnouncementLocalDataSource
import org.chevalierlab.my.announcement.core.data.datasource.AnnouncementLocalDataSourceImpl
import org.chevalierlab.my.announcement.core.data.datasource.AnnouncementRemoteDataSource
import org.chevalierlab.my.announcement.core.data.datasource.AnnouncementRemoteDataSourceImpl
import org.chevalierlab.my.announcement.core.data.repository.AnnouncementRepositoryImpl
import org.chevalierlab.my.announcement.core.domain.AnnouncementRepository
import org.chevalierlab.my.announcement.main.presentation.AnnouncementViewModel
import org.chevalierlab.my.attendance.data.datasource.AttendanceDataSource
import org.chevalierlab.my.attendance.data.datasource.AttendanceDataSourceImpl
import org.chevalierlab.my.attendance.data.repository.AttendanceRepositoryImpl
import org.chevalierlab.my.attendance.domain.AttendanceRepository
import org.chevalierlab.my.attendance.presentation.AttendanceViewModel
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
import org.chevalierlab.my.dashboard.data.datasource.DashboardDataSource
import org.chevalierlab.my.dashboard.data.datasource.DashboardDataSourceImpl
import org.chevalierlab.my.dashboard.data.repository.DashboardRepositoryImpl
import org.chevalierlab.my.dashboard.domain.DashboardRepository
import org.chevalierlab.my.dashboard.presentation.DashboardViewModel
import org.chevalierlab.my.forum.add.data.AddPostRepositoryImpl
import org.chevalierlab.my.forum.add.domain.AddPostRepository
import org.chevalierlab.my.forum.add.presentation.AddPostForumViewModel
import org.chevalierlab.my.forum.core.data.datasource.ForumDataSource
import org.chevalierlab.my.forum.core.data.datasource.ForumDataSourceImpl
import org.chevalierlab.my.forum.main.data.ForumRepositoryImpl
import org.chevalierlab.my.forum.main.domain.ForumRepository
import org.chevalierlab.my.forum.main.presentation.ForumViewModel
import org.chevalierlab.my.forum.replies.data.RepliesRepositoryImpl
import org.chevalierlab.my.forum.replies.domain.RepliesRepository
import org.chevalierlab.my.forum.replies.presentation.RepliesViewModel
import org.chevalierlab.my.meeting.core.data.datasource.MeetingDataSource
import org.chevalierlab.my.meeting.core.data.datasource.MeetingDataSourceImpl
import org.chevalierlab.my.meeting.detail.data.DetailMeetingRepositoryImpl
import org.chevalierlab.my.meeting.detail.domain.DetailMeetingRepository
import org.chevalierlab.my.meeting.detail.presentation.DetailMeetingViewModel
import org.chevalierlab.my.meeting.main.data.MeetingsRepositoryImpl
import org.chevalierlab.my.meeting.main.domain.MeetingsRepository
import org.chevalierlab.my.meeting.main.presentation.MeetingsViewModel
import org.chevalierlab.my.profile.data.datasource.ProfileDataSource
import org.chevalierlab.my.profile.data.datasource.ProfileDataSourceImpl
import org.chevalierlab.my.profile.data.repository.ProfileRepositoryImpl
import org.chevalierlab.my.profile.domain.ProfileRepository
import org.chevalierlab.my.profile.presentation.ProfileViewModel
import org.chevalierlab.my.roadmap.data.datasource.RoadMapDataSource
import org.chevalierlab.my.roadmap.data.datasource.RoadMapDataSourceImpl
import org.chevalierlab.my.roadmap.data.repository.RoadMapRepositoryImpl
import org.chevalierlab.my.roadmap.domain.RoadMapRepository
import org.chevalierlab.my.roadmap.presentation.RoadMapViewModel
import org.chevalierlab.my.splashscreen.data.SplashRepositoryImpl
import org.chevalierlab.my.splashscreen.data.datasource.SplashDataSource
import org.chevalierlab.my.splashscreen.data.datasource.SplashDataSourceImpl
import org.chevalierlab.my.splashscreen.domain.SplashRepository
import org.chevalierlab.my.splashscreen.presentation.SplashViewModel
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

expect val platformModules: Module

val sharedModules = module {
    single { HttpClientFactory.create(get()) }

    singleOf(::SplashDataSourceImpl).bind<SplashDataSource>()
    singleOf(::SplashRepositoryImpl).bind<SplashRepository>()
    singleOf(::LoginDataSourceImpl).bind<LoginDataSource>()
    singleOf(::LoginRepositoryImpl).bind<LoginRepository>()
    singleOf(::ResetPasswordDatasourceImpl).bind<ResetPasswordDataSource>()
    singleOf(::ResetPasswordRepositoryImpl).bind<ResetPasswordRepositoryImpl>()
    singleOf(::MeetingDataSourceImpl).bind<MeetingDataSource>()
    singleOf(::MeetingsRepositoryImpl).bind<MeetingsRepository>()
    singleOf(::DetailMeetingRepositoryImpl).bind<DetailMeetingRepository>()
    singleOf(::ProfileDataSourceImpl).bind<ProfileDataSource>()
    singleOf(::ProfileRepositoryImpl).bind<ProfileRepository>()
    singleOf(::DashboardDataSourceImpl).bind<DashboardDataSource>()
    singleOf(::DashboardRepositoryImpl).bind<DashboardRepository>()
    singleOf(::AttendanceDataSourceImpl).bind<AttendanceDataSource>()
    singleOf(::AttendanceRepositoryImpl).bind<AttendanceRepository>()
    singleOf(::RoadMapDataSourceImpl).bind<RoadMapDataSource>()
    singleOf(::RoadMapRepositoryImpl).bind<RoadMapRepository>()
    singleOf(::AnnouncementRemoteDataSourceImpl).bind<AnnouncementRemoteDataSource>()
    singleOf(::AnnouncementLocalDataSourceImpl).bind<AnnouncementLocalDataSource>()
    singleOf(::AnnouncementRepositoryImpl).bind<AnnouncementRepository>()
    singleOf(::ForumDataSourceImpl).bind<ForumDataSource>()
    singleOf(::ForumRepositoryImpl).bind<ForumRepository>()
    singleOf(::AddPostRepositoryImpl).bind<AddPostRepository>()
    singleOf(::RepliesRepositoryImpl).bind<RepliesRepository>()

    factory { AppPreferences(get()) }
    factory { SplashViewModel(get()) }
    factory { LoginViewModel(get()) }
    factory { ResetPasswordViewModel(get()) }
    factory { MeetingsViewModel(get()) }
    factory { DetailMeetingViewModel(get()) }
    factory { ProfileViewModel(get()) }
    factory { DashboardViewModel(get()) }
    factory { AttendanceViewModel(get()) }
    factory { RoadMapViewModel(get()) }
    factory { AnnouncementViewModel(get()) }
    factory { BookmarkViewModel(get()) }
    factory { ForumViewModel(get()) }
    factory { AddPostForumViewModel(get()) }
    factory { RepliesViewModel(get()) }
}