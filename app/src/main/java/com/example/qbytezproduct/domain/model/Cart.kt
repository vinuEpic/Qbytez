package com.qbytez.pos.domain.model

import com.example.qbytezproduct.domain.model.ColorOption
import com.example.qbytezproduct.domain.model.ModelOption
import com.example.qbytezproduct.domain.model.ModifierItem
import com.example.qbytezproduct.domain.model.Product
import com.example.qbytezproduct.domain.model.StorageOption

data class CartItem(
    val id: String = java.util.UUID.randomUUID().toString(),
    val product: Product,
    val quantity: Int = 1,
    val selectedColor: ColorOption? = null,
    val selectedModel: ModelOption? = null,
    val selectedStorage: StorageOption? = null,
    val selectedModifiers: List<ModifierItem> = emptyList()
) {
    val unitPrice: Double
        get() {
            val basePrice = product.price
            val colorAdj = selectedColor?.priceAdjustment ?: 0.0
            val modelAdj = selectedModel?.priceAdjustment ?: 0.0
            val storageAdj = selectedStorage?.priceAdjustment ?: 0.0
            val modifiersTotal = selectedModifiers.sumOf { it.price * it.quantity }
            return basePrice + colorAdj + modelAdj + storageAdj + modifiersTotal
        }

    val totalPrice: Double
        get() = unitPrice * quantity
}

data class Cart(
    val id: String,
    val label: String,
    val items: List<CartItem> = emptyList()
) {
    val total: Double get() = items.sumOf { it.totalPrice }
    val totalQuantity: Int get() = items.sumOf { it.quantity }
}

data class HoldOrder(
    val id: String,
    val label: String,
    val total: Double
)
