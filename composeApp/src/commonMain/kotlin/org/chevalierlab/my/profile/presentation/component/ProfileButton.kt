package org.chevalierlab.my.profile.presentation.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.chevalierlab.my.core.navigation.EditPasswordScreen
import org.chevalierlab.my.core.navigation.EditUsernameScreen
import org.chevalierlab.my.core.ui.components.PoppinsText
import org.chevalierlab.my.core.ui.theme.PoppinsFamily
import org.chevalierlab.my.core.ui.theme.Primary500

@Composable
fun ProfileButtons(
    onNavigate: (destination: Any) -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth()
    ) {
        OutlinedButton(
            onClick = { onNavigate(EditUsernameScreen) },
            modifier = Modifier.weight(1f),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = Primary500
            ),
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(width = 1.dp, color = Primary500)
        ) {
            PoppinsText(
                text = "Ubah username",
                fontSize = 14.sp,
                color = Primary500
             )
        }
        Spacer(modifier = Modifier.width(16.dp))
        OutlinedButton(
            onClick = { onNavigate(EditPasswordScreen) },
            modifier = Modifier.weight(1f),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = Primary500
            ),
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(width = 1.dp, color = Primary500)
        ) {
            PoppinsText(
                text = "Ubah password",
                fontSize = 14.sp,
                color = Primary500
             )
        }
    }
}