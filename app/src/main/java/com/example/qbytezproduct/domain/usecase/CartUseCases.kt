
import com.qbytez.pos.domain.model.Cart
import com.qbytez.pos.domain.model.CartItem
import kotlinx.coroutines.flow.Flow

class GetActiveCartUseCase(
    private val repository: CartRepository
) {
    operator fun invoke(): Flow<Cart> = repository.getActiveCart()
}

class AddItemToCartUseCase(
    private val repository: CartRepository
) {
    suspend operator fun invoke(item: CartItem) = repository.addItem(item)
}

class RemoveItemFromCartUseCase(
    private val repository: CartRepository
) {
    suspend operator fun invoke(itemId: String) = repository.removeItem(itemId)
}

class UpdateCartItemQuantityUseCase(
    private val repository: CartRepository
) {
    suspend operator fun invoke(itemId: String, quantity: Int) =
        repository.updateItemQuantity(itemId, quantity)
}
