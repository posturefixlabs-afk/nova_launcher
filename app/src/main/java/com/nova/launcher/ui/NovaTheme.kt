package com.nova.launcher.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val NovaBackground = Color(0xFF080B10)
val NovaPanel = Color(0xFF101722)
val NovaCyan = Color(0xFF49E3E8)
val NovaBlue = Color(0xFF278BFF)
val NovaText = Color(0xFFEAF0F7)
val NovaMuted = Color(0xFF8995A5)
val NovaBorder = Color(0xFF253142)

@Composable
fun NovaTheme(content: @Composable () -> Unit) {
    val colors = darkColorScheme(
        primary = NovaBlue,
        secondary = NovaCyan,
        background = NovaBackground,
        surface = NovaPanel,
        onSurface = NovaText,
        onBackground = NovaText,
        onSurfaceVariant = NovaMuted,
        outline = NovaBorder
    )

    MaterialTheme(
        colorScheme = colors,
        content = content
    )
}
