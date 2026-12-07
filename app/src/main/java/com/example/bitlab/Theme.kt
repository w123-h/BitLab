package com.example.bitlab

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/** Палитра «тёмной лаборатории» — не стандартная Material-розовая. */
object LabColors {
    val Ink = Color(0xFF070B16)
    val Surface = Color(0xFF111A2E)
    val Surface2 = Color(0xFF18233B)
    val Neon = Color(0xFF43E8C8)
    val Violet = Color(0xFF9B7BFF)
    val Amber = Color(0xFFFFB454)
    val Rose = Color(0xFFFF6B8A)
    val Text = Color(0xFFE8F0FF)
    val Muted = Color(0xFF8291B5)
    val Line = Color(0xFF2A3757)
}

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
    MaterialTheme(colorScheme = scheme, content = content)
}
