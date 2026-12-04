package com.arabiyah.app.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val LightColorScheme = lightColorScheme(
    primary = EmeraldPrimary,
    onPrimary = OnEmeraldPrimary,
    primaryContainer = EmeraldMint,
    onPrimaryContainer = OnEmeraldMint,
    secondary = ArabiyahAccent,
    onSecondary = OnArabiyahAccent,
    secondaryContainer = ArabiyahAccentContainer,
    onSecondaryContainer = OnArabiyahAccent,
    background = ArabiyahBackground,
    onBackground = ArabiyahText,
    surface = ArabiyahSurface,
    onSurface = ArabiyahText,
    surfaceVariant = ArabiyahSurface,
    onSurfaceVariant = ArabiyahTextSecondary,
    outline = ArabiyahOutline,
    error = ArabiyahError,
    onError = OnArabiyahError,
    errorContainer = ArabiyahErrorContainer,
    onErrorContainer = OnArabiyahErrorContainer
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkEmeraldPrimary,
    onPrimary = OnDarkEmeraldPrimary,
    primaryContainer = DarkEmeraldMint,
    onPrimaryContainer = OnDarkEmeraldMint,
    secondary = ArabiyahAccent,
    onSecondary = OnArabiyahAccent,
    background = DarkBackground,
    onBackground = DarkText,
    surface = DarkSurface,
    onSurface = DarkText,
    surfaceVariant = DarkSurface,
    onSurfaceVariant = DarkTextSecondary,
    outline = DarkOutline,
    error = DarkError,
    onError = OnDarkError
)

@Composable
fun ArabiyahTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dinonaktifkan secara default agar tema Emerald Green konsisten di semua perangkat
    dynamicColor: Boolean = false,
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
        typography = ArabiyahTypography,
        content = content
    )
}
