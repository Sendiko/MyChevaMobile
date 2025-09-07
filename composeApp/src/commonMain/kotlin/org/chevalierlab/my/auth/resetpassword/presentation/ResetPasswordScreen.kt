package org.chevalierlab.my.auth.resetpassword.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import mychevamobile.composeapp.generated.resources.Res
import mychevamobile.composeapp.generated.resources.chv
import org.chevalierlab.my.core.ui.components.CustomTextField
import org.chevalierlab.my.core.ui.layout.NotificationBox
import org.chevalierlab.my.core.ui.theme.PoppinsFamily
import org.chevalierlab.my.core.ui.theme.Primary500
import org.chevalierlab.my.core.ui.theme.Primary950
import org.jetbrains.compose.resources.painterResource


@Composable
fun ResetPasswordScreen(
    state: ResetPasswordState,
    onEvent: (ResetPasswordEvent) -> Unit,
    onNavigateBack: () -> Unit,
) {

    LaunchedEffect(key1 = state.notificationMessage) {
        if (state.notificationMessage.asString().isNotBlank()) {
            delay(2000)
            onEvent(ResetPasswordEvent.ClearState)
        }
    }

    LaunchedEffect(key1 = state.isRequestSuccess) {
        if (state.isRequestSuccess) {
            delay(2000)
            onNavigateBack()
        }
    }


    NotificationBox(
        message = state.notificationMessage.asComposableString(),
        isLoading = state.isLoading,
        isErrorNotification = state.isRequestFailed
    ) {
        Column(
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Image(
                modifier = Modifier
                    .size(256.dp),
                painter = painterResource(resource = Res.drawable.chv),
                contentDescription = "logo cheva"
            )
            Column(
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {
                Text(
                    text = "Reset Password",
                    fontSize = 24.sp,
                    modifier = Modifier.fillMaxWidth(),
                    fontFamily = PoppinsFamily(),
                    fontWeight = Bold
                )
                Text(
                    text = "Gunakan email anda untuk reset password",
                    fontSize = 16.sp,
                    modifier = Modifier.fillMaxWidth(),
                    fontFamily = PoppinsFamily(),
                )
            }
            CustomTextField(
                label = "Masukkan email anda",
                value = state.emailText,
                onValueChange = { onEvent(ResetPasswordEvent.OnEmailTextChange(it)) },
                onClearClick = { onEvent(ResetPasswordEvent.OnEmailTextChange("")) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                leadingIcon = {
                    Icon(imageVector = Icons.Default.Email, contentDescription = "email")
                }
            )
            Button(
                colors = ButtonDefaults
                    .buttonColors(
                        containerColor = Primary500
                    ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                onClick = {
                    onEvent(ResetPasswordEvent.OnResetPassword(state.token, state.emailText))
                },
                content = {
                    Text(text = "Reset Password", fontFamily = PoppinsFamily())
                },
                shape = RoundedCornerShape(8.dp)
            )
            Spacer(modifier = Modifier.height(32.dp))
            TextButton(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                onClick = onNavigateBack,
                content = {
                    Text(
                        text = "Kembali ke halaman login",
                        fontWeight = FontWeight.Normal,
                        textAlign = TextAlign.Center,
                        fontFamily = PoppinsFamily(),
                        color = Primary950
                    )
                },
            )
        }
    }
}