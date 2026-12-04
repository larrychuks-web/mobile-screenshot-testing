package com.newsvisuallab.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Ink = Color(0xFF172127)
private val Paper = Color(0xFFF5F4F0)
private val Accent = Color(0xFFDA342C)

private val LightColors = lightColorScheme(
    primary = Accent,
    onPrimary = Color.White,
    secondary = Color(0xFF3B6763),
    onSecondary = Color.White,
    background = Paper,
    onBackground = Ink,
    surface = Color.White,
    onSurface = Ink,
    surfaceVariant = Color(0xFFE9E7E1),
    onSurfaceVariant = Color(0xFF586168),
    error = Color(0xFFB3261E),
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFFF766D),
    onPrimary = Color(0xFF3A0806),
    secondary = Color(0xFF9ECAC3),
    onSecondary = Color(0xFF06201D),
    background = Color(0xFF111719),
    onBackground = Color(0xFFE8ECEA),
    surface = Color(0xFF1B2224),
    onSurface = Color(0xFFE8ECEA),
    surfaceVariant = Color(0xFF30393B),
    onSurfaceVariant = Color(0xFFB7C0C0),
    error = Color(0xFFFFB4AB),
)

@Composable
fun NewsVisualLabTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = MaterialTheme.typography,
        content = content,
    )
}
