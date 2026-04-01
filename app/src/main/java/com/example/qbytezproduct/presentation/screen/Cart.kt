package com.example.qbytezproduct.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.qbytezproduct.R
import com.example.qbytezproduct.domain.model.HoldOrder
import com.example.qbytezproduct.presentation.items.DefaultItem
import com.example.qbytezproduct.presentation.screen.viewModel.HoldOrderUiState
import com.example.qbytezproduct.ui.theme.white
import kotlinx.coroutines.flow.StateFlow
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.qbytezproduct.presentation.items.CustomText
import com.example.qbytezproduct.ui.theme.black
import com.example.qbytezproduct.ui.theme.blueText
import com.example.qbytezproduct.ui.theme.goldDrk
import com.example.qbytezproduct.ui.theme.goldLite
import com.example.qbytezproduct.ui.theme.textBlue
import com.qbytez.pos.domain.model.Cart
import com.qbytez.pos.domain.model.CartItem

@Composable
fun CartScreen(
    holdUiState: StateFlow<HoldOrderUiState>,
    cart: Cart,
    onUpdateQuantity: (String, Int) -> Unit,
    onUpdateModifierQuantity: (String, String, Int) -> Unit,
    onRemoveItem: (String) -> Unit,
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = white),
        modifier = Modifier
            .padding(horizontal = 8.dp)
    )  {
        Column(modifier = Modifier.fillMaxSize()) {
            HoldOrdersSection(holdOrders = holdUiState.collectAsState().value.holdOrders)
            Box(modifier = Modifier.weight(1f)) {
                CartItems(cart, onUpdateQuantity,onUpdateModifierQuantity)
            }
            CartFooter(cart)
        }
    }

}

@Composable
fun CartItems(cart: Cart, onUpdateQuantity: (String, Int) -> Unit,onUpdateModifierQuantity: (String, String, Int) -> Unit) {
    LazyColumn(contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)) {
        if(cart.items.isNotEmpty()) {
            item {
                CustomText(
                    text = stringResource(id = R.string.items_added),
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                )
            }
        } else {
            item {
                CustomText(
                    text = stringResource(id = R.string.no_item),
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                )
            }
        }
        items(cart.items, key = { it.id }) { item ->
            CartItemRow(
                item = item,
                onIncrement = { onUpdateQuantity(item.id, item.quantity + 1) },
                onDecrement = { onUpdateQuantity(item.id, item.quantity - 1) },
                onUpdateModifierQuantity = { modifierId, newQty ->
                    onUpdateModifierQuantity(item.id, modifierId, newQty)
                }
            )
        }

    }
}

@Composable
private fun HoldOrdersSection(holdOrders: List<HoldOrder>?) {
    Column(
        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.Start,
    ) {
        CustomText(
            text = stringResource(id = R.string.hold_orders),
            fontWeight = FontWeight.SemiBold,
        )
        Spacer(modifier = Modifier.height(6.dp))
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            items(holdOrders?.size ?: 0) { order ->
                DefaultItem(
                    title = holdOrders!![order].id,
                    subTitle = holdOrders[order].total.toString()
                )
            }
        }
    }

}

@Composable
private fun CartItemRow(
    item: CartItem,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    onUpdateModifierQuantity: (String, Int) -> Unit
) {
    Card(colors = CardDefaults.cardColors(containerColor = white),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp))  {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                AsyncImage(
                    model = item.product.imageUrl,
                    contentDescription = item.product.name,
                    modifier = Modifier
                        .size(36.dp)
                        .clip(RoundedCornerShape(4.dp)),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.width(8.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = item.product.name,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = black,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = buildAnnotatedString {
                            withStyle(style = SpanStyle(fontSize = 12.sp, color = textBlue)) {
                                append("AED ")
                            }

                            withStyle(
                                style = SpanStyle(
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = textBlue
                                )
                            ) {
                                append("${String.format("%.2f", item.unitPrice)}")
                            }
                        },
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = black
                    )

                }
                QuantityControl(
                    quantity = item.quantity,
                    onIncrement = onIncrement,
                    onDecrement = onDecrement
                )
            }

            if (item.selectedModifiers.isNotEmpty()) {
                Spacer(modifier = Modifier.height(4.dp))
                item.selectedModifiers.forEach { mod ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 44.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {

                        Row(
                            modifier = Modifier.weight(1f),
                            verticalAlignment = Alignment.CenterVertically,
                            ) {
                            Text(
//                                modifier = Modifier.weight(1f),
                                text = mod.name,
                                fontSize = 10.sp,
                                color = black,
                                lineHeight = 12.sp,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                                fontWeight = FontWeight.Medium
                            )
                            Spacer(modifier = Modifier.width(1.dp))
                            CustomText(
                                text = "${mod.price.toInt()}.00",
                                fontSize = 10.sp,
                                color = black,
                                fontWeight = FontWeight.Bold
                            )
//                            Spacer(modifier = Modifier.width(8.dp))

                        }
                        Spacer(modifier = Modifier.width(1.dp))
                        SmallQuantityControl(
                            quantity = mod.quantity,
                            onIncrement = { onUpdateModifierQuantity(mod.id, mod.quantity + 1) },
                            onDecrement = {
//                                    if (mod.quantity > 1) onUpdateModifierQuantity(mod.id, mod.quantity - 1)
                                onUpdateModifierQuantity(mod.id, mod.quantity - 1)
                            })
                    }
                }
            }
        }
    }
}

@Composable
fun QuantityControl(
    quantity: Int,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
    ) {
        Box(modifier = Modifier.background(color = Color.Cyan.copy(alpha = 0.1f),shape = CircleShape)) {
            IconButton(
                onClick = onDecrement, modifier = Modifier
                    .size(24.dp)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_minus),
                    contentDescription = "Decrease",
                    modifier = Modifier.size(14.dp),
                )
            }
        }
        Text(
            text = quantity.toString(),
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 4.dp)
        )
        Box(modifier = Modifier.background(color = Color.Cyan.copy(alpha = 0.1f),shape = CircleShape)) {
            IconButton(
                onClick = onIncrement, modifier = Modifier
                    .size(24.dp)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_add),
                    contentDescription = "Increase",
                    modifier = Modifier.size(14.dp),
                )
            }
        }
    }
}

@Composable
private fun SmallQuantityControl(quantity: Int, onIncrement: () -> Unit, onDecrement: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(modifier = Modifier
            .size(18.dp)
            .background(color = Color.LightGray.copy(alpha = 0.1f), shape = CircleShape)
            .clickable { onDecrement() },
            contentAlignment = Alignment.Center) {
            CustomText(
                text = "-", fontSize = 11.sp, color = black, modifier = Modifier
                    .clickable { onDecrement() })
        }
        Text(" $quantity ", fontSize = 11.sp, fontWeight = FontWeight.Bold)

        Box(modifier = Modifier
            .size(18.dp)
            .background(color = Color.LightGray.copy(alpha = 0.1f), shape = CircleShape)
            .clickable { onDecrement() },
            contentAlignment = Alignment.Center) {
            CustomText(
                text = "+", fontSize = 11.sp, color = black, modifier = Modifier
                    .clickable { onIncrement() })
        }
    }
}

@Composable
private fun CartFooter(cart: Cart) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                brush = Brush.horizontalGradient(
                    colors = listOf(goldDrk, goldLite)
                )
            )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Quantity: ${String.format("%.2f", cart.totalQuantity.toDouble())}",
                fontSize = 11.sp,
                color = black,
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Start
            )
            Text(
                text = "Discount: 0%",
                fontSize = 11.sp,
                color = black,
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center
            )
            Text(
                text = "Tax: 0.00",
                fontSize = 11.sp,
                color = black,
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.End
            )
        }
    }
}
