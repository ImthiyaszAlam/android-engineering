package com.imthiyas.e_commercecart.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.imthiyas.e_commercecart.ui.viewmodel.CartViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    vm: CartViewModel,
    onBackClick: () -> Unit
) {
    Scaffold(topBar = { TopAppBar(title = { Text(text = "Cart") }) }) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
        ) {

            Card() {
                Row() {

                    AsyncImage(model = "", contentDescription = null)
                    Column() {
                        Text(text = "Products")
                        Row() {
                            Text(text = "Products")
                            Text(text = "Products")
                        }
                        Text(text = "Price Details")

                        Row() {
                            Text(text = "Products", modifier = Modifier.weight(1f))
                            Text(text = "Products", modifier = Modifier.weight(1f))
                        }

                    }
                }
            }

        }
    }
}