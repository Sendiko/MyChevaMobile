package org.chevalierlab.my.announcement.bookmark.presentation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.chevalierlab.my.announcement.bookmark.presentation.components.BookmarkCard
import org.chevalierlab.my.core.ui.components.CenteredAppBar
import org.chevalierlab.my.core.ui.components.ChevaPullToRefreshBox
import org.jetbrains.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookmarkScreen(
    state: BookmarkState,
    onEvent: (BookmarkEvent) -> Unit,
    onNavigate: (destination: Any?) -> Unit,
) {
    Scaffold(
        topBar = {
            CenteredAppBar(
                title = "Bookmark",
                onNavigateBack = { onNavigate(null) },
            )
        },
        content = { paddingValues ->
            val contentPadding = PaddingValues(
                top = 16.dp,
                bottom = paddingValues.calculateBottomPadding() + 16.dp,
                start = 16.dp,
                end = 16.dp
            )
            ChevaPullToRefreshBox(
                isRefreshing = state.isRefreshing,
                onRefresh = { onEvent(BookmarkEvent.OnRefresh) },
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = paddingValues.calculateTopPadding()),
            ) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = contentPadding
                ) {
                    items(state.bookmarks) {
                        BookmarkCard(
                            bookmark = it,
                            onRemoveBookmark = {
                                onEvent(BookmarkEvent.OnRemoveBookmark(it))
                            },
                        )
                    }
                }
            }
        }
    )
}

@Preview
@Composable
private fun BookmarkScreenPrev() {
    BookmarkScreen(
        state = BookmarkState(),
        onEvent = { },
        onNavigate = { }
    )
}