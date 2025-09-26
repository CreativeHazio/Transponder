package com.upwork.transponder.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = PrimaryBlue,          // Primary Blue
    onPrimary = Color.White,
    secondary = SkyBlue,        // Sky Blue Accent
    onSecondary = Color.Black,
    primaryContainer = PrimaryContainer, // Very light blue
    background = Color.White,
    surface = Color.White,
    surfaceVariant = SurfaceVariant,
    onSurface = Color.Black,
    error = Error,
    onError = Color.White
)

@Composable
fun TransponderTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = AppTypography,
        content = content
    )
}