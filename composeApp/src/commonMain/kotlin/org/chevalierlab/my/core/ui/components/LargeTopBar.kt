package org.chevalierlab.my.core.ui.components

import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import org.chevalierlab.my.core.navigation.BookmarkScreen
import org.chevalierlab.my.core.ui.theme.Neutral200
import org.chevalierlab.my.core.ui.theme.Neutral50
import org.chevalierlab.my.core.ui.theme.Neutral900
import org.chevalierlab.my.core.ui.theme.PoppinsFamily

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
                fontFamily = PoppinsFamily(),
                overflow = TextOverflow.Ellipsis
            )
        },
        scrollBehavior = scrollBehavior,
        colors = TopAppBarDefaults.largeTopAppBarColors(
            scrolledContainerColor = Neutral200,
            containerColor = Neutral50,
            titleContentColor = Neutral900,
            navigationIconContentColor = Neutral900
        ),
        navigationIcon = {
            IconButton(onClick = { navigationAction(null) }) {
                Icon(
                    imageVector = navigationIcon,
                    contentDescription = "arrow back"
                )
            }
        },
        actions = {
            IconButton(onClick = { actionAction(BookmarkScreen) }) {
                actionIcon?.let {
                    Icon(
                        imageVector = it,
                        contentDescription = "bookmark"
                    )
                }
            }
        },
    )
}