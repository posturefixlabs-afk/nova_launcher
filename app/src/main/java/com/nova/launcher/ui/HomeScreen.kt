package com.nova.launcher.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Apps
import androidx.compose.material.icons.outlined.ArrowForward
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.drawable.toBitmap
import com.nova.launcher.data.LaunchableApp
import kotlinx.coroutines.delay
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Locale

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomeScreen(
    apps: List<LaunchableApp>,
    onOpenApps: () -> Unit,
    onOpenAcademy: () -> Unit,
    onOpenSettings: () -> Unit,
    onLaunch: (String) -> Unit
) {
    var now by remember { mutableStateOf(LocalTime.now()) }
    var favourites by remember { mutableStateOf(emptySet<String>()) }
    var columns by remember { mutableIntStateOf(4) }
    val context = androidx.compose.ui.platform.LocalContext.current
    val preferences = remember { context.getSharedPreferences("nova_home", android.content.Context.MODE_PRIVATE) }

    LaunchedEffect(Unit) {
        favourites = preferences.getStringSet("favourites", emptySet())?.toSet() ?: emptySet()
        columns = preferences.getInt("home_columns", 4).coerceIn(3, 6)
        while (true) {
            now = LocalTime.now()
            delay(15_000)
        }
    }
    val pinned = remember(apps, favourites) {
        val selected = apps.filter { it.packageName in favourites }
        (selected + apps.filterNot { it.packageName in favourites }).take(8)
    }
    val today = LocalDate.now().format(
        DateTimeFormatter.ofPattern("EEEE  ·  dd MMMM", Locale.getDefault())
    )

    Scaffold(containerColor = NovaBackground) { padding ->
        Column(
            modifier = Modifier.fillMaxSize()
                .pointerInput(onOpenApps, onOpenAcademy, onOpenSettings) {
                    var distance = 0f
                    detectVerticalDragGestures(
                        onDragEnd = { if (distance < -90f) onOpenApps(); distance = 0f },
                        onDragCancel = { distance = 0f },
                        onVerticalDrag = { _, amount -> distance += amount }
                    )
                }
                .pointerInput(onOpenApps, onOpenAcademy) {
                    var distance = 0f
                    detectHorizontalDragGestures(
                        onDragEnd = {
                            if (distance < -90f) onOpenApps()
                            if (distance > 90f) onOpenAcademy()
                            distance = 0f
                        },
                        onDragCancel = { distance = 0f },
                        onHorizontalDrag = { _, amount -> distance += amount }
                    )
                }
                .background(Brush.verticalGradient(listOf(NovaBackground, androidx.compose.ui.graphics.Color(0xFF0A1420), NovaBackground)))
                .padding(padding)
                .padding(horizontal = 20.dp, vertical = 22.dp),
            verticalArrangement = Arrangement.spacedBy(17.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("N O V A", color = NovaCyan, fontSize = 13.sp, fontWeight = FontWeight.Bold, letterSpacing = 3.sp)
                    Text("OBSIDIAN UNIVERSE  /  HOME", color = NovaMuted, fontSize = 9.sp, letterSpacing = 1.5.sp)
                }
                IconButton(onClick = onOpenSettings) {
                    Icon(Icons.Outlined.Settings, contentDescription = "Launcher settings", tint = NovaMuted)
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(today.uppercase(), color = NovaMuted, fontSize = 10.sp, letterSpacing = 1.4.sp)
                Text(now.format(DateTimeFormatter.ofPattern("HH:mm")), color = NovaText, fontSize = 66.sp, fontWeight = FontWeight.ExtraLight, letterSpacing = (-3).sp)
                Text("YOUR WORLD. YOUR CONTROL.", color = NovaCyan, fontSize = 9.sp, letterSpacing = 2.sp)
                Text("SWIPE UP: APPS   ·   SWIPE RIGHT: ACADEMY", color = NovaMuted, fontSize = 8.sp, letterSpacing = 0.7.sp)
            }

            AcademyEntryCard(onClick = onOpenAcademy)

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("QUICK ACCESS", color = NovaMuted, fontSize = 10.sp, letterSpacing = 1.8.sp, modifier = Modifier.weight(1f))
                Text("HOLD AN APP TO PIN / UNPIN", color = NovaMuted, fontSize = 8.sp)
            }
            LazyVerticalGrid(
                columns = GridCells.Fixed(columns),
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(pinned, key = { it.packageName }) { app ->
                    val isPinned = app.packageName in favourites
                    Column(
                        modifier = Modifier.fillMaxWidth()
                            .combinedClickable(
                                onClick = { onLaunch(app.packageName) },
                                onLongClick = {
                                    favourites = if (isPinned) favourites - app.packageName else favourites + app.packageName
                                    preferences.edit().putStringSet("favourites", favourites).apply()
                                }
                            ),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Image(app.icon.toBitmap(128, 128).asImageBitmap(), app.label, Modifier.size(43.dp))
                        Text(app.label, color = NovaText, fontSize = 9.sp, maxLines = 1)
                        if (isPinned) Text("PINNED", color = NovaCyan, fontSize = 7.sp, letterSpacing = 1.sp)
                    }
                }
            }

            Surface(onClick = onOpenApps, color = NovaPanel, shape = RoundedCornerShape(16.dp), border = androidx.compose.foundation.BorderStroke(1.dp, NovaBorder), modifier = Modifier.fillMaxWidth()) {
                Row(Modifier.padding(horizontal = 16.dp, vertical = 13.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.Apps, null, tint = NovaCyan)
                    Spacer(Modifier.width(10.dp))
                    Text("ALL APPLICATIONS", color = NovaText, fontSize = 11.sp, letterSpacing = 1.2.sp, modifier = Modifier.weight(1f))
                    Icon(Icons.Outlined.ArrowForward, null, tint = NovaCyan)
                }
            }
            Text("NOVA  /  SYSTEM 01", modifier = Modifier.align(Alignment.CenterHorizontally), color = NovaMuted, fontSize = 8.sp, letterSpacing = 2.sp)
        }
    }
}

@Composable
private fun AcademyEntryCard(onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(22.dp),
        color = NovaPanel,
        border = androidx.compose.foundation.BorderStroke(1.dp, ColorBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Outlined.School, null, tint = NovaCyan)
                Spacer(Modifier.width(9.dp))
                Text("NOVA ACADEMY", color = NovaCyan, fontSize = 10.sp, letterSpacing = 1.8.sp)
                Spacer(Modifier.weight(1f))
                Icon(Icons.Outlined.Bolt, "Academy", tint = NovaMuted)
            }
            Text("Build deeper understanding.", color = NovaText, fontSize = 20.sp, fontWeight = FontWeight.Medium)
            Text("THINK  /  SOLVE  /  RECALL  /  MASTER", color = NovaMuted, fontSize = 8.sp, letterSpacing = 1.1.sp)
        }
    }
}

private val ColorBorder = androidx.compose.ui.graphics.Color(0xFF254052)
