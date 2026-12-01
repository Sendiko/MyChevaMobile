package org.chevalierlab.my.core.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import org.chevalierlab.my.core.navigation.BookmarkScreen
import org.chevalierlab.my.core.ui.theme.ChevaSpacing

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LargeTopBar(
    modifier: Modifier = Modifier,
    title: String,
    navigationIcon: ImageVector,
    navigationAction: (any: Any?) -> Unit,
    actionIcon: ImageVector? = null,
    actionAction: (any: Any?) -> Unit = {},
    scrollBehavior: TopAppBarScrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()
) {
    LargeTopAppBar(
        modifier = modifier,
        title = {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        },
        scrollBehavior = scrollBehavior,
        colors = TopAppBarDefaults.largeTopAppBarColors(
            scrolledContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            containerColor = MaterialTheme.colorScheme.surface,
            titleContentColor = MaterialTheme.colorScheme.onSurface,
            navigationIconContentColor = MaterialTheme.colorScheme.onSurface,
            actionIconContentColor = MaterialTheme.colorScheme.onSurface,
        ),
        navigationIcon = {
            IconButton(
                onClick = { navigationAction(null) },
                modifier = Modifier.size(ChevaSpacing.minTouchTarget),
            ) {
                Icon(
                    imageVector = navigationIcon,
                    contentDescription = "Kembali",
                )
            }
        },
        actions = {
            if (actionIcon != null) {
                IconButton(
                    onClick = { actionAction(BookmarkScreen) },
                    modifier = Modifier.size(ChevaSpacing.minTouchTarget),
                ) {
                    Icon(
                        imageVector = actionIcon,
                        contentDescription = "Aksi",
                    )
                }
            }
        },
    )
}
