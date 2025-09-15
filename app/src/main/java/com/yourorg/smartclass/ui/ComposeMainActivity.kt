package com.yourorg.smartclass.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Bookmarks
import androidx.compose.material.icons.outlined.CloudDownload
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LiveTv
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.QuestionAnswer
import androidx.compose.material.icons.outlined.ShowChart
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.yourorg.smartclass.ui.theme.SmartClassTheme

@OptIn(ExperimentalMaterial3Api::class)
class ComposeMainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SmartClassTheme {
                val navController = rememberNavController()
                val destinations = listOf(
                    Dest.Home, Dest.Live, Dest.Downloads, Dest.QnA, Dest.Tests, Dest.Progress, Dest.Bookmarks
                )
                Scaffold(
                    bottomBar = {
                        NavigationBar {
                            val navBackStackEntry by navController.currentBackStackEntryAsState()
                            val currentRoute = navBackStackEntry?.destination?.route
                            destinations.forEach { dest ->
                                NavigationBarItem(
                                    selected = currentRoute == dest.route,
                                    onClick = {
                                        navController.navigate(dest.route) {
                                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    },
                                    icon = { Icon(dest.icon, contentDescription = dest.label) },
                                    label = { Text(dest.label, maxLines = 1) },
                                    alwaysShowLabel = false
                                )
                            }
                        }
                    }
                ) { padding ->
                    NavHost(
                        navController = navController,
                        startDestination = Dest.Home.route,
                        modifier = Modifier.padding(padding)
                    ) {
                        composable(Dest.Home.route) { Screens.HomeScreen() }
                        composable(Dest.Live.route) { Screens.LiveScreen() }
                        composable(Dest.Downloads.route) { Screens.DownloadsScreen() }
                        composable(Dest.QnA.route) { Screens.QnAScreen() }
                        composable(Dest.Tests.route) { Screens.TestsScreen() }
                        composable(Dest.Progress.route) { Screens.ProgressScreen() }
                        composable(Dest.Bookmarks.route) { Screens.BookmarksScreen() }
                    }
                }
            }
        }
    }
}

// Destination model

sealed class Dest(val route: String, val label: String, val icon: ImageVector) {
    data object Home : Dest("home", "Home", Icons.Outlined.Home)
    data object Live : Dest("live", "Live", Icons.Outlined.LiveTv)
    data object Downloads : Dest("downloads", "Downloads", Icons.Outlined.CloudDownload)
    data object QnA : Dest("qna", "Q&A", Icons.Outlined.QuestionAnswer)
    data object Tests : Dest("tests", "Tests", Icons.Outlined.MenuBook)
    data object Progress : Dest("progress", "Progress", Icons.Outlined.ShowChart)
    data object Bookmarks : Dest("bookmarks", "Bookmarks", Icons.Outlined.Bookmarks)
}

// Screen implementations are in Screens.kt


