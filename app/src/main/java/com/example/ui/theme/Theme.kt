package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme =
  darkColorScheme(
      primary = Indigo200, 
      secondary = Teal50, 
      tertiary = Rose50,
      background = BackgroundDark,
      surface = CardDark,
      onPrimary = Indigo900,
      onBackground = Slate50,
      onSurface = Slate50,
      surfaceVariant = Slate800,
      onSurfaceVariant = Slate400
  )

private val LightColorScheme =
  lightColorScheme(
    primary = Indigo600,
    secondary = Teal600,
    tertiary = Rose600,
    background = BackgroundLight,
    surface = CardLight,
    onPrimary = Color.White,
    onBackground = Slate900,
    onSurface = Slate800,
    surfaceVariant = Slate100,
    onSurfaceVariant = Slate500
  )

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  // Force false for dynamic color to maintain the green education theme
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme =
    when {
      dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
        val context = LocalContext.current
        if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
      }

      darkTheme -> DarkColorScheme
      else -> LightColorScheme
    }

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
