package com.nova.launcher.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val ObsidianScheme = darkColorScheme(
    primary = Color(0xFF278BFF),
    onPrimary = Color(0xFFFFFFFF),
    secondary = Color(0xFF49E3E8),
    onSecondary = Color(0xFF061116),
    background = Color(0xFF080B10),
    onBackground = Color(0xFFEAF0F7),
    surface = Color(0xFF101722),
    onSurface = Color(0xFFEAF0F7),
    surfaceVariant = Color(0xFF132231),
    onSurfaceVariant = Color(0xFF8995A5),
    outline = Color(0xFF253142)
)

@Composable
fun NovaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ObsidianScheme,
        content = content
    )
}
