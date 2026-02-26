package com.example.findtimekmp.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

data class ExtendedColors(
    val startGradient: Color,
    val endGradient: Color
)

val LightExtendedColors = ExtendedColors(
    startGradient = Color(0xFF1e88e5),
    endGradient = Color(0xFF005cb2)
)

val DarkExtendedColors = ExtendedColors(
    startGradient = Color(0xFF90caf9),
    endGradient = Color(0xFF42a5f5)
)

val LocalExtendedColors = staticCompositionLocalOf { LightExtendedColors }

val MaterialTheme.extendedColors @Composable @ReadOnlyComposable get() = LocalExtendedColors.current