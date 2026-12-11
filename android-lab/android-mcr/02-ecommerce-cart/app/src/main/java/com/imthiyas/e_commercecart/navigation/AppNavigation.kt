package com.imthiyas.e_commercecart.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.imthiyas.e_commercecart.ui.screens.CartScreen
import com.imthiyas.e_commercecart.ui.screens.ProductListScreen
import com.imthiyas.e_commercecart.ui.viewmodel.CartViewModel

@Composable
fun AppNavigation(
    cartViewModel: CartViewModel
) {

    val navController = rememberNavController()


    NavHost(
        navController = navController,
        startDestination = "products"
    ) {
        composable("products") {
            ProductListScreen(vm = cartViewModel, { navController.navigate("cart") })
        }

        composable("cart") {

            CartScreen(vm = cartViewModel, onBackClick = { navController.popBackStack() })
        }
    }

}