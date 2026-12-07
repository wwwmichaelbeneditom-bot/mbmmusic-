package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val MbmDarkColorScheme =
  darkColorScheme(
    primary = MbmGold,
    onPrimary = MbmBackground,
    secondary = MbmPurple,
    onSecondary = Color.White,
    tertiary = MbmLightPurple,
    background = MbmBackground,
    onBackground = MbmText,
    surface = MbmSurface,
    onSurface = MbmText,
  )

@Composable
fun MyApplicationTheme(content: @Composable () -> Unit) {
  MaterialTheme(
    colorScheme = MbmDarkColorScheme,
    typography = Typography,
    content = content
  )
}
