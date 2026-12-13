package com.example.studenthub.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Color(0xFF285EA8), onPrimary = Color.White,
    primaryContainer = Color(0xFFD6E3FF), onPrimaryContainer = Color(0xFF001B3E),
    background = Color(0xFFF2F5FA), onBackground = Color(0xFF1A1C1E),
    surface = Color(0xFFFFFFFF), onSurface = Color(0xFF1A1C1E),
    surfaceVariant = Color(0xFFE0E2EC), onSurfaceVariant = Color(0xFF44474F)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFA9C7FF), onPrimary = Color(0xFF003062),
    primaryContainer = Color(0xFF0B4888), onPrimaryContainer = Color(0xFFD6E3FF),
    background = Color(0xFF111418), onBackground = Color(0xFFE2E2E6),
    surface = Color(0xFF1B1F24), onSurface = Color(0xFFE2E2E6),
    surfaceVariant = Color(0xFF44474F), onSurfaceVariant = Color(0xFFC4C6D0)
)

@Composable
fun StudentHubTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = if (darkTheme) DarkColors else LightColors, content = content)
}
