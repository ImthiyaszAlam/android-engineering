package com.imthiyas.e_commercecart.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.imthiyas.e_commercecart.data.dto.CartItem
import com.imthiyas.e_commercecart.data.dto.Product
import com.imthiyas.e_commercecart.ui.state.CartUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CartViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(CartUiState())
    val uiState = _uiState.asStateFlow()




    fun addToCart(product: Product) {
        _uiState.update { currentState ->
            val existing = currentState.cartItems.any {
                it.product.id == product.id
            }

            currentState.copy(
                cartItems = if (existing) {
                    currentState.cartItems.map { item ->
                        if (item.product.id == product.id) {
                            item.copy(quantity = item.quantity + 1)
                        } else {
                            item
                        }
                    }
                } else {
                    currentState.cartItems + CartItem(product, 1)
                }
            )
        }
    }

    fun increaseQuantity(productId: Int) {
        _uiState.update { currentState ->
            currentState.copy(
                cartItems = currentState.cartItems.map { item ->
                    if (item.product.id == productId) {
                        item.copy(quantity = item.quantity + 1)
                    } else {
                        item
                    }
                }
            )
        }
    }

    fun decreaseQuantity(productId: Int) {
        _uiState.update { currentState ->
            currentState.copy(
                cartItems = currentState.cartItems.map { item ->
                    if (item.product.id == productId) {
                        item.copy(quantity = (item.quantity - 1).coerceAtLeast(1))
                    } else {
                        item
                    }
                }
            )
        }
    }

    fun removeFromCart(productId: Int) {
        _uiState.update { currentState ->
            currentState.copy(
                cartItems = currentState.cartItems.filterNot { item ->
                    item.product.id == productId
                }
            )
        }
    }
}