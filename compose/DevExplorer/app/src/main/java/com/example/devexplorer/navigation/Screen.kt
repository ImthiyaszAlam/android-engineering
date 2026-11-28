package com.example.devexplorer.navigation

sealed class Screen(val route: String) {
    data object Users : Screen("users")
    data object Profile : Screen("profile/{username}") {
        fun createRoute(username: String) = "profile/$username"
    }

}
