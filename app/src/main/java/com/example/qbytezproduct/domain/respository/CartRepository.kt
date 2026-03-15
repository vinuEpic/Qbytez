
import com.qbytez.pos.domain.model.Cart
import com.qbytez.pos.domain.model.CartItem
import kotlinx.coroutines.flow.Flow

interface CartRepository {
    fun getActiveCart(): Flow<Cart>
    suspend fun addItem(item: CartItem)
    suspend fun removeItem(itemId: String)
    suspend fun updateItemQuantity(itemId: String, quantity: Int)
    suspend fun clearCart()
}
