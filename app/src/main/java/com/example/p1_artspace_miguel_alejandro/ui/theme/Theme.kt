package com.example.p1_artspace_miguel_alejandro.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFC9A961),
    onPrimary = Color(0xFF1A1A1D),
    tertiary = Color(0xFFE6D3A3),
    background = Color(0xFF0E0E10),
    onBackground = Color(0xFFF2F2F2),
    surface = Color(0xFF1A1A1D),
    onSurface = Color(0xFFF2F2F2)
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF8A6D2F),
    onPrimary = Color.White,
    tertiary = Color(0xFFC9A961),
    background = Color(0xFFF7F5F0),
    onBackground = Color(0xFF1A1A1D),
    surface = Color.White,
    onSurface = Color(0xFF1A1A1D)
)

@Composable
fun P1_ArtSpace_Miguel_AlejandroTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false, //Se cambio a false porque si no lo ignora (en android 12+)
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}