package com.basketke.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val GreenPrimary = Color(0xFF00A86B)
val GreenDark = Color(0xFF007A4D)
val GreenLight = Color(0xFFE8F8F2)
val OrangeAccent = Color(0xFFFF6B35)
val RedAlert = Color(0xFFE63946)
val BackgroundGray = Color(0xFFF5F7FA)
val TextDark = Color(0xFF1A1A2E)
val TextMuted = Color(0xFF6B7280)
val CardWhite = Color(0xFFFFFFFF)
val BorderGray = Color(0xFFE5E7EB)

private val LightColorScheme = lightColorScheme(
    primary = GreenPrimary,
    onPrimary = Color.White,
    primaryContainer = GreenLight,
    onPrimaryContainer = GreenDark,
    secondary = OrangeAccent,
    onSecondary = Color.White,
    error = RedAlert,
    background = BackgroundGray,
    onBackground = TextDark,
    surface = CardWhite,
    onSurface = TextDark,
    outline = BorderGray
)

@Composable
fun BasketKETheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    // For this app, we'll stick to a consistent light-ish theme as per the brand colors
    val colorScheme = LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}