package com.mezeatolyesi.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val MezeColorScheme = lightColorScheme(
    primary = OliveInk,
    onPrimary = Color.White,
    primaryContainer = WarmStone,
    onPrimaryContainer = OliveInk,
    secondary = Terracotta,
    onSecondary = Color.White,
    secondaryContainer = TerracottaSoft,
    onSecondaryContainer = Terracotta,
    tertiary = OliveOilGold,
    background = LinenBackground,
    onBackground = OliveInk,
    surface = CardSurface,
    onSurface = OliveInk,
    surfaceVariant = WarmStone,
    onSurfaceVariant = MutedOlive,
    outline = SoftBorder
)

@Composable
fun MezeAtolyesiTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = MezeColorScheme,
        typography = MezeTypography,
        content = content
    )
}
