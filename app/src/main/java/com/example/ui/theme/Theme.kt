package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val DarkColorScheme = darkColorScheme(
    primary = CreatorRed,
    onPrimary = StudioWhite,
    primaryContainer = CreatorRedMuted,
    onPrimaryContainer = CreatorRedSoft,
    secondary = AmberHighlight,
    onSecondary = StudioBlack,
    secondaryContainer = StudioSlate,
    onSecondaryContainer = InkLight,
    tertiary = SuccessEmerald,
    onTertiary = StudioBlack,
    background = StudioBlack,
    onBackground = InkLight,
    surface = StudioCharcoal,
    onSurface = InkLight,
    surfaceVariant = StudioSlate,
    onSurfaceVariant = InkLightMuted,
    outline = StudioBorderDark,
    outlineVariant = StudioSlate,
)

private val LightColorScheme = lightColorScheme(
    primary = CreatorRed,
    onPrimary = StudioWhite,
    primaryContainer = CreatorRedSoft,
    onPrimaryContainer = CreatorRedDeep,
    secondary = StudioBlack,
    onSecondary = StudioWhite,
    secondaryContainer = StudioSurfaceVariantLight,
    onSecondaryContainer = InkDark,
    tertiary = SuccessEmerald,
    onTertiary = StudioWhite,
    background = StudioSurfaceLight,
    onBackground = InkDark,
    surface = StudioCardLight,
    onSurface = InkDark,
    surfaceVariant = StudioSurfaceVariantLight,
    onSurfaceVariant = InkMuted,
    outline = StudioBorderLight,
    outlineVariant = StudioSurfaceVariantLight,
)

val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

@Composable
fun GMCourseTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content,
    )
}
