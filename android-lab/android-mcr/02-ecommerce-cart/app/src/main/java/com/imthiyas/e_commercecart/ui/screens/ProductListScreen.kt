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
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.imthiyas.e_commercecart.data.dto.Product
import com.imthiyas.e_commercecart.ui.viewmodel.CartViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductListScreen(
    vm: CartViewModel,
    onCartClick: () -> Unit
) {
    val products = listOf(
        Product(1, "Phone", 60_000L, "Smartphone", ""),
        Product(2, "Headphones", 20_000L, "Wireless headphones", ""),
        Product(3, "Keyboard", 15_000L, "Mechanical keyboard", ""),
        Product(4, "Mouse", 8_000L, "Wireless mouse", "")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Products") }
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

                Card {
                    androidx.compose.foundation.layout.Column(
                        modifier = Modifier
                            .padding(12.dp)
                            .clickable(onClick = onCartClick),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(text = product.name)
                        Text(text = product.description)
                        Text(text = "₹${product.price}")
                    }
                }
            }
        }
    }
}
