package com.imthiyas.e_commercecart.data.dto

data class CartPriceSummary(
    val subtotal: Long = 0L,
    val discount: Long = 0L,
    val deliveryFee: Long = 0L,
    val grandTotal: Long = 0L
)
