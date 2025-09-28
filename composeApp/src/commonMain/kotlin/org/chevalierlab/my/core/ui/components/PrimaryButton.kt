package org.chevalierlab.my.core.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.chevalierlab.my.auth.login.presentation.LoginEvent
import org.chevalierlab.my.core.ui.theme.Neutral400
import org.chevalierlab.my.core.ui.theme.Neutral50
import org.chevalierlab.my.core.ui.theme.Neutral600
import org.chevalierlab.my.core.ui.theme.Primary500

@Composable
fun PrimaryButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    text: String,
    enabled: Boolean = true,
) {
    Button(
        colors = ButtonDefaults.buttonColors(
            containerColor = Primary500,
            contentColor = Neutral50,
            disabledContainerColor = Neutral400,
            disabledContentColor = Neutral600
        ),
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        onClick = onClick,
        content = {
            PoppinsText(
                text = text,
                fontSize = 16.sp,
                fontWeight = Bold,
                color = Neutral50
            )
        },
        shape = RoundedCornerShape(8.dp),
        enabled = enabled
    )
}