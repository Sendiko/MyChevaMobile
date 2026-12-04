package org.chevalierlab.my.core.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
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
import org.chevalierlab.my.core.ui.theme.ChevaTheme

enum class ChevaChipVariant {
    Default,
    Primary,
    Secondary,
    Success,
    Info,
    Warning,
    Error,
}

/**
 * Pill-shaped action chip (`chip-action` from DESIGN.md).
 */
@Composable
fun ChevaActionChip(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    Surface(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier
            .minimumInteractiveComponentSize()
            .heightIn(min = 36.dp),
        shape = ChevaShapes.Full,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        contentColor = MaterialTheme.colorScheme.onSurface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    ) {
        Row(
            modifier = Modifier.padding(
                horizontal = ChevaSpacing.gutterLg,
                vertical = ChevaSpacing.gutterSm,
            ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

/**
 * Selectable / dismissible input or filter chip (`chip-input` from DESIGN.md)
 * with 120ms animated selection state.
 */
@Composable
fun ChevaInputChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    onDismiss: (() -> Unit)? = null,
) {
    val containerColor by animateColorAsState(
        targetValue = when {
            !enabled -> MaterialTheme.colorScheme.surfaceDim
            selected -> MaterialTheme.colorScheme.secondaryContainer
            else -> MaterialTheme.colorScheme.surfaceContainerLowest
        },
        animationSpec = ChevaMotion.stateChangeSpec(),
        label = "InputChipContainer",
    )
    val contentColor by animateColorAsState(
        targetValue = when {
            !enabled -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
            selected -> MaterialTheme.colorScheme.onSecondaryContainer
            else -> MaterialTheme.colorScheme.onSurface
        },
        animationSpec = ChevaMotion.stateChangeSpec(),
        label = "InputChipContent",
    )
    val borderColor by animateColorAsState(
        targetValue = if (selected) {
            MaterialTheme.colorScheme.primary
        } else {
            MaterialTheme.colorScheme.outlineVariant
        },
        animationSpec = ChevaMotion.stateChangeSpec(),
        label = "InputChipBorder",
    )

    Surface(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier
            .minimumInteractiveComponentSize()
            .heightIn(min = 36.dp),
        shape = ChevaShapes.Full,
        color = containerColor,
        contentColor = contentColor,
        border = BorderStroke(1.dp, borderColor),
    ) {
        Row(
            modifier = Modifier.padding(
                start = ChevaSpacing.gutterLg,
                end = if (onDismiss != null) ChevaSpacing.gutterSm else ChevaSpacing.gutterLg,
                top = ChevaSpacing.gutterXs,
                bottom = ChevaSpacing.gutterXs,
            ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(ChevaSpacing.gutterXs),
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            if (onDismiss != null) {
                IconButton(
                    onClick = onDismiss,
                    enabled = enabled,
                    modifier = Modifier.size(20.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = "Hapus $label",
                        modifier = Modifier.size(14.dp),
                    )
                }
            }
        }
    }
}

/**
 * Icon-equipped status/category chip (`chip-with-icon` from DESIGN.md).
 */
@Composable
fun ChevaChipWithIcon(
    label: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    variant: ChevaChipVariant = ChevaChipVariant.Default,
    onClick: (() -> Unit)? = null,
) {
    val (containerColor, contentColor, borderColor) = chipColorsForVariant(variant)

    val chipContent: @Composable () -> Unit = {
        Row(
            modifier = Modifier.padding(
                horizontal = ChevaSpacing.gutterMd,
                vertical = 6.dp,
            ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(16.dp),
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }

    if (onClick != null) {
        Surface(
            onClick = onClick,
            modifier = modifier
                .minimumInteractiveComponentSize()
                .heightIn(min = 32.dp),
            shape = ChevaShapes.Full,
            color = containerColor,
            contentColor = contentColor,
            border = borderColor?.let { BorderStroke(1.dp, it) },
            content = chipContent,
        )
    } else {
        Surface(
            modifier = modifier.heightIn(min = 32.dp),
            shape = ChevaShapes.Full,
            color = containerColor,
            contentColor = contentColor,
            border = borderColor?.let { BorderStroke(1.dp, it) },
            content = chipContent,
        )
    }
}

/**
 * Compact pill-shaped status chip (e.g. "Offline" / "Online").
 */
@Composable
fun ChevaStatusChip(
    label: String,
    modifier: Modifier = Modifier,
    variant: ChevaChipVariant = ChevaChipVariant.Secondary,
) {
    val (containerColor, contentColor, borderColor) = chipColorsForVariant(variant)
    Surface(
        modifier = modifier,
        shape = ChevaShapes.Full,
        color = containerColor,
        contentColor = contentColor,
        border = borderColor?.let { BorderStroke(1.dp, it) },
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(
                horizontal = ChevaSpacing.gutterMd,
                vertical = ChevaSpacing.gutterXs,
            ),
        )
    }
}

@Composable
private fun chipColorsForVariant(variant: ChevaChipVariant): Triple<Color, Color, Color?> {
    val extended = ChevaTheme.colors
    return when (variant) {
        ChevaChipVariant.Default -> Triple(
            MaterialTheme.colorScheme.surfaceContainerLow,
            MaterialTheme.colorScheme.onSurfaceVariant,
            MaterialTheme.colorScheme.outlineVariant,
        )

        ChevaChipVariant.Primary -> Triple(
            MaterialTheme.colorScheme.primaryContainer,
            MaterialTheme.colorScheme.onPrimaryContainer,
            null,
        )

        ChevaChipVariant.Secondary -> Triple(
            MaterialTheme.colorScheme.secondaryContainer,
            MaterialTheme.colorScheme.onSecondaryContainer,
            null,
        )

        ChevaChipVariant.Success -> Triple(
            extended.successContainer,
            extended.onSuccessContainer,
            null,
        )

        ChevaChipVariant.Info -> Triple(
            extended.infoContainer,
            extended.onInfoContainer,
            null,
        )

        ChevaChipVariant.Warning -> Triple(
            extended.warningContainer,
            extended.onWarningContainer,
            null,
        )

        ChevaChipVariant.Error -> Triple(
            MaterialTheme.colorScheme.errorContainer,
            MaterialTheme.colorScheme.onErrorContainer,
            null,
        )
    }
}
