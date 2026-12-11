package com.imthiyas.e_commercecart

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.imthiyas.e_commercecart.navigation.AppNavigation
import com.imthiyas.e_commercecart.ui.theme.ECommerceCartTheme
import com.imthiyas.e_commercecart.ui.viewmodel.CartViewModel

class MainActivity : ComponentActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val cartViewModel: CartViewModel = viewModel()

            ECommerceCartTheme {
                AppNavigation(cartViewModel)
            }
        }
    }
}
