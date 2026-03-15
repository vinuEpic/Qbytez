package com.example.qbytezproduct.domain.respository

import com.example.qbytezproduct.domain.model.Product
import kotlinx.coroutines.flow.Flow

interface ProductRepository {
    fun getProducts(): Flow<List<Product>>
    suspend fun getProductById(id: String): Product?
}
