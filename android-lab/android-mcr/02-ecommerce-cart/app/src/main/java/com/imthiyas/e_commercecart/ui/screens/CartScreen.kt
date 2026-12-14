package com.imthiyas.e_commercecart.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.imthiyas.e_commercecart.ui.viewmodel.CartViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    vm: CartViewModel,
    onBackClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Cart") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                })
        }

    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(all = 16.dp)
                .padding(paddingValues)

        ) {

            Card(
                modifier = Modifier

                    .fillMaxWidth()
                    .clip(shape = RoundedCornerShape(8.dp)),
                elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
            ) {

                Column(modifier = Modifier.padding(16.dp)) {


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
}