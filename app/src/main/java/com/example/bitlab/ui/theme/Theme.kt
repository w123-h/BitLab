package com.example.bitlab.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

/** Единая тёмная тема — без переключения на светлую. */
@Composable
fun BitLabTheme(content: @Composable () -> Unit) {
    val scheme = darkColorScheme(
        primary = LabColors.Neon,
        onPrimary = LabColors.Ink,
        secondary = LabColors.Violet,
        onSecondary = LabColors.Ink,
        tertiary = LabColors.Amber,
        onTertiary = LabColors.Ink,
        background = LabColors.Ink,
        onBackground = LabColors.Text,
        surface = LabColors.Surface,
        onSurface = LabColors.Text,
        surfaceVariant = LabColors.Surface2,
        onSurfaceVariant = LabColors.Muted,
        outline = LabColors.Line,
        error = LabColors.Rose
    )

    MaterialTheme(
        colorScheme = scheme,
        typography = Typography,
        content = content
    )
}
