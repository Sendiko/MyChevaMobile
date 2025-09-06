package org.chevalierlab.my.core.ui.layout

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import org.chevalierlab.my.core.ui.layout.library.ContentBoxWithNotification
import org.chevalierlab.my.core.ui.theme.Error
import org.chevalierlab.my.core.ui.theme.Info
import org.chevalierlab.my.core.ui.theme.Neutral50
import org.chevalierlab.my.core.ui.theme.PoppinsFamily
import org.chevalierlab.my.core.ui.theme.Success

@Composable
fun NotificationBox(
    message: String,
    isErrorNotification: Boolean = false,
    isLoading: Boolean = false,
    content: @Composable () -> Unit
) {
    ContentBoxWithNotification(
        message = message,
        isErrorNotification = isErrorNotification,
        isLoading = isLoading,
        containerColor = Success,
        contentColor = Neutral50,
        errorContainerColor = Error,
        contentErrorColor = Neutral50,
        loadingContainerColor = Info,
        loadingContentColor = Neutral50,
        textStyle = TextStyle(fontFamily = PoppinsFamily()),
        content = content
    )
}