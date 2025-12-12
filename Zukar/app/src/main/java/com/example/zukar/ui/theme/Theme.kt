package com.example.zukar.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = ZukarPrimary,
    secondary = ZukarSecondary,
    tertiary = ZukarTertiary,
    background = Color(0xFF1A1A2E),
    surface = Color(0xFF16213E),
    surfaceVariant = Color(0xFF0F3460),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFFE8E8E8),
    onSurface = Color(0xFFE8E8E8),
    primaryContainer = ZukarPeachDark,
    secondaryContainer = ZukarLavenderDark,
    tertiaryContainer = ZukarMintDark
)

private val LightColorScheme = lightColorScheme(
    primary = ZukarPrimary,
    secondary = ZukarSecondary,
    tertiary = ZukarTertiary,
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    surfaceVariant = ZukarCream,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = ZukarTextPrimary,
    onSurface = ZukarTextPrimary,
    primaryContainer = ZukarPeach,
    secondaryContainer = ZukarLavender,
    tertiaryContainer = ZukarMint,
    onPrimaryContainer = ZukarTextPrimary,
    onSecondaryContainer = ZukarTextPrimary,
    onTertiaryContainer = ZukarTextPrimary
)

@Composable
fun ZukarTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color deshabilitado para usar nuestra paleta personalizada
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}