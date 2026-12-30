package com.nova.launcher.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Apps
import androidx.compose.material.icons.outlined.ArrowForward
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.School
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun HomeScreen(
    onOpenApps: () -> Unit,
    onOpenAcademy: () -> Unit
) {
    val today = LocalDate.now().format(
        DateTimeFormatter.ofPattern("EEEE  ·  dd MMMM", Locale.getDefault())
    )

    Scaffold(containerColor = Color(0xFF080B10)) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFF080B10), Color(0xFF0A1420), Color(0xFF080B10))
                    )
                )
                .padding(padding)
                .padding(horizontal = 22.dp, vertical = 28.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("N O V A", color = Color(0xFF49E3E8), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Text("OBSIDIAN UNIVERSE", color = Color(0xFF8995A5), fontSize = 9.sp, letterSpacing = 2.sp)
                    }
                    Icon(Icons.Outlined.Bolt, contentDescription = "NOVA", tint = Color(0xFF49E3E8))
                }

                Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    Text(today.uppercase(), color = Color(0xFF8995A5), fontSize = 11.sp, letterSpacing = 1.5.sp)
                    Text(
                        java.time.LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm")),
                        color = Color(0xFFEAF0F7),
                        fontSize = 64.sp,
                        fontWeight = FontWeight.ExtraLight,
                        letterSpacing = (-3).sp
                    )
                    Text("YOUR WORLD. YOUR CONTROL.", color = Color(0xFF49E3E8), fontSize = 10.sp, letterSpacing = 2.sp)
                }

                AcademyEntryCard(onClick = onOpenAcademy)

                OutlinedButton(
                    onClick = onOpenApps,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFEAF0F7))
                ) {
                    Icon(Icons.Outlined.Apps, contentDescription = null)
                    Spacer(Modifier.width(10.dp))
                    Text("APPLICATIONS")
                    Spacer(Modifier.weight(1f))
                    Icon(Icons.Outlined.ArrowForward, contentDescription = null, tint = Color(0xFF49E3E8))
                }
            }

            Text(
                "NOVA  /  SYSTEM 01",
                modifier = Modifier.align(Alignment.CenterHorizontally),
                color = Color(0xFF526171),
                fontSize = 9.sp,
                letterSpacing = 2.sp
            )
        }
    }
}

@Composable
private fun AcademyEntryCard(onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(24.dp),
        color = Color(0xFF101B27),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF254052)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(15.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Outlined.School, contentDescription = null, tint = Color(0xFF49E3E8))
                Spacer(Modifier.width(9.dp))
                Text("NOVA ACADEMY", color = Color(0xFF49E3E8), fontSize = 11.sp, letterSpacing = 1.8.sp)
                Spacer(Modifier.weight(1f))
                Icon(Icons.Outlined.ArrowForward, contentDescription = "Open Academy", tint = Color(0xFF8995A5))
            }
            Text("Build deeper understanding.", color = Color(0xFFEAF0F7), fontSize = 21.sp, fontWeight = FontWeight.Medium)
            Text(
                "THINK  /  SOLVE  /  RECALL  /  MASTER",
                color = Color(0xFF8995A5),
                fontSize = 9.sp,
                letterSpacing = 1.1.sp
            )
        }
    }
}
