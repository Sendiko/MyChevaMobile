package org.chevalierlab.my.profile.presentation.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import org.chevalierlab.my.core.ui.components.PoppinsText
import org.chevalierlab.my.core.ui.theme.Neutral600
import org.chevalierlab.my.core.ui.theme.Neutral900
import org.chevalierlab.my.core.ui.theme.PoppinsFamily

@Composable
fun ProfileDetailRow(label: String, value: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        PoppinsText(
            text = label,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            color = Neutral600,
         )
        PoppinsText(
            text = value,
            fontWeight = FontWeight.Normal,
            fontSize = 16.sp,
            color = Neutral900,
         )
    }
}