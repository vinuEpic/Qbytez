package com.example.qbytezproduct.presentation.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.qbytezproduct.presentation.items.ProductListItem
import com.example.qbytezproduct.presentation.viewModel.productUiState
import kotlinx.coroutines.flow.StateFlow
import androidx.compose.runtime.collectAsState
import com.example.qbytezproduct.domain.model.Product

@Composable
fun ProductList(
    productsUiState: StateFlow<productUiState>,
    onProductClick: (Product) -> Unit,
    modifier: Modifier = Modifier
) {
    var products: List<Product> = productsUiState.collectAsState().value.products

    Column(modifier = modifier.fillMaxHeight()) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(vertical = 4.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),

            ) {
            items(products, key = { it.id }) { product ->
                ProductListItem(
                    product = product,
                    onClick = { onProductClick(product) }
                )
            }
        }
    }
}