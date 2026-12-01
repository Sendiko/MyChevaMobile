package org.chevalierlab.my.auth.login.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import mychevamobile.composeapp.generated.resources.Res
import mychevamobile.composeapp.generated.resources.chv
import org.chevalierlab.my.core.navigation.MainGraph
import org.chevalierlab.my.core.ui.components.CustomPasswordTextField
import org.chevalierlab.my.core.ui.components.CustomTextField
import org.chevalierlab.my.core.ui.components.PoppinsText
import org.chevalierlab.my.core.ui.components.PrimaryButton
import org.chevalierlab.my.core.ui.layout.NotificationBox
import org.chevalierlab.my.core.ui.theme.ChevaOrange
import org.chevalierlab.my.core.ui.theme.MyChevaTheme
import org.chevalierlab.my.core.ui.theme.NeutralWhite
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import kotlin.time.Duration.Companion.seconds
import org.chevalierlab.my.core.navigation.ResetPasswordScreen as ResetPasswordDestination

@Composable
fun LoginScreen(
    state: LoginState,
    onEvent: (LoginEvent) -> Unit,
    onNavigate: (destination: Any) -> Unit,
) {

    LaunchedEffect(key1 = state.isSignInFailed) {
        if (state.isSignInFailed) {
            delay(1.seconds)
            onEvent(LoginEvent.OnClearState)
        }
    }

    LaunchedEffect(key1 = state.isSignInSuccessful) {
        if (state.isSignInSuccessful) {
            delay(1.seconds)
            onNavigate(MainGraph)
        }
    }

    NotificationBox(
        message = state.notificationMessage.asComposableString(),
        isErrorNotification = state.isSignInFailed,
        isLoading = state.isLoading,
        content = {
            Scaffold(
                containerColor = ChevaOrange
            ) {
                Column(
                    verticalArrangement = Arrangement.Top,
                    modifier = Modifier
                        .fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        modifier = Modifier
                            .size(256.dp)
                            .weight(1f),
                        painter = painterResource(
                            resource = Res.drawable.chv
                        ),
                        contentDescription = "logo cheva"
                    )
                    Column(
                        modifier = Modifier
                            .clip(RoundedCornerShape(
                                topEnd = 16.dp,
                                topStart = 16.dp
                            ))
                            .background(NeutralWhite)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            PoppinsText(
                                text = "Selamat datang kembali!",
                                fontSize = 24.sp,
                                modifier = Modifier.fillMaxWidth(),
                                fontWeight = Bold
                            )
                            PoppinsText(
                                text = "Masuk dengan akun anggota Chevalier Lab untuk melanjutkan.",
                                fontSize = 16.sp,
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }
                        CustomTextField(
                            modifier = Modifier.fillMaxWidth()
                                .padding(horizontal = 16.dp),
                            value = state.usernameText,
                            label = "Username",
                            isError = state.usernameTextState.isError,
                            supportingText = state.usernameTextState.errorMessage,
                            onValueChange = {
                                onEvent(LoginEvent.OnUsernameChanged(it))
                            },
                            onClearClick = {
                                onEvent(LoginEvent.OnUsernameCleared)
                            },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Outlined.Person,
                                    contentDescription = null
                                )
                            },
                            keyboardOption = KeyboardOptions(
                                keyboardType = KeyboardType.Text
                            )
                        )
                        Spacer(Modifier.height(8.dp))
                        CustomPasswordTextField(
                            modifier = Modifier.fillMaxWidth()
                                .padding(horizontal = 16.dp),
                            value = state.passwordText,
                            label = "Password",
                            isVisible = state.isPasswordVisible,
                            isError = state.passwordTextState.isError,
                            supportingText = state.passwordTextState.errorMessage,
                            onValueChange = {
                                onEvent(LoginEvent.OnPasswordChanged(it))
                            },
                            onPasswordToggle = {
                                onEvent(LoginEvent.OnPasswordVisibilityToggle(it))
                            },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Outlined.Lock,
                                    contentDescription = "Password"
                                )
                            },
                        )
                        Spacer(Modifier.height(8.dp))
                        PoppinsText(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onNavigate(ResetPasswordDestination)
                                }
                                .padding(horizontal = 16.dp),
                            fontSize = 14.sp,
                            text = "Lupa Password?",
                            textAlign = TextAlign.End,
                            textDecoration = TextDecoration.Underline,
                        )
                        Spacer(Modifier.height(8.dp))
                        PrimaryButton(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp),
                            onClick = { onEvent(LoginEvent.OnLogin) },
                            enabled = !state.isLoading,
                            text = "Login"
                        )
                        Spacer(Modifier.height(8.dp))
                    }
                }
            }
        }
    )
}

@Preview
@Composable
private fun LoginScreenPrev() {
    MyChevaTheme {
        LoginScreen(
            state = LoginState(),
            onNavigate = {},
            onEvent = {}
        )
    }
}