package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val ProDarkColorScheme = darkColorScheme(
    primary = ProCyanPrimary,
    onPrimary = ProDarkBackground,
    secondary = ProGoldSecondary,
    onSecondary = ProDarkBackground,
    background = ProDarkBackground,
    onBackground = ProTextWhite,
    surface = ProDarkSurface,
    onSurface = ProTextWhite,
    surfaceVariant = ProDarkSurfaceVariant,
    onSurfaceVariant = ProTextGray,
    error = ProErrorRed,
    onError = ProTextWhite
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = true,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ProDarkColorScheme,
        typography = Typography,
        content = content
    )
}
