package org.chevalierlab.my.core


import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import org.chevalierlab.my.announcement.bookmark.presentation.BookmarkScreen
import org.chevalierlab.my.announcement.bookmark.presentation.BookmarkViewModel
import org.chevalierlab.my.announcement.main.presentation.AnnouncementScreen
import org.chevalierlab.my.announcement.main.presentation.AnnouncementViewModel
import org.chevalierlab.my.attendance.presentation.AttendanceScreen
import org.chevalierlab.my.attendance.presentation.AttendanceViewModel
import org.chevalierlab.my.auth.login.presentation.LoginScreen
import org.chevalierlab.my.auth.login.presentation.LoginViewModel
import org.chevalierlab.my.auth.resetpassword.presentation.ResetPasswordScreen
import org.chevalierlab.my.auth.resetpassword.presentation.ResetPasswordViewModel
import org.chevalierlab.my.core.navigation.*
import org.chevalierlab.my.core.ui.theme.MyChevaTheme
import org.chevalierlab.my.dashboard.presentation.DashboardScreen
import org.chevalierlab.my.dashboard.presentation.DashboardViewModel
import org.chevalierlab.my.forum.add.presentation.AddPostForumViewModel
import org.chevalierlab.my.forum.add.presentation.AddPostScreen
import org.chevalierlab.my.forum.main.presentation.ForumScreen
import org.chevalierlab.my.forum.main.presentation.ForumViewModel
import org.chevalierlab.my.forum.replies.presentation.RepliesScreen
import org.chevalierlab.my.forum.replies.presentation.RepliesViewModel
import org.chevalierlab.my.meeting.detail.presentation.DetailMeetingScreen
import org.chevalierlab.my.meeting.detail.presentation.DetailMeetingViewModel
import org.chevalierlab.my.meeting.main.presentation.MeetingsScreen
import org.chevalierlab.my.meeting.main.presentation.MeetingsViewModel
import org.chevalierlab.my.profile.presentation.ProfileScreen
import org.chevalierlab.my.profile.presentation.ProfileViewModel
import org.chevalierlab.my.roadmap.presentation.RoadMapScreen
import org.chevalierlab.my.roadmap.presentation.RoadMapViewModel
import org.chevalierlab.my.splashscreen.presentation.SplashScreen
import org.chevalierlab.my.splashscreen.presentation.SplashViewModel
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel
import org.chevalierlab.my.core.navigation.LoginScreen as LoginDestination
import org.chevalierlab.my.core.navigation.ResetPasswordScreen as ResetPasswordDestination
import org.chevalierlab.my.core.navigation.SplashScreen as SplashDestination

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
@Preview
fun App() {
    MyChevaTheme {
        val navController = rememberNavController()
        SharedTransitionLayout {
            NavHost(
                navController = navController,
                startDestination = AuthGraph,
                modifier = Modifier
                    .padding()
                    .fillMaxSize(),
                enterTransition = {
                    slideIntoContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.Left,
                    )
                },
                exitTransition = {
                    fadeOut()
                }
            ) {
                navigation<AuthGraph>(
                    startDestination = SplashDestination
                ) {
                    composable<SplashDestination> {
                        val viewModel = koinViewModel<SplashViewModel>()
                        val state by viewModel.state.collectAsStateWithLifecycle()

                        SplashScreen(
                            state = state,
                            onEvent = viewModel::onEvent,
                            onNavigate = {
                                navController.navigate(it) {
                                    popUpTo(it) { inclusive = true }
                                }
                            }
                        )
                    }
                    composable<LoginDestination> {
                        val viewModel = koinViewModel<LoginViewModel>()
                        val state by viewModel.state.collectAsStateWithLifecycle()

                        LoginScreen(
                            state = state,
                            onEvent = viewModel::onEvent,
                            onNavigate = {
                                navController.navigate(it) {
                                    popUpTo(it) { inclusive = true }
                                }
                            },
                        )
                    }
                    composable<ResetPasswordDestination> {
                        val viewModel = koinViewModel<ResetPasswordViewModel>()
                        val state by viewModel.state.collectAsStateWithLifecycle()
                        ResetPasswordScreen(
                            state = state,
                            onEvent = viewModel::onEvent,
                            onNavigateBack = {
                                navController.navigateUp()
                            }
                        )
                    }
                }
                navigation<MainGraph>(
                    startDestination = DashboardScreen
                ) {
                    composable<DashboardScreen> {
                        val viewModel = koinViewModel<DashboardViewModel>()
                        val state by viewModel.state.collectAsStateWithLifecycle()

                        DashboardScreen(
                            state = state,
                            onEvent = viewModel::onEvent,
                            onNavigate = { navController.navigate(it) },
                            animatedContentScope = this
                        )
                    }
                    composable<ProfileScreen> {
                        val viewModel = koinViewModel<ProfileViewModel>()
                        val state by viewModel.state.collectAsStateWithLifecycle()
                        ProfileScreen(
                            state = state,
                            onEvent = viewModel::onEvent,
                            onNavigate = {
                                if (it is SplashDestination) {
                                    navController.navigate(it) { popUpTo(it) { inclusive = false } }
                                } else {
                                    navController.navigate(it)
                                }
                            }
                        )
                    }
                    composable<ScheduleScreen> {
                        val viewModel = koinViewModel<MeetingsViewModel>()
                        val state by viewModel.state.collectAsStateWithLifecycle()
                        MeetingsScreen(
                            state = state,
                            onEvent = viewModel::onEvent,
                            animatedVisibilityScope = this,
                            onNavigate = {
                                if (it.isNotBlank()) {
                                    navController.navigate(DetailSchedule(it))
                                } else navController.navigateUp()
                            }
                        )
                    }
                    composable<DetailSchedule> {
                        val args = it.toRoute<DetailSchedule>()
                        val viewModel = koinViewModel<DetailMeetingViewModel>()
                        val state by viewModel.state.collectAsStateWithLifecycle()
                        DetailMeetingScreen(
                            meetingId = args.eventId,
                            state = state,
                            onEvent = viewModel::onEvent,
                            onNavigateBack = {
                                navController.navigateUp()
                            }
                        )
                    }
                    composable<AttendanceScreen> {
                        val viewModel = koinViewModel<AttendanceViewModel>()
                        val state by viewModel.state.collectAsStateWithLifecycle()

                        AttendanceScreen(
                            state = state,
                            onEvent = viewModel::onEvent,
                            onNavigateBack = { navController.navigateUp() },
                            animatedContentScope = this
                        )
                    }
                    composable<RoadmapScreen> {
                        val viewModel = koinViewModel<RoadMapViewModel>()
                        val state by viewModel.state.collectAsStateWithLifecycle()

                        RoadMapScreen(
                            state = state,
                            onEvent = viewModel::onEvent,
                            animationVisibility = this,
                            onNavigateBack = { navController.navigateUp() },
                            divisionId = it.toRoute<RoadmapScreen>().divisionId,
                        )
                    }
                    composable<AnnouncementScreen> {
                        val viewModel = koinViewModel<AnnouncementViewModel>()
                        val state by viewModel.state.collectAsStateWithLifecycle()

                        AnnouncementScreen(
                            state = state,
                            onEvent = viewModel::onEvent,
                            onNavigate = { destination ->
                                if (destination == null) {
                                    navController.navigateUp()
                                } else navController.navigate(destination)
                            },
                            animatedContentScope = this
                        )
                    }
                    composable<BookmarkScreen> {
                        val viewModel = koinViewModel<BookmarkViewModel>()
                        val state by viewModel.state.collectAsStateWithLifecycle()

                        BookmarkScreen(
                            state = state,
                            onEvent = viewModel::onEvent,
                            onNavigate = {
                                if (it == null) {
                                    navController.navigateUp()
                                } else navController.navigate(it)
                            }
                        )
                    }
                    composable<ForumScreen> {
                        val viewModel = koinViewModel<ForumViewModel>()
                        val state by viewModel.state.collectAsStateWithLifecycle()

                        ForumScreen(
                            state = state,
                            onEvent = viewModel::onEvent,
                            onNavigate = { destination ->
                                if (destination == null) {
                                    navController.navigateUp()
                                } else {
                                    navController.navigate(destination)
                                }
                            },
                            animatedContentScope = this
                        )
                    }
                    composable<PostScreen> {
                        val viewModel = koinViewModel<AddPostForumViewModel>()
                        val state by viewModel.state.collectAsStateWithLifecycle()
                        AddPostScreen(
                            state = state,
                            onEvent = viewModel::onEvent,
                            onNavigateBack = { navController.navigateUp() }
                        )
                    }
                    composable<RepliesScreen> {
                        val viewModel = koinViewModel<RepliesViewModel>()
                        val state by viewModel.state.collectAsStateWithLifecycle()
                        RepliesScreen(
                            state = state,
                            onEvent = viewModel::onEvent,
                            onNavigateBack = { navController.navigateUp() },
                            forumId = it.toRoute<RepliesScreen>().forumId,
                        )
                    }
                }
            }
        }
    }
}