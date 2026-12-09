package com.imthiyas.githubexplorer.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.imthiyas.githubexplorer.ui.search.GithubScreen

@Composable
fun AppNavigation(
    navHostController: NavHostController = rememberNavController()
) {

    NavHost(
        navController = navHostController,
        startDestination = "github"
    ) {

        composable("github") {
            GithubScreen()
        }

    }

}