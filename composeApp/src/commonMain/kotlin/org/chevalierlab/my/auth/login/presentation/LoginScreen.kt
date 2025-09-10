package org.chevalierlab.my.auth.login.presentation

import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import org.chevalierlab.my.core.ui.layout.NotificationBox
import org.chevalierlab.my.core.ui.theme.PoppinsFamily
import org.chevalierlab.my.core.ui.theme.Primary500
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.chevalierlab.my.core.navigation.ResetPasswordScreen as ResetPasswordDestination

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun LoginScreen(
    state: LoginState,
    onEvent: (LoginEvent) -> Unit,
    onNavigate: (destination: Any) -> Unit,
) {

    LaunchedEffect(key1 = state.isSignInFailed) {
        if (state.isSignInFailed) {
            delay(1000)
            onEvent(LoginEvent.OnClearState)
        }
    }

    LaunchedEffect(key1 = state.isSignInSuccessful) {
        if (state.isSignInSuccessful) {
            delay(1000)
            onNavigate(MainGraph)
        }
    }

    NotificationBox(
        message = state.notificationMessage.asComposableString(),
        isErrorNotification = state.isSignInFailed,
        isLoading = state.isLoading,
        content = {
            Scaffold {
                Column(
                    verticalArrangement = Arrangement.Top,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        modifier = Modifier
                            .size(256.dp),
                        painter = painterResource(
                            resource = Res.drawable.chv
                        ),
                        contentDescription = "logo cheva"
                    )
                    Column(
                        modifier = Modifier.padding(bottom = 16.dp)
                    ) {
                        Text(
                            text = "Login",
                            fontSize = 24.sp,
                            modifier = Modifier.fillMaxWidth(),
                            fontFamily = PoppinsFamily(),
                            fontWeight = Bold
                        )
                        Text(
                            text = "Silahkan login dengan username dan password",
                            fontSize = 16.sp,
                            modifier = Modifier.fillMaxWidth(),
                            fontFamily = PoppinsFamily(),
                        )
                    }
                    CustomTextField(
                        modifier = Modifier.fillMaxWidth(),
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
                                imageVector = Icons.Default.Person,
                                contentDescription = null
                            )
                        },
                        keyboardOption = KeyboardOptions(
                            keyboardType = KeyboardType.Text
                        )
                    )
                    CustomPasswordTextField(
                        modifier = Modifier.fillMaxWidth(),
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
                                imageVector = Icons.Rounded.Lock,
                                contentDescription = "password"
                            )
                        },
                    )
                    Text(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                onNavigate(ResetPasswordDestination)
                            },
                        fontSize = 14.sp,
                        text = "Lupa Password?",
                        textAlign = TextAlign.End,
                        fontFamily = PoppinsFamily(),
                        textDecoration = TextDecoration.Underline,
                    )
                    Button(
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Primary500
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 16.dp),
                        onClick = { onEvent(LoginEvent.OnLogin) },
                        content = {
                            Text(
                                text = "Login",
                                fontSize = 16.sp,
                                fontWeight = Bold,
                                fontFamily = PoppinsFamily()
                            )
                        },
                        shape = RoundedCornerShape(8.dp),
                        enabled = !state.isLoading
                    )
                }
            }
        }
    )
}

@Preview
@Composable
private fun LoginScreenPrev() {
    LoginScreen(state = LoginState(), onNavigate = {}, onEvent = {})
}