package com.example.kalavidarabalagaapplication.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = SaffronPrimary,
    onPrimary = OnPrimaryLight,
    primaryContainer = SaffronLight,
    onPrimaryContainer = SaffronDark,
    secondary = MaroonSecondary,
    onSecondary = OnSecondaryLight,
    secondaryContainer = MaroonLight,
    onSecondaryContainer = MaroonDark,
    tertiary = GoldTertiary,
    onTertiary = OnPrimaryLight,
    tertiaryContainer = GoldLight,
    onTertiaryContainer = GoldDark,
    background = CreamBackground,
    onBackground = OnBackgroundLight,
    surface = WarmWhite,
    onSurface = OnSurfaceLight,
    surfaceVariant = SurfaceLight,
    onSurfaceVariant = EarthBrown
)

private val DarkColorScheme = darkColorScheme(
    primary = SaffronLight,
    onPrimary = SaffronDark,
    primaryContainer = SaffronPrimary,
    onPrimaryContainer = OnPrimaryLight,
    secondary = MaroonLight,
    onSecondary = MaroonDark,
    secondaryContainer = MaroonSecondary,
    onSecondaryContainer = OnSecondaryLight,
    tertiary = GoldLight,
    onTertiary = GoldDark,
    tertiaryContainer = GoldTertiary,
    onTertiaryContainer = OnPrimaryLight,
    background = BackgroundDark,
    onBackground = OnBackgroundDark,
    surface = SurfaceDark,
    onSurface = OnSurfaceDark,
    surfaceVariant = CardDarkGradientStart,
    onSurfaceVariant = OnSurfaceDark
)

@Composable
fun KalavidaraBalagaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        content = content
    )
}
