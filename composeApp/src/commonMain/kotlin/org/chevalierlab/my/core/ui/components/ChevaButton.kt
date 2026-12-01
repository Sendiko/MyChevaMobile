package org.chevalierlab.my.core.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import org.chevalierlab.my.core.ui.theme.ChevaMotion
import org.chevalierlab.my.core.ui.theme.ChevaShapes
import org.chevalierlab.my.core.ui.theme.ChevaSpacing

/**
 * Primary filled action button (`button-primary` from DESIGN.md).
 * Uses high-contrast deep orange (#914D00) with white label, 16dp corner radius, and 48dp min height.
 */
@Composable
fun ChevaPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isLoading: Boolean = false,
) {
    val active = enabled && !isLoading
    val containerColor by animateColorAsState(
        targetValue = if (active) {
            MaterialTheme.colorScheme.primary
        } else {
            MaterialTheme.colorScheme.surfaceContainerHigh
        },
        animationSpec = ChevaMotion.stateChangeSpec(),
        label = "ChevaPrimaryButtonContainer",
    )
    val contentColor by animateColorAsState(
        targetValue = if (active) {
            MaterialTheme.colorScheme.onPrimary
        } else {
            MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
        },
        animationSpec = ChevaMotion.stateChangeSpec(),
        label = "ChevaPrimaryButtonContent",
    )

    Button(
        onClick = onClick,
        modifier = modifier.heightIn(min = ChevaSpacing.minTouchTarget),
        enabled = active,
        shape = ChevaShapes.Md,
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor,
            disabledContainerColor = containerColor,
            disabledContentColor = contentColor,
        ),
        contentPadding = PaddingValues(
            horizontal = ChevaSpacing.pageMargin,
            vertical = ChevaSpacing.gutterMd,
        ),
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.size(18.dp),
                strokeWidth = 2.dp,
                color = MaterialTheme.colorScheme.primary,
            )
            Spacer(modifier = Modifier.width(ChevaSpacing.gutterSm))
        }
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

/**
 * Brand-accent tonal button using `primaryContainer` (#EF8619) or `secondaryContainer` (#FFE0C7).
 */
@Composable
fun ChevaTonalButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    useBrandAccent: Boolean = false,
) {
    val containerColor = if (useBrandAccent) {
        MaterialTheme.colorScheme.primaryContainer
    } else {
        MaterialTheme.colorScheme.secondaryContainer
    }
    val contentColor = if (useBrandAccent) {
        MaterialTheme.colorScheme.onPrimaryContainer
    } else {
        MaterialTheme.colorScheme.onSecondaryContainer
    }

    FilledTonalButton(
        onClick = onClick,
        modifier = modifier.heightIn(min = ChevaSpacing.minTouchTarget),
        enabled = enabled,
        shape = ChevaShapes.Md,
        colors = ButtonDefaults.filledTonalButtonColors(
            containerColor = containerColor,
            contentColor = contentColor,
            disabledContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
        ),
        contentPadding = PaddingValues(
            horizontal = ChevaSpacing.pageMargin,
            vertical = ChevaSpacing.gutterMd,
        ),
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

/**
 * Secondary outlined button with hairline `outlineVariant` (#E3CFC0) border.
 */
@Composable
fun ChevaSecondaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.heightIn(min = ChevaSpacing.minTouchTarget),
        enabled = enabled,
        shape = ChevaShapes.Md,
        border = BorderStroke(
            width = 1.dp,
            color = if (enabled) {
                MaterialTheme.colorScheme.outlineVariant
            } else {
                MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
            },
        ),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
            contentColor = MaterialTheme.colorScheme.primary,
            disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
        ),
        contentPadding = PaddingValues(
            horizontal = ChevaSpacing.pageMargin,
            vertical = ChevaSpacing.gutterMd,
        ),
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

/**
 * Button with leading or trailing icon (`button-with-icon` from DESIGN.md).
 */
@Composable
fun ChevaButtonWithIcon(
    text: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isLoading: Boolean = false,
    iconContentDescription: String? = null,
    trailingIcon: Boolean = false,
    containerColor: Color = MaterialTheme.colorScheme.primary,
    contentColor: Color = MaterialTheme.colorScheme.onPrimary,
) {
    val active = enabled && !isLoading
    val animatedContainer by animateColorAsState(
        targetValue = if (active) containerColor else MaterialTheme.colorScheme.surfaceContainerHigh,
        animationSpec = ChevaMotion.stateChangeSpec(),
        label = "ChevaButtonWithIconContainer",
    )
    val animatedContent by animateColorAsState(
        targetValue = if (active) contentColor else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
        animationSpec = ChevaMotion.stateChangeSpec(),
        label = "ChevaButtonWithIconContent",
    )

    Button(
        onClick = onClick,
        modifier = modifier.heightIn(min = ChevaSpacing.minTouchTarget),
        enabled = active,
        shape = ChevaShapes.Md,
        colors = ButtonDefaults.buttonColors(
            containerColor = animatedContainer,
            contentColor = animatedContent,
            disabledContainerColor = animatedContainer,
            disabledContentColor = animatedContent,
        ),
        contentPadding = PaddingValues(
            horizontal = ChevaSpacing.pageMargin,
            vertical = ChevaSpacing.gutterMd,
        ),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(18.dp),
                    strokeWidth = 2.dp,
                    color = MaterialTheme.colorScheme.primary,
                )
                Spacer(modifier = Modifier.width(ChevaSpacing.gutterSm))
            } else if (!trailingIcon) {
                Icon(
                    imageVector = icon,
                    contentDescription = iconContentDescription,
                    modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(ChevaSpacing.gutterSm))
            }

            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )

            if (!isLoading && trailingIcon) {
                Spacer(modifier = Modifier.width(ChevaSpacing.gutterSm))
                Icon(
                    imageVector = icon,
                    contentDescription = iconContentDescription,
                    modifier = Modifier.size(18.dp),
                )
            }
        }
    }
}

enum class ChevaIconButtonVariant {
    Standard,
    Filled,
    Tonal,
    Outlined,
}

/**
 * Icon button (`button-icon` from DESIGN.md) maintaining a minimum 48dp touch target.
 */
@Composable
fun ChevaIconButton(
    icon: ImageVector,
    contentDescription: String?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    variant: ChevaIconButtonVariant = ChevaIconButtonVariant.Standard,
) {
    val sizedModifier = modifier.size(ChevaSpacing.minTouchTarget)
    when (variant) {
        ChevaIconButtonVariant.Standard -> {
            IconButton(
                onClick = onClick,
                modifier = sizedModifier,
                enabled = enabled,
                colors = IconButtonDefaults.iconButtonColors(
                    contentColor = MaterialTheme.colorScheme.onSurface,
                    disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
                ),
            ) {
                Icon(imageVector = icon, contentDescription = contentDescription)
            }
        }

        ChevaIconButtonVariant.Filled -> {
            FilledIconButton(
                onClick = onClick,
                modifier = sizedModifier,
                enabled = enabled,
                shape = ChevaShapes.Full,
                colors = IconButtonDefaults.filledIconButtonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                    disabledContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                    disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
                ),
            ) {
                Icon(imageVector = icon, contentDescription = contentDescription)
            }
        }

        ChevaIconButtonVariant.Tonal -> {
            FilledTonalIconButton(
                onClick = onClick,
                modifier = sizedModifier,
                enabled = enabled,
                shape = ChevaShapes.Full,
                colors = IconButtonDefaults.filledTonalIconButtonColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                    disabledContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                    disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
                ),
            ) {
                Icon(imageVector = icon, contentDescription = contentDescription)
            }
        }

        ChevaIconButtonVariant.Outlined -> {
            OutlinedIconButton(
                onClick = onClick,
                modifier = sizedModifier,
                enabled = enabled,
                shape = ChevaShapes.Full,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                colors = IconButtonDefaults.outlinedIconButtonColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                    contentColor = MaterialTheme.colorScheme.onSurface,
                    disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
                ),
            ) {
                Icon(imageVector = icon, contentDescription = contentDescription)
            }
        }
    }
}
