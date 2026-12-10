package com.imthiyas.e_commercecart.ui.state

import com.imthiyas.e_commercecart.data.dto.CartItem
import com.imthiyas.e_commercecart.data.dto.CartPriceSummary

data class CartUiState(
    val cartItems: List<CartItem> = emptyList(),
    val priceSummary: CartPriceSummary = CartPriceSummary(),
    val isLoading: Boolean = false,
    val error: String? = null
)
