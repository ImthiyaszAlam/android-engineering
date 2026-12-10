package com.imthiyas.e_commercecart.ui.state

import com.imthiyas.e_commercecart.data.dto.CartItem

data class CartUiState(
    val cartItems: List<CartItem> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
