package com.example.qbytezproduct.domain.model

data class Product(
    val id: String,
    val name: String,
    val price: Double,
    val imageUrl: String,
    val barcode: String,
    val unit: String,
    val stock: Int,
    val hasVariants: Boolean = false,
    val variants: ProductVariants? = null
)

data class ProductVariants(
    val colors: List<ColorOption>,
    val models: List<ModelOption>,
    val storages: List<StorageOption>,
    val modifiers: List<ModifierGroup>
)

data class ColorOption(
    val id: String,
    val name: String,
    val imageUrl: String,
    val priceAdjustment: Double = 0.0
)

data class ModelOption(
    val id: String,
    val name: String,
    val displayInfo: String,
    val priceAdjustment: Double = 0.0
)

data class StorageOption(
    val id: String,
    val label: String,
    val priceAdjustment: Double = 0.0
)

data class ModifierGroup(
    val id: String,
    val name: String,
    val items: List<ModifierItem>
)

data class ModifierItem(
    val id: String,
    val name: String,
    val price: Double,
    var quantity: Int = 1
)
