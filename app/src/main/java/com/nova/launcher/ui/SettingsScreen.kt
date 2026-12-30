package com.nova.launcher.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Apps
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SettingsScreen(onBack: () -> Unit, onOpenApps: () -> Unit) {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("nova_home", android.content.Context.MODE_PRIVATE) }
    var density by remember { mutableStateOf(prefs.getInt("home_columns", 4)) }

    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(18.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) { Icon(Icons.Outlined.ArrowBack, "Back") }
            Text("NOVA CONFIGURATION", color = NovaCyan, fontSize = 12.sp, letterSpacing = 1.8.sp)
        }
        Text("Personalise your space.", color = NovaText, fontSize = 26.sp)
        Surface(color = NovaPanel, shape = RoundedCornerShape(16.dp)) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.Apps, null, tint = NovaCyan)
                    Spacer(Modifier.width(10.dp))
                    Column(Modifier.weight(1f)) {
                        Text("Application library", color = NovaText)
                        Text("Inspect all launchable apps", color = NovaMuted, fontSize = 11.sp)
                    }
                    TextButton(onClick = onOpenApps) { Text("OPEN") }
                }
                HorizontalDivider(color = NovaBorder)
                Text("HOME GRID", color = NovaCyan, fontSize = 10.sp, letterSpacing = 1.5.sp)
                Text("Quick access grid density: $density columns", color = NovaText, fontSize = 13.sp)
                Slider(value = density.toFloat(), onValueChange = { density = it.toInt().coerceIn(3, 6) }, valueRange = 3f..6f, steps = 2)
                Button(onClick = { prefs.edit().putInt("home_columns", density).apply() }) { Text("SAVE PREFERENCES") }
            }
        }
        Surface(color = NovaPanel, shape = RoundedCornerShape(16.dp)) {
            Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Outlined.Info, null, tint = NovaCyan)
                Spacer(Modifier.width(12.dp))
                Column {
                    Text("NOVA / OBSIDIAN", color = NovaText)
                    Text("Version 0.1 · Local-first launcher foundation", color = NovaMuted, fontSize = 11.sp)
                }
            }
        }
    }
}
