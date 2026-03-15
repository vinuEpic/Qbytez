import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.qbytezproduct.domain.model.ColorOption
import com.example.qbytezproduct.domain.model.ModelOption
import com.example.qbytezproduct.domain.model.Product
import com.example.qbytezproduct.domain.model.StorageOption
import com.qbytez.pos.domain.model.CartItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID


data class VariantUiState(
    val product: Product? = null,
    val selectedColor: ColorOption? = null,
    val selectedModel: ModelOption? = null,
    val selectedStorage: StorageOption? = null,
    val modifierQuantities: Map<String, Int> = emptyMap(),
    val expandedModifierGroups: Set<String> = setOf("mg1", "mg2")
) {
    val currentPrice: Double
        get() {
            val base = product?.price ?: 0.0
            val colorAdj = selectedColor?.priceAdjustment ?: 0.0
            val modelAdj = selectedModel?.priceAdjustment ?: 0.0
            val storageAdj = selectedStorage?.priceAdjustment ?: 0.0
            val modTotal = product?.variants?.modifiers
                ?.flatMap { it.items }
                ?.sumOf { item ->
                    val qty = modifierQuantities[item.id] ?: 0
                    item.price * qty
                } ?: 0.0
            return base + colorAdj + modelAdj + storageAdj + modTotal
        }

    val mainImageUrl: String
        get() = selectedColor?.imageUrl ?: product?.imageUrl ?: ""
}

class VariantViewModel : ViewModel() {

    private val _state = MutableStateFlow(VariantUiState())
    val varientState: StateFlow<VariantUiState> = _state.asStateFlow()



    fun initProduct(product: Product) {
        _state.value = VariantUiState(
            product = product,
            selectedColor = product.variants?.colors?.firstOrNull(),
            selectedModel = product.variants?.models?.firstOrNull(),
            selectedStorage = product.variants?.storages?.firstOrNull(),
            modifierQuantities = emptyMap()
        )
    }

    fun selectColor(color: ColorOption) {
        _state.update { it.copy(selectedColor = color) }
    }

    fun selectModel(model: ModelOption) {
        _state.update { it.copy(selectedModel = model) }
    }

    fun selectStorage(storage: StorageOption) {
        _state.update { it.copy(selectedStorage = storage) }
    }

    fun updateModifierQuantity(modifierId: String, delta: Int) {
        _state.update { s ->
            val current = s.modifierQuantities[modifierId] ?: 0
            val newQty = maxOf(0, current + delta)
            val updated = s.modifierQuantities.toMutableMap()
            if (newQty == 0) updated.remove(modifierId) else updated[modifierId] = newQty
            s.copy(modifierQuantities = updated)
        }
    }

    fun toggleModifierGroup(groupId: String) {
        _state.update { s ->
            val expanded = s.expandedModifierGroups.toMutableSet()
            if (!expanded.add(groupId)) expanded.remove(groupId)
            s.copy(expandedModifierGroups = expanded)
        }
    }

    fun buildCartItem(): CartItem? {
        val s = _state.value
        val product = s.product ?: return null
        val selectedModifiers = product.variants?.modifiers
            ?.flatMap { it.items }
            ?.mapNotNull { item ->
                val qty = s.modifierQuantities[item.id] ?: 0
                if (qty > 0) item.copy(quantity = qty) else null
            } ?: emptyList()

        return CartItem(
            id = UUID.randomUUID().toString(),
            product = product,
            selectedColor = s.selectedColor,
            selectedModel = s.selectedModel,
            selectedStorage = s.selectedStorage,
            selectedModifiers = selectedModifiers
        )
    }
}

class VariantViewModelFactory : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(VariantViewModel::class.java)) {
            return VariantViewModel() as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
