import com.qbytez.pos.domain.model.Cart
import com.qbytez.pos.domain.model.CartItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CartRepositoryImpl : CartRepository {

    private val _cart = MutableStateFlow(
        Cart(id = "SC-001", label = "SC-001", items = emptyList())
    )

    override fun getActiveCart(): Flow<Cart> = _cart.asStateFlow()

    override suspend fun addItem(item: CartItem) {
        _cart.update { cart ->
            val existingIndex = cart.items.indexOfFirst {
                it.product.id == item.product.id &&
                it.selectedColor?.id == item.selectedColor?.id &&
                it.selectedModel?.id == item.selectedModel?.id &&
                it.selectedStorage?.id == item.selectedStorage?.id
            }
            if (existingIndex >= 0) {
                val updatedItems = cart.items.toMutableList()
                val existing = updatedItems[existingIndex]
                updatedItems[existingIndex] = existing.copy(quantity = existing.quantity + item.quantity)
                cart.copy(items = updatedItems)
            } else {
                cart.copy(items = cart.items + item)
            }
        }
    }

    override suspend fun removeItem(itemId: String) {
        _cart.update { cart ->
            cart.copy(items = cart.items.filter { it.id != itemId })
        }
    }

    override suspend fun updateItemQuantity(itemId: String, quantity: Int) {
        _cart.update { cart ->
            if (quantity <= 0) {
                cart.copy(items = cart.items.filter { it.id != itemId })
            } else {
                cart.copy(items = cart.items.map {
                    if (it.id == itemId) it.copy(quantity = quantity) else it
                })
            }
        }
    }

    override suspend fun clearCart() {
        _cart.update { it.copy(items = emptyList()) }
    }
}
