package org.chevalierlab.my.dashboard.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.chevalierlab.my.core.ui.components.PoppinsText
import org.chevalierlab.my.core.ui.theme.Neutral300
import org.chevalierlab.my.core.ui.theme.Neutral50
import org.chevalierlab.my.core.ui.theme.Neutral700
import org.chevalierlab.my.core.ui.theme.Neutral900
import org.chevalierlab.my.core.ui.theme.PoppinsFamily

@Composable
fun MenuCard(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
    enabled: Boolean = true,
) {
    Card(
        onClick = onClick,
        modifier = modifier
            .shadow(elevation = 4.dp, shape = CardDefaults.shape),
        enabled = enabled,
        colors = CardDefaults.cardColors(
            containerColor = Neutral50,
            contentColor = Neutral900,
            disabledContentColor = Neutral700,
            disabledContainerColor = Neutral300,
        )
    ) {
        Column(
            Modifier.padding(16.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                modifier = Modifier.size(48.dp)
            )
            PoppinsText(
                text = label,
                 fontSize = 16.sp
            )
        }
    }
}