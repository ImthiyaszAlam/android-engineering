package com.imthiyas.e_commercecart.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.imthiyas.e_commercecart.data.dto.CartItem
import com.imthiyas.e_commercecart.data.dto.Product
import com.imthiyas.e_commercecart.domain.CartPriceCalculator
import com.imthiyas.e_commercecart.ui.state.CartUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CartViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(CartUiState())
    val uiState = _uiState.asStateFlow()




    // Common function for updating cart and price summary
    private fun updateCartItems(
        transform: (List<CartItem>) -> List<CartItem>
    ) {
        _uiState.update { currentState ->

            val updatedItems = transform(currentState.cartItems)

            currentState.copy(
                cartItems = updatedItems,
                priceSummary = CartPriceCalculator.calculate(updatedItems)
            )
        }
    }

    // Add product or increase existing quantity
    fun addToCart(product: Product) {
        updateCartItems { items ->

            if (items.any { it.product.id == product.id }) {
                items.map { item ->
                    if (item.product.id == product.id) {
                        item.copy(quantity = item.quantity + 1)
                    } else {
                        item
                    }
                }
            } else {
                items + CartItem(product, 1)
            }
        }
    }

    // Increase quantity
    fun increaseQuantity(productId: Int) {
        updateCartItems { items ->
            items.map { item ->
                if (item.product.id == productId) {
                    item.copy(quantity = item.quantity + 1)
                } else {
                    item
                }
            }
        }
    }

    // Decrease quantity (minimum 1)
    fun decreaseQuantity(productId: Int) {
        updateCartItems { items ->
            items.map { item ->
                if (item.product.id == productId) {
                    item.copy(
                        quantity = (item.quantity - 1).coerceAtLeast(1)
                    )
                } else {
                    item
                }
            }
        }
    }

    // Remove product
    fun removeFromCart(productId: Int) {
        updateCartItems { items ->
            items.filterNot { it.product.id == productId }
        }
    }

}