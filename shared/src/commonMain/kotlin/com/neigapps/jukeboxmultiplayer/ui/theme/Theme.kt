package com.neigapps.jukeboxmultiplayer.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color


private val Accent = Color(0xFF7C5CFF)
private val AccentDark = Color(0xFFB9A8FF)

private val LightColors = lightColorScheme(
    primary = Accent,
    secondary = Accent
)

private val DarkColors = darkColorScheme(
    primary = AccentDark,
    secondary = AccentDark,
    background = Color(0xFF121212),
    surface = Color(0xFF121212),
)

@Composable
fun MusicPlayerTheme(content: @Composable () -> Unit) {
    val colors =
        if (isSystemInDarkTheme())
            DarkColors
        else
            LightColors
    MaterialTheme(colorScheme = colors, content = content)
}