package org.chevalierlab.my.profile.presentation.component

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.chevalierlab.my.core.ui.components.CustomPasswordTextField
import org.chevalierlab.my.core.ui.components.PoppinsText
import org.chevalierlab.my.core.ui.components.PrimaryButton
import org.chevalierlab.my.core.ui.theme.Error
import org.chevalierlab.my.core.ui.theme.Neutral50
import org.chevalierlab.my.core.ui.theme.PoppinsFamily
import org.chevalierlab.my.core.ui.theme.Primary500

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PasswordSheet(
    modifier: Modifier = Modifier,
    onChange: (pass: String, newPass: String) -> Unit,
    onDismiss: () -> Unit,
    isLoading: Boolean = false,
    isSuccess: Boolean,
    isError: Boolean,
) {
    var pass by remember {
        mutableStateOf("")
    }
    var newPass by remember {
        mutableStateOf("")
    }
    var isPassVisible by remember {
        mutableStateOf(false)
    }
    var isNewPassVisible by remember {
        mutableStateOf(false)
    }
    LaunchedEffect(isError) {
        if (isError) {
            pass = ""
            newPass = ""
        }
    }
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = Neutral50
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            PoppinsText(
                text = "Ubah password",
                fontSize = 18.sp
            )
            AnimatedVisibility(visible = isError) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Error, contentColor = Neutral50)
                ) {
                    PoppinsText(
                        text = "Password salah, mohon ulangi.",
                        modifier = Modifier.padding(vertical = 8.dp, horizontal = 16.dp),
                        fontSize = 12.sp,
                        color = Neutral50,
                    )
                }
            }
            CustomPasswordTextField(
                modifier = Modifier.fillMaxWidth(),
                value = pass,
                onValueChange = { pass = it },
                onPasswordToggle = { isPassVisible = !isPassVisible },
                label = "Password Lama",
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Rounded.Lock,
                        contentDescription = "password"
                    )
                },
                isVisible = isPassVisible
            )
            CustomPasswordTextField(
                modifier = Modifier.fillMaxWidth(),
                value = newPass,
                onValueChange = { newPass = it },
                onPasswordToggle = { isNewPassVisible = !isNewPassVisible },
                label = "Password baru",
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Rounded.Lock,
                        contentDescription = "password"
                    )
                },
                isVisible = isNewPassVisible
            )
            PrimaryButton(
                modifier = Modifier.fillMaxWidth(),
                onClick = { onChange(pass, newPass) },
                enabled = !isLoading,
                text = when {
                    isLoading -> "Loading.."
                    isSuccess -> "Password berhasil diubah."
                    else -> "Ubah"
                }
            )
        }
    }
}