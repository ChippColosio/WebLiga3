package com.example.webliga.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = WebligaGreen,
    onPrimary = White,
    secondary = WebligaBlue,
    onSecondary = White,
    background = White,
    onBackground = NavyGray,
    surface = White,
    onSurface = NavyGray,
)

private val DarkColors = darkColorScheme(
    primary = WebligaGreen,
    onPrimary = White,
    secondary = WebligaBlue,
    onSecondary = White,
    background = NavyGray,
    onBackground = White,
    surface = DarkSurface,
    onSurface = White,
)

@Composable
fun WebLigaTheme(
    useDarkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (useDarkTheme) DarkColors else LightColors
    MaterialTheme(
        colorScheme = colors,
        typography = Typography,
        content = content
    )
}
