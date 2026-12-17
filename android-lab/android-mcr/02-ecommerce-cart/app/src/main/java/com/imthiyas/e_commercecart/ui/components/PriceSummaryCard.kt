package com.imthiyas.e_commercecart.ui.components

import android.widget.Button
import android.widget.Space
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import java.nio.file.WatchEvent

@Composable
fun PriceSummaryCard(
    subTotal: Long,
    discount: Long,
    deliveryFee: Long,
    grandTotal: Long,
    onCheckoutClick: () -> Unit
) {

    Card(shape = RoundedCornerShape(8.dp)) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(text = "Price Details", fontWeight = FontWeight.Bold)

            Spacer(modifier = Modifier.height(16.dp))

            PriceRow("Sub Total : ", subTotal)
            PriceRow("Discount : ", discount)
            PriceRow("Delivery Fee : ", deliveryFee)

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "Grand Total", fontWeight = FontWeight.Bold)

                Text(
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.bodyLarge,
                    text = "₹${"%.2f".format(grandTotal / 100.0)}"
                )
            }

            androidx.compose.material3.Button(
                onClick = onCheckoutClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            ) {
                Text(text = "Proceed to Checkout")
            }

        }

    }

}