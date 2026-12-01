package org.chevalierlab.my.core.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlin.test.Test
import kotlin.test.assertEquals

class DesignSystemTokensTest {

    @Test
    fun brandAndLightColorSchemeMatchDesignSpec() {
        assertEquals(Color(0xFFEF8619), ChevaOrange)
        assertEquals(Color(0xFFFEF9EE), ChevaCream)
        assertEquals(Color(0xFF401A0A), ChevaEspresso)
        assertEquals(Color(0xFFFFFFFF), NeutralWhite)
        assertEquals(Color(0xFF212121), NeutralDark)

        assertEquals(Color(0xFF914D00), MyChevaColorScheme.primary)
        assertEquals(Color(0xFFFFFFFF), MyChevaColorScheme.onPrimary)
        assertEquals(Color(0xFFEF8619), MyChevaColorScheme.primaryContainer)
        assertEquals(Color(0xFF401A0A), MyChevaColorScheme.onPrimaryContainer)
        assertEquals(Color(0xFF83532B), MyChevaColorScheme.secondary)
        assertEquals(Color(0xFFFFE0C7), MyChevaColorScheme.secondaryContainer)
        assertEquals(Color(0xFF006494), MyChevaColorScheme.tertiary)
        assertEquals(Color(0xFFCAE6FF), MyChevaColorScheme.tertiaryContainer)
        assertEquals(Color(0xFFBF0715), MyChevaColorScheme.error)
        assertEquals(Color(0xFFFFDAD6), MyChevaColorScheme.errorContainer)
        assertEquals(Color(0xFF93000B), MyChevaColorScheme.onErrorContainer)
        assertEquals(Color(0xFF212121), MyChevaColorScheme.onSurface)
        assertEquals(Color(0xFFFEF9EE), MyChevaColorScheme.surfaceContainerLow)
        assertEquals(Color(0xFFFFF3E4), MyChevaColorScheme.surfaceContainer)
        assertEquals(Color(0xFFFCEAD6), MyChevaColorScheme.surfaceContainerHigh)
        assertEquals(Color(0xFFF5DEC7), MyChevaColorScheme.surfaceContainerHighest)
        assertEquals(Color(0xFF554335), MyChevaColorScheme.onSurfaceVariant)
        assertEquals(Color(0xFF897363), MyChevaColorScheme.outline)
        assertEquals(Color(0xFFE3CFC0), MyChevaColorScheme.outlineVariant)
        assertEquals(Color(0xFF312822), MyChevaColorScheme.inverseSurface)
        assertEquals(Color(0xFFFEF9EE), MyChevaColorScheme.inverseOnSurface)
        assertEquals(Color(0xFFFFB77E), MyChevaColorScheme.inversePrimary)
        assertEquals(Color(0xFF212121), MyChevaColorScheme.scrim)
    }

    @Test
    fun extendedSemanticColorsMatchDesignSpec() {
        val colors = ChevaExtendedColors()
        assertEquals(Color(0xFF006E2D), colors.success)
        assertEquals(Color(0xFFC5FFC8), colors.successContainer)
        assertEquals(Color(0xFF002109), colors.onSuccessContainer)
        assertEquals(Color(0xFF006398), colors.info)
        assertEquals(Color(0xFFCCE5FF), colors.infoContainer)
        assertEquals(Color(0xFF001D31), colors.onInfoContainer)
        assertEquals(Color(0xFF904D00), colors.warning)
        assertEquals(Color(0xFFFFDCC3), colors.warningContainer)
        assertEquals(Color(0xFF2F1500), colors.onWarningContainer)
        assertEquals(Color(0xFF401A0A), colors.shadow)
    }

    @Test
    fun spacingAndMotionTokensMatchDesignSpec() {
        assertEquals(4.dp, ChevaSpacing.gutterXs)
        assertEquals(8.dp, ChevaSpacing.gutterSm)
        assertEquals(12.dp, ChevaSpacing.gutterMd)
        assertEquals(16.dp, ChevaSpacing.gutterLg)
        assertEquals(24.dp, ChevaSpacing.gutterXl)
        assertEquals(20.dp, ChevaSpacing.pageMargin)
        assertEquals(32.dp, ChevaSpacing.section)
        assertEquals(48.dp, ChevaSpacing.minTouchTarget)

        assertEquals(120, ChevaMotion.StateChangeDurationMs)
        assertEquals(250, ChevaMotion.SurfaceEnterDurationMs)
        assertEquals(180, ChevaMotion.SurfaceExitDurationMs)
    }
}
