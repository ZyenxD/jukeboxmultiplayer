package com.neigapps.jukeboxmultiplayer.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.neigapps.jukeboxmultiplayer.getPlatform
import com.neigapps.jukeboxmultiplayer.ui.screens.PlaceholderScreen
import jukeboxmultiplayer.shared.generated.resources.Res
import jukeboxmultiplayer.shared.generated.resources.ic_library
import jukeboxmultiplayer.shared.generated.resources.ic_playlists
import jukeboxmultiplayer.shared.generated.resources.ic_settings
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

enum class Tab(val label: String, val icon: DrawableResource) {
    Library("Library", Res.drawable.ic_library),
    Playlists("Playlists", Res.drawable.ic_playlists),
    Settings("Settings", Res.drawable.ic_settings),
}

@Composable
fun AppShell() {
    var current by remember { mutableStateOf(Tab.Library) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                Tab.entries.forEach { tab ->
                    NavigationBarItem(
                        selected = tab == current,
                        onClick = { current = tab },
                        icon = { Icon(painterResource(tab.icon), contentDescription = null) },
                        label = { Text(tab.label) }
                    )
                }
            }
        },
    ) { innerPadding ->
        val screenModifier = Modifier.padding(innerPadding)
        when (current) {
            Tab.Library -> PlaceholderScreen(
                title = "Library",
                message = "Your local songs and saved links will appear here (Phase 1).",
                modifier = screenModifier,
            )
            Tab.Playlists -> PlaceholderScreen(
                title = "Playlists",
                message = "Mixed playlists of local and streamed songs (Phase 3).",
                modifier = screenModifier,
            )
            Tab.Settings -> PlaceholderScreen(
                title = "Settings",
                message = "Running on ${getPlatform()}",
                modifier = screenModifier,
            )
        }
    }
}