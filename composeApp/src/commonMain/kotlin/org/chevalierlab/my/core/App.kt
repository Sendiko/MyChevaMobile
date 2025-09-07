package org.chevalierlab.my.core


import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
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
import org.chevalierlab.my.auth.login.presentation.LoginScreen
import org.chevalierlab.my.auth.login.presentation.LoginViewModel
import org.chevalierlab.my.auth.resetpassword.presentation.ResetPasswordScreen
import org.chevalierlab.my.auth.resetpassword.presentation.ResetPasswordViewModel
import org.chevalierlab.my.core.navigation.AuthGraph
import org.chevalierlab.my.core.ui.theme.MyChevaTheme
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
        SharedTransitionScope {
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
            }
        }
    }
}