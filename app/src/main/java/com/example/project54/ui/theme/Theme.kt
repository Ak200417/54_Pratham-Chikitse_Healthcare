package com.example.project54.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryDark,
    primaryContainer = PrimaryContainerDark,
    secondary = SecondaryDark,
    secondaryContainer = SecondaryContainerDark,
    error = EmergencyRed,
    errorContainer = Color(0xFF5F141A),
    background = BackgroundDark,
    surface = SurfaceDark,
    onPrimary = BackgroundDark,
    onPrimaryContainer = SurfaceColor,
    onSecondary = BackgroundDark,
    onSecondaryContainer = SurfaceColor,
    onError = SurfaceColor,
    onErrorContainer = Color(0xFFFFDAD6),
    onBackground = SurfaceColor,
    onSurface = SurfaceColor,
    onSurfaceVariant = Color(0xFFC3CCC7),
    outlineVariant = Color(0xFF46534C)
)

private val LightColorScheme = lightColorScheme(
    primary = PrimaryMedical,
    primaryContainer = PrimaryContainer,
    secondary = SecondaryMedical,
    secondaryContainer = SecondaryContainer,
    error = EmergencyRed,
    errorContainer = EmergencyContainer,
    background = BackgroundWhite,
    surface = SurfaceColor,
    onPrimary = SurfaceColor,
    onPrimaryContainer = Color(0xFF002019),
    onSecondary = SurfaceColor,
    onSecondaryContainer = Color(0xFF241A00),
    onError = SurfaceColor,
    onErrorContainer = Color(0xFF410002),
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    onSurfaceVariant = Color(0xFF53605A),
    outlineVariant = OutlineSoft
)

@Composable
fun Project54Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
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
    
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            @Suppress("DEPRECATION")
            window.statusBarColor = Color.Transparent.toArgb()
            @Suppress("DEPRECATION")
            window.navigationBarColor = colorScheme.surface.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
            WindowCompat.getInsetsController(window, view).isAppearanceLightNavigationBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
