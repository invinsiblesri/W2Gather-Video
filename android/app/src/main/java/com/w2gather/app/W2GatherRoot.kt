package com.w2gather.app

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LibraryBooks
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.w2gather.app.feature.history.HistoryScreen
import com.w2gather.app.feature.home.HomeScreen
import com.w2gather.app.feature.library.LibraryScreen
import com.w2gather.app.feature.player.OnlineUrlScreen
import com.w2gather.app.feature.settings.SettingsScreen
import com.w2gather.app.feature.watchtogether.WatchTogetherScreen
import com.w2gather.app.navigation.Screen

@Composable
fun W2GatherRoot() {
    val nav = rememberNavController()
    Scaffold(
        bottomBar = {
            NavigationBar {
                listOf(Screen.Home, Screen.Library, Screen.WatchTogether, Screen.History, Screen.Settings).forEach { s ->
                    NavigationBarItem(
                        selected = false,
                        onClick = { nav.navigate(s.route) { launchSingleTop = true } },
                        icon = { Icon(s.icon, contentDescription = s.title) },
                        label = { Text(s.title) }
                    )
                }
            }
        }
    ) { _ ->
        NavHost(navController = nav, startDestination = Screen.Home.route) {
            composable(Screen.Home.route) { HomeScreen(nav) }
            composable(Screen.Library.route) { LibraryScreen() }
            composable(Screen.WatchTogether.route) { WatchTogetherScreen() }
            composable(Screen.History.route) { HistoryScreen() }
            composable(Screen.Settings.route) { SettingsScreen() }
            composable(Screen.OnlineUrl.route) { OnlineUrlScreen() }
        }
    }
}
