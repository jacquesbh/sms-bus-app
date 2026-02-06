package com.smsbusapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = SoftInk,
    onPrimary = Color.White,
    secondary = MorningSky,
    onSecondary = NightInk,
    tertiary = SunGold,
    onTertiary = NightInk,
    background = Mist,
    onBackground = NightInk,
    surface = Chalk,
    onSurface = NightInk,
    surfaceVariant = Fog,
    onSurfaceVariant = SoftInk
)

@Composable
fun SmsBusTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = SmsBusTypography,
        content = content
    )
}
