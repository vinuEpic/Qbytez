package com.example.qbytezproduct.presentation.viewModel
import AddItemToCartUseCase
import GetActiveCartUseCase
import GetProductsUseCase
import RemoveItemFromCartUseCase
import UpdateCartItemQuantityUseCase
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.qbytezproduct.domain.model.Product
import com.qbytez.pos.domain.model.CartItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class productUiState(
    val products: List<Product> = emptyList(),
    val selectedProduct: Product? = null,
    val showVariantPanel: Boolean = false,

    )
class ProductViewModel(
    private val getProductsUseCase: GetProductsUseCase,
    private val addItemToCartUseCase: AddItemToCartUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(productUiState())
    val productUiState: StateFlow<productUiState> = _uiState.asStateFlow()


    init {
        loadProducts()
    }

    private fun loadProducts() {
        viewModelScope.launch {
            getProductsUseCase().collect { products ->
                _uiState.update { it.copy(products = products) }
            }
        }
    }

    fun onProductClick(product: Product) {
        if (product.hasVariants) {
            _uiState.update { it.copy(selectedProduct = product, showVariantPanel = true) }
        } else {
            viewModelScope.launch {
                addItemToCartUseCase(CartItem(product = product))
            }
        }
    }

    fun onCloseVariantPanel() {
        _uiState.update { it.copy(showVariantPanel = false, selectedProduct = null) }
    }
}

class ProductViewModelFactory(
    private val getProductsUseCase: GetProductsUseCase,
    private val addItemToCartUseCase: AddItemToCartUseCase
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ProductViewModel::class.java)) {
            return ProductViewModel(
                getProductsUseCase = getProductsUseCase,
                addItemToCartUseCase = addItemToCartUseCase
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}