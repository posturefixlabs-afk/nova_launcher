package com.nova.launcher.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.drawable.toBitmap
import com.nova.launcher.data.LaunchableApp

@Composable
fun AppDrawerScreen(
    apps: List<LaunchableApp>,
    onBack: () -> Unit,
    onLaunch: (String) -> Unit
) {
    var query by remember { mutableStateOf("") }
    val filtered = remember(apps, query) {
        apps.filter { it.label.contains(query.trim(), ignoreCase = true) }
    }

    Scaffold(
        containerColor = NovaBackground,
        contentWindowInsets = WindowInsets.safeDrawing
    ) { insets ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(NovaBackground)
                .padding(insets)
                .padding(start = 20.dp, end = 20.dp, top = 12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(
                        Icons.Outlined.ArrowBack,
                        contentDescription = "Back to home",
                        tint = NovaCyan
                    )
                }
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Text(
                        "APPLICATION MATRIX",
                        color = NovaCyan,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        letterSpacing = 2.sp
                    )
                    Text(
                        "${apps.size} INSTALLED APPLICATIONS",
                        color = NovaMuted,
                        fontSize = 9.sp,
                        letterSpacing = 1.2.sp
                    )
                }
                Text(
                    "NOVA",
                    color = NovaMuted,
                    fontSize = 9.sp,
                    letterSpacing = 2.sp
                )
            }

            Spacer(Modifier.height(14.dp))

            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text("Find an application", color = NovaMuted, fontSize = 14.sp)
                },
                leadingIcon = {
                    Icon(Icons.Outlined.Search, contentDescription = null, tint = NovaCyan)
                },
                singleLine = true,
                shape = RoundedCornerShape(17.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = NovaText,
                    unfocusedTextColor = NovaText,
                    cursorColor = NovaCyan,
                    focusedBorderColor = NovaCyan.copy(alpha = 0.65f),
                    unfocusedBorderColor = NovaBorder,
                    focusedContainerColor = NovaPanel,
                    unfocusedContainerColor = NovaPanel
                )
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 19.dp, bottom = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    if (query.isBlank()) "YOUR APPLICATIONS" else "SEARCH RESULTS",
                    color = NovaMuted,
                    fontSize = 9.sp,
                    letterSpacing = 1.7.sp,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    "${filtered.size} APPS",
                    color = NovaCyan,
                    fontSize = 9.sp,
                    letterSpacing = 1.sp
                )
            }

            if (filtered.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        if (apps.isEmpty()) "No launchable applications found."
                        else "No applications match your search.",
                        color = NovaMuted,
                        fontSize = 13.sp,
                        textAlign = TextAlign.Center
                    )
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(minSize = 92.dp),
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(top = 4.dp, bottom = 22.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(17.dp)
                ) {
                    items(filtered, key = { it.packageName }) { app ->
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 100.dp)
                                .clickable { onLaunch(app.packageName) }
                                .padding(horizontal = 3.dp, vertical = 5.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(9.dp)
                        ) {
                            Image(
                                bitmap = app.icon.toBitmap(128, 128).asImageBitmap(),
                                contentDescription = app.label,
                                modifier = Modifier.size(54.dp)
                            )
                            Text(
                                text = app.label,
                                color = NovaText,
                                fontSize = 11.sp,
                                lineHeight = 14.sp,
                                fontWeight = FontWeight.Medium,
                                textAlign = TextAlign.Center,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
    }
}
