package com.imthiyas.e_commercecart.ui.components

import android.graphics.Color
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.imthiyas.e_commercecart.data.dto.Product

@Composable
fun ProductItem(
    product: Product,
    onAddToCart: (product: Product) -> Unit,
    modifier: Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = modifier
                .padding(8.dp)
                .clip(shape = RoundedCornerShape(4.dp))
        ) {

            AsyncImage(
                model = product.productImage, contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = modifier.height(2.dp))
            Text(text = product.name, style = MaterialTheme.typography.bodySmall)
            Text(text = product.description, style = MaterialTheme.typography.titleSmall)

            Spacer(modifier = modifier.height(2.dp))
            Button(
                shape = RoundedCornerShape(8.dp),
                onClick = { onAddToCart(product) },
                modifier = modifier
                    .clip(RoundedCornerShape(8.dp))
                    .fillMaxWidth()
            ) {
                Text(text = "Add to Cart")
            }
        }

    }

}