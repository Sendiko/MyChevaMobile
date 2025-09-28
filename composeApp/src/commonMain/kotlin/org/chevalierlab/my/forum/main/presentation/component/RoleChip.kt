package org.chevalierlab.my.forum.main.presentation.component

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.chevalierlab.my.core.ui.components.PoppinsText
import org.chevalierlab.my.core.ui.theme.Neutral100
import org.chevalierlab.my.core.ui.theme.Primary500

@Composable
fun RoleChip(
    modifier: Modifier = Modifier,
    role: String
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(100.dp),
        color = Primary500
    ) {
        PoppinsText(
            text = role,
            modifier = Modifier.padding(6.dp, 2.dp),
            fontSize = 12.sp,
            color = Neutral100
        )
    }
}