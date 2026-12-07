package com.utravel.app.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import com.utravel.app.ui.booking.BookRootScreen
import com.utravel.app.ui.home.ExploreScreen
import com.utravel.app.ui.login.LoginScreen
import com.utravel.app.ui.profile.ProfileScreen
import com.utravel.app.ui.trips.MyTripsScreen
import com.utravel.app.ui.travel.TravelGameScreen

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Login : Screen("login", "Login", Icons.Default.Home)
    object Explore : Screen("explore", "Explore", Icons.Default.Home)
    object Book : Screen("book", "Book", Icons.Default.Search)
    object Travel : Screen("travel", "Travel", Icons.Default.PlayArrow)
    object Trips : Screen("trips", "Trips", Icons.AutoMirrored.Filled.List)
    object Profile : Screen("profile", "Profile", Icons.Default.Person)
}

@Composable
fun UTravelNavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Screen.Login.route) {
        composable(Screen.Login.route) { LoginScreen(navController) }
        composable(Screen.Explore.route) { ExploreScreen(navController) }
        composable(Screen.Book.route) { BookRootScreen(navController) }
        composable(Screen.Travel.route) { TravelGameScreen(navController) }
        composable(Screen.Trips.route) { MyTripsScreen(navController) }
        composable(Screen.Profile.route) { ProfileScreen(navController) }
    }
}

@Composable
fun UTravelBottomBar(navController: NavHostController) {
    val items = listOf(Screen.Explore, Screen.Book, Screen.Travel, Screen.Trips, Screen.Profile)
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    if (currentRoute == Screen.Login.route) return

    NavigationBar {
        items.forEach { screen ->
            NavigationBarItem(
                icon = { Icon(screen.icon, contentDescription = screen.title) },
                label = { Text(screen.title) },
                selected = currentRoute == screen.route,
                onClick = {
                    navController.navigate(screen.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    }
}
