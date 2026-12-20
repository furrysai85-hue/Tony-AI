package com.tony.assistant.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val TonyDarkColorScheme = darkColorScheme(
    primary = TonyCyan,
    onPrimary = TonyBlack,
    secondary = TonyElectricBlue,
    onSecondary = TonyTextPrimary,
    background = TonyBlack,
    onBackground = TonyTextPrimary,
    surface = TonySurface,
    onSurface = TonyTextPrimary,
    surfaceVariant = TonySurfaceElevated,
    onSurfaceVariant = TonyTextSecondary,
    outline = TonyBorder
)

@Composable
fun TonyTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = TonyDarkColorScheme,
        typography = TonyTypography,
        content = content
    )
}
