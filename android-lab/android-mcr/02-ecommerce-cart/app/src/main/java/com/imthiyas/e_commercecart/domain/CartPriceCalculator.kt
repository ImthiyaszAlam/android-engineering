package com.imthiyas.e_commercecart.domain

import com.imthiyas.e_commercecart.data.dto.CartItem
import com.imthiyas.e_commercecart.data.dto.CartPriceSummary

object CartPriceCalculator {

    fun calculate(items: List<CartItem>): CartPriceSummary {

        val subTotal = items.sumOf { item ->
            item.product.price * item.quantity
        }

        val discount = if (subTotal > 100_000) {
            subTotal * 10 / 100
        } else {
            0L
        }

        val deliveryFee = if (subTotal < 50_000) {
            5_000L
        } else {
            0L
        }

        val grandTotal = subTotal - discount + deliveryFee
        return CartPriceSummary(
            subtotal = subTotal,
            discount = discount,
            deliveryFee = deliveryFee,
            grandTotal = grandTotal
        )
    }
}