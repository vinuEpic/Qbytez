package com.example.qbytezproduct.presentation.screen.viewModel

import AddItemToCartUseCase
import GetActiveCartUseCase
import RemoveItemFromCartUseCase
import UpdateCartItemQuantityUseCase
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.qbytezproduct.domain.model.HoldOrder
import com.qbytez.pos.domain.model.Cart
import com.qbytez.pos.domain.model.CartItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class HoldOrderUiState(
    val cart: Cart = Cart("SC-001", "SC-001"),
    val holdOrders: List<HoldOrder> = listOf(
        HoldOrder("SC-001", 40.0),
        HoldOrder("SC-002", 40.0),
        HoldOrder("SL-001", 40.0),
        HoldOrder("GD-001", 40.0)
    ),
)


class CartViewModel(
    private val getActiveCartUseCase: GetActiveCartUseCase,
    private val addItemToCartUseCase: AddItemToCartUseCase,
    private val removeItemFromCartUseCase: RemoveItemFromCartUseCase,
    private val updateCartItemQuantityUseCase: UpdateCartItemQuantityUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(HoldOrderUiState());
    val uiState: StateFlow<HoldOrderUiState> = _uiState.asStateFlow()

    init {
        observeCart()
    }


    private fun observeCart() {
        viewModelScope.launch {
            getActiveCartUseCase().collect { cart ->
                _uiState.update { it.copy(cart = cart) }
            }
        }
    }
    fun onAddToCart(item: CartItem) {
        viewModelScope.launch {
            addItemToCartUseCase(item)
        }
    }

    fun onRemoveCartItem(itemId: String) {
        viewModelScope.launch {
            removeItemFromCartUseCase(itemId)
        }
    }

    fun onUpdateQuantity(itemId: String, quantity: Int) {
        viewModelScope.launch {
            updateCartItemQuantityUseCase(itemId, quantity)
        }
    }

    fun onUpdateModifierQuantity(itemId: String, modifierId: String, newQty: Int) {
        viewModelScope.launch {
            val currentItem = _uiState.value.cart.items.find { it.id == itemId } ?: return@launch

            val updatedModifiers = if (newQty <= 0) {
                currentItem.selectedModifiers.filter { it.id != modifierId }
            } else {
                currentItem.selectedModifiers.map { mod ->
                    if (mod.id == modifierId) mod.copy(quantity = newQty) else mod
                }
            }
            val updatedItem = currentItem.copy(selectedModifiers = updatedModifiers)
            removeItemFromCartUseCase(itemId)
            addItemToCartUseCase(updatedItem)
        }
    }

}

class CartViewModelFactory(
    private val getActiveCartUseCase: GetActiveCartUseCase,
    private val addItemToCartUseCase: AddItemToCartUseCase,
    private val removeItemFromCartUseCase: RemoveItemFromCartUseCase,
    private val updateCartItemQuantityUseCase: UpdateCartItemQuantityUseCase,
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CartViewModel::class.java)) {
            return CartViewModel(
                getActiveCartUseCase = getActiveCartUseCase,
                addItemToCartUseCase = addItemToCartUseCase,
                removeItemFromCartUseCase = removeItemFromCartUseCase,
                updateCartItemQuantityUseCase = updateCartItemQuantityUseCase,
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}