package com.nova.launcher

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import com.nova.launcher.data.LaunchableApp
import com.nova.launcher.ui.AcademyScreen
import com.nova.launcher.ui.AppDrawerScreen
import com.nova.launcher.ui.HomeScreen
import com.nova.launcher.ui.NovaTheme
import com.nova.launcher.ui.SettingsScreen

private enum class Destination { HOME, APPS, ACADEMY, SETTINGS }

class MainActivity : ComponentActivity() {
    private var apps by mutableStateOf<List<LaunchableApp>>(emptyList())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        apps = loadLaunchableApps()
        setContent {
            NovaTheme {
                var destination by remember { mutableStateOf(Destination.HOME) }
                when (destination) {
                    Destination.HOME -> HomeScreen(
                        apps = apps,
                        onOpenApps = { destination = Destination.APPS },
                        onOpenAcademy = { destination = Destination.ACADEMY },
                        onOpenSettings = { destination = Destination.SETTINGS },
                        onLaunch = ::launchApp
                    )
                    Destination.APPS -> AppDrawerScreen(
                        apps = apps,
                        onBack = { destination = Destination.HOME },
                        onLaunch = ::launchApp
                    )
                    Destination.ACADEMY -> AcademyScreen(onBack = { destination = Destination.HOME })
                    Destination.SETTINGS -> SettingsScreen(
                        onBack = { destination = Destination.HOME },
                        onOpenApps = { destination = Destination.APPS }
                    )
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        if (apps.isNotEmpty()) apps = loadLaunchableApps()
    }

    private fun loadLaunchableApps(): List<LaunchableApp> {
        val intent = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)
        return packageManager.queryIntentActivities(intent, 0)
            .mapNotNull { info ->
                val packageName = info.activityInfo.packageName
                if (packageName == this.packageName) return@mapNotNull null
                LaunchableApp(info.loadLabel(packageManager).toString(), packageName, info.loadIcon(packageManager))
            }
            .distinctBy { it.packageName }
            .sortedBy { it.label.lowercase() }
    }

    private fun launchApp(packageName: String) {
        packageManager.getLaunchIntentForPackage(packageName)?.let(::startActivity)
    }
}
