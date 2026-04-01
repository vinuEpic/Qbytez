package com.example.qbytezproduct

import AddItemToCartUseCase
import BoundedBottomSheet
import CartRepositoryImpl
import CheckoutPanel
import GetActiveCartUseCase
import GetProductsUseCase
import ProductRepositoryImpl
import RemoveItemFromCartUseCase
import UpdateCartItemQuantityUseCase
import VariantSelectorPanel
import VariantViewModel
import VariantViewModelFactory
import android.content.Context
import android.content.pm.ActivityInfo
import android.content.res.Configuration
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import com.example.qbytezproduct.presentation.screen.CartScreen
import com.example.qbytezproduct.presentation.screen.viewModel.CartViewModel
import com.example.qbytezproduct.ui.theme.QbytezProductTheme
import androidx.compose.ui.unit.Dp
import androidx.lifecycle.ViewModelProvider
import com.example.qbytezproduct.presentation.screen.ProductList
import com.example.qbytezproduct.presentation.screen.viewModel.CartViewModelFactory
import com.example.qbytezproduct.presentation.screen.viewModel.HoldOrderUiState
import com.example.qbytezproduct.presentation.viewModel.ProductViewModel
import com.example.qbytezproduct.presentation.viewModel.ProductViewModelFactory
import com.example.qbytezproduct.ui.theme.bgColor
import com.example.qbytezproduct.ui.theme.bgGrey
import com.example.qbytezproduct.ui.theme.purpleText
import kotlinx.coroutines.flow.StateFlow

class MainActivity : ComponentActivity() {

    private lateinit var productViewModel: ProductViewModel
    private lateinit var cartViewModel: CartViewModel
    private lateinit var variantViewModel: VariantViewModel


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_USER_LANDSCAPE


        enableEdgeToEdge()

        val repository = ProductRepositoryImpl()
        val getProductsUseCase = GetProductsUseCase(repository)

        val cartRepository = CartRepositoryImpl()

        val addItemToCartUseCase = AddItemToCartUseCase(cartRepository)


        val posFactory =
            ProductViewModelFactory(getProductsUseCase = getProductsUseCase, addItemToCartUseCase)

        productViewModel = ViewModelProvider(this, posFactory)[ProductViewModel::class.java]

        val cartFactory = CartViewModelFactory(
            getActiveCartUseCase = GetActiveCartUseCase(cartRepository),
            addItemToCartUseCase = AddItemToCartUseCase(cartRepository),
            removeItemFromCartUseCase = RemoveItemFromCartUseCase(cartRepository),
            updateCartItemQuantityUseCase = UpdateCartItemQuantityUseCase(cartRepository)
        )
        cartViewModel = ViewModelProvider(this, cartFactory)[CartViewModel::class.java]

        val variantFactory = VariantViewModelFactory()
        variantViewModel = ViewModelProvider(this, variantFactory)[VariantViewModel::class.java]

//        if (!isInternetAvailable()) {
//            Toast.makeText(this, "No internet connection", Toast.LENGTH_LONG).show()
//        }

        setContent {
            QbytezProductTheme {
                Scaffold(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(color = bgGrey)
                ) { innerPadding ->
                    AdaptiveMainScreen(
                        modifier = Modifier.padding(innerPadding),
                        cartViewModel,
                        productViewModel,
                        variantViewModel
                    )
                }
            }
        }
    }

    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        if (newConfig.orientation == Configuration.ORIENTATION_PORTRAIT) {
            requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_USER_LANDSCAPE
        }
    }

//    private fun isInternetAvailable(): Boolean {
//        val connectivityManager = getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
//        val network = connectivityManager.activeNetwork ?: return false
//        val capabilities = connectivityManager.getNetworkCapabilities(network) ?: return false
//        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
//    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdaptiveMainScreen(
    modifier: Modifier = Modifier,
    cartViewModel: CartViewModel,
    productViewModel: ProductViewModel,
    variantViewModel: VariantViewModel
) {
    val holdOrders = cartViewModel.uiState

    val variantState = variantViewModel.varientState

    var prodcutUiStateValue = productViewModel.productUiState.collectAsState().value;


    LaunchedEffect(prodcutUiStateValue.selectedProduct) {
        prodcutUiStateValue.selectedProduct?.let { variantViewModel.initProduct(it) }
    }


    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val windowWidth = maxWidth
        TabletLayout(holdOrders, productViewModel, variantViewModel, cartViewModel, windowWidth)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TabletLayout(
    holdOrders: StateFlow<HoldOrderUiState>,
    productVM: ProductViewModel,
    varientVM: VariantViewModel,
    cartVM: CartViewModel,
    totalWidth: Dp
) {

    val productUiState = productVM.productUiState
    val prodcutUiStateValue = productVM.productUiState.collectAsState().value
    val cartUiStateValue = cartVM.uiState.collectAsState().value

    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true
    )

    Row(modifier = Modifier.fillMaxSize().background(color = bgColor)) {

        Box(Modifier.weight(1f)) {
            CartScreen(
                holdOrders, cartUiStateValue.cart,
                onUpdateQuantity = cartVM::onUpdateQuantity,
                onRemoveItem = cartVM::onRemoveCartItem,
                onUpdateModifierQuantity = cartVM::onUpdateModifierQuantity
            )
        }

        Box(
            modifier = Modifier
                .weight(2f)
                .fillMaxHeight()
        ) {
            Row {
                Box(Modifier.weight(1f)) {
                    ProductList(
                        productsUiState = productUiState,
                        onProductClick = productVM::onProductClick,
                        modifier = Modifier.fillMaxSize()
                    )
                }
                Box(Modifier.weight(1f)) {
                    CheckoutPanel(
                        onCheckout = {},
                        modifier = Modifier.fillMaxSize(),
                        cartState = cartUiStateValue.cart
                    )
                }
            }

//            if (prodcutUiStateValue.showVariantPanel) {
//                ModalBottomSheet(
//                    onDismissRequest = { productVM.onCloseVariantPanel() },
//                    sheetState = sheetState,
//                    containerColor = Color.White,
//                    windowInsets = WindowInsets(0),
//                    dragHandle = {
//                        Box(
//                            modifier = Modifier
//                                .padding(top = 12.dp, bottom = 8.dp)
//                                .width(40.dp)
//                                .height(4.dp)
//                                .clip(RoundedCornerShape(2.dp))
//                                .background(Color.LightGray)
//                        )
//                    }
//                ) {
//                    VariantSelectorPanel(
//                        state                = varientVM.varientState.collectAsState().value,
//                        onColorSelect        = varientVM::selectColor,
//                        onModelSelect        = varientVM::selectModel,
//                        onStorageSelect      = varientVM::selectStorage,
//                        onModifierQtyChange  = varientVM::updateModifierQuantity,
//                        onToggleModifierGroup =varientVM::toggleModifierGroup,
//                        onAddToCart = {
////                    variantViewModel.buildCartItem()
////                        ?.let { posViewModel.onAddToCart(it) }
//                        },
//                        onClose = { productVM.onCloseVariantPanel() }
//                    )
//                }
//            }

            BoundedBottomSheet(
                visible = prodcutUiStateValue.showVariantPanel,
                onDismiss = { productVM.onCloseVariantPanel() }
            ) {
                VariantSelectorPanel(
                    state = varientVM.varientState.collectAsState().value,
                    onColorSelect = varientVM::selectColor,
                    onModelSelect = varientVM::selectModel,
                    onStorageSelect = varientVM::selectStorage,
                    onModifierQtyChange = varientVM::updateModifierQuantity,
                    onToggleModifierGroup = varientVM::toggleModifierGroup,
                    onAddToCart = {
                        varientVM.buildCartItem()
                            ?.let { cartVM.onAddToCart(it) }
                        productVM.onCloseVariantPanel()
                    },
                    onClose = { productVM.onCloseVariantPanel() }
                )
            }

        }
    }
}
