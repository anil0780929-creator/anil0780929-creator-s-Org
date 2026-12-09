package com.clearflow.tankcare.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class ClearFlowExtendedColors(
    val surfaceSoft: Color,
    val surfaceCool: Color,
    val accent: Color,
    val onAccent: Color,
    val borderLine: Color,
    val heroScrim: Color,
    val heroForeground: Color,
    val contactSectionBg: Color,
    val contactSectionFg: Color,
    val contactCardBg: Color,
    val footerBg: Color,
    val footerFg: Color,
    val mutedText: Color,
)

private val LightExtendedColors = ClearFlowExtendedColors(
    surfaceSoft = SoftMintSurface,
    surfaceCool = CoolWaterSurface,
    accent = AmberAccent,
    onAccent = OnAmberAccent,
    borderLine = BorderLineLight,
    heroScrim = HeroScrimLight,
    heroForeground = HeroForeground,
    contactSectionBg = ForestPrimary,
    contactSectionFg = HeroForeground,
    contactCardBg = ContactCardLight,
    footerBg = ForestInk,
    footerFg = CreamBackground,
    mutedText = MutedForest,
)

private val DarkExtendedColors = ClearFlowExtendedColors(
    surfaceSoft = DarkSurfaceSoft,
    surfaceCool = DarkSurfaceCool,
    accent = DarkAccent,
    onAccent = DarkOnAccent,
    borderLine = DarkBorderLine,
    heroScrim = DarkHeroScrim,
    heroForeground = HeroForeground,
    contactSectionBg = ForestPrimary,
    contactSectionFg = HeroForeground,
    contactCardBg = DarkContactCard,
    footerBg = Color(0xFF081410),
    footerFg = DarkForeground,
    mutedText = DarkMutedForeground,
)

private val LocalClearFlowColors = staticCompositionLocalOf { LightExtendedColors }

private val LightColorScheme = lightColorScheme(
    primary = ForestPrimary,
    onPrimary = OnForestPrimary,
    primaryContainer = AquaSecondary,
    onPrimaryContainer = OnAquaSecondary,
    secondary = AquaSecondary,
    onSecondary = OnAquaSecondary,
    secondaryContainer = SoftMintSurface,
    onSecondaryContainer = ForestInk,
    tertiary = AmberAccent,
    onTertiary = OnAmberAccent,
    background = CreamBackground,
    onBackground = ForestInk,
    surface = CardCream,
    onSurface = ForestInk,
    surfaceVariant = SoftMintSurface,
    onSurfaceVariant = MutedForest,
    outline = BorderLineLight,
    outlineVariant = BorderLineLight,
    error = DestructiveRed,
    onError = OnDestructiveRed
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkPrimary,
    onPrimary = DarkOnPrimary,
    primaryContainer = DarkSecondary,
    onPrimaryContainer = DarkOnSecondary,
    secondary = DarkSecondary,
    onSecondary = DarkOnSecondary,
    secondaryContainer = DarkSurfaceSoft,
    onSecondaryContainer = DarkForeground,
    tertiary = DarkAccent,
    onTertiary = DarkOnAccent,
    background = DarkBackground,
    onBackground = DarkForeground,
    surface = DarkCard,
    onSurface = DarkForeground,
    surfaceVariant = DarkSurfaceSoft,
    onSurfaceVariant = DarkMutedForeground,
    outline = DarkBorderLine,
    outlineVariant = DarkBorderLine,
    error = DarkDestructive,
    onError = DarkOnPrimary
)

object ClearFlowTheme {
    val colors: ClearFlowExtendedColors
        @Composable
        @ReadOnlyComposable
        get() = LocalClearFlowColors.current
}

@Composable
fun ClearFlowTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val extendedColors = if (darkTheme) DarkExtendedColors else LightExtendedColors

    CompositionLocalProvider(LocalClearFlowColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = ClearFlowTypography,
            shapes = ClearFlowShapes,
            content = content
        )
    }
}
