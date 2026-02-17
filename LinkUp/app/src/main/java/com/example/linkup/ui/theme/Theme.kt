package com.example.linkup.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = LinkUpTeal,
    background = LinkUpDarkBlue,
    surface = LinkUpCardBlue,
    onBackground = LinkUpWhite,
    onSurface = LinkUpWhite
)

@Composable
fun LinkUpTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = DarkColorScheme, content = content)
}