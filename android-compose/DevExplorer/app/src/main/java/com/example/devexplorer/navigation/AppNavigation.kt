package com.example.devexplorer.navigation

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.navigation.NavArgument
import androidx.navigation.NavHost
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.devexplorer.ui.screens.FollowScreens
import com.example.devexplorer.ui.screens.UserProfileScreen
import com.example.devexplorer.ui.screens.UserScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Follow.route
    ) {
        composable(Screen.Users.route) {
            UserScreen(
                onUserClick = { userName ->
                    navController.navigate(Screen.Profile.createRoute(userName))
                }
            )
        }

        composable(Screen.Follow.route) {
            FollowScreens()
        }


        composable(
            route = Screen.Profile.route,
            arguments = listOf(
                navArgument("username") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            val userName = backStackEntry.arguments?.getString("username") ?: ""
            Log.d("NAV_DEBUG", "Username: $userName")
            UserProfileScreen(userName = userName)
        }
    }
}