package com.imthiyas.e_commercecart.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.imthiyas.e_commercecart.data.dto.Product
import com.imthiyas.e_commercecart.ui.components.ProductItem
import com.imthiyas.e_commercecart.ui.viewmodel.CartViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductListScreen(
    vm: CartViewModel,
    onCartClick: () -> Unit
) {
    val products = listOf(
        Product(
            1, "Phone", 60_000L, "Smartphone",
            "https://images.unsplash.com/photo-1511707171634-5f897ff02aa9?w=800"
        ),
        Product(
            2, "Headphones", 20_000L, "Wireless headphones",
            "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=800"
        ),
        Product(
            3, "Keyboard", 15_000L, "Mechanical keyboard",
            "https://images.unsplash.com/photo-1587829741301-dc798b83add3?w=800"
        ),
        Product(
            4, "Mouse", 8_000L, "Wireless mouse",
            "https://images.unsplash.com/photo-1527814050087-3793815479db?w=800"
        )
    )

    val uiState by vm.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Products") },
                actions = {
                    TextButton(onClick = onCartClick) {
                        Text("Cart (${uiState.cartItems.sumOf { it.quantity }})")
                    }
                }
            )
        }
    ) { paddingValues ->

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(
                items = products,
                key = { it.id }
            ) { product ->

                ProductItem(product,  onAddToCart = { vm.addToCart(product) }, modifier = Modifier)
            }
        }
    }
}
