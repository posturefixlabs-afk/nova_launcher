package com.nova.launcher.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.Flag
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AcademyScreen(onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(22.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(Icons.Outlined.ArrowBack, contentDescription = "Back")
            }
            Column {
                Text("NOVA / ACADEMY", color = Color(0xFF49E3E8), fontSize = 10.sp, letterSpacing = 2.sp)
                Text("Knowledge Core", fontSize = 22.sp, fontWeight = FontWeight.Medium)
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
            Text("YOUR NEXT FRONTIER", color = Color(0xFF8995A5), fontSize = 10.sp, letterSpacing = 1.5.sp)
            Text("Build deeper understanding.", fontSize = 27.sp, lineHeight = 33.sp)
            Text("A place to think, solve, recall and master.", color = Color(0xFF8995A5), fontSize = 13.sp)
        }

        AcademyPanel(
            icon = { Icon(Icons.Outlined.Lightbulb, contentDescription = null, tint = Color(0xFF49E3E8)) },
            title = "KNOWLEDGE ARCHITECTURE",
            description = "Your subjects, topics and connected concepts."
        )
        AcademyPanel(
            icon = { Icon(Icons.Outlined.Flag, contentDescription = null, tint = Color(0xFF49E3E8)) },
            title = "MASTERY ENGINE",
            description = "Build understanding through retrieval and problem solving."
        )

        Text(
            "FOUNDATION BUILD  ·  LEARNING DATA LAYER IN DEVELOPMENT",
            color = Color(0xFF526171),
            fontSize = 9.sp,
            letterSpacing = 1.sp
        )
    }
}

@Composable
private fun AcademyPanel(
    icon: @Composable () -> Unit,
    title: String,
    description: String
) {
    Surface(
        color = Color(0xFF101B27),
        shape = RoundedCornerShape(20.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF253142)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(17.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(42.dp),
                contentAlignment = Alignment.Center
            ) { icon() }
            Spacer(Modifier.width(13.dp))
            Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Text(title, color = Color(0xFF49E3E8), fontSize = 10.sp, letterSpacing = 1.sp)
                Text(description, color = Color(0xFFEAF0F7), fontSize = 13.sp)
            }
        }
    }
}
