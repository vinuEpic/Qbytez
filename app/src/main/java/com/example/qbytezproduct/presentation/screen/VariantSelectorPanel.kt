import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.qbytezproduct.R
import com.example.qbytezproduct.domain.model.ColorOption
import com.example.qbytezproduct.domain.model.ModelOption
import com.example.qbytezproduct.domain.model.ModifierGroup
import com.example.qbytezproduct.domain.model.ModifierItem
import com.example.qbytezproduct.domain.model.StorageOption
import com.example.qbytezproduct.presentation.items.CustomText
import com.example.qbytezproduct.ui.theme.bgGrey
import com.example.qbytezproduct.ui.theme.black
import com.example.qbytezproduct.ui.theme.blueText
import com.example.qbytezproduct.ui.theme.borderBlueShade
import com.example.qbytezproduct.ui.theme.borderGrey
import com.example.qbytezproduct.ui.theme.textBlue
import com.example.qbytezproduct.ui.theme.white

@Composable
fun VariantSelectorPanel(
    state: VariantUiState,
    onColorSelect: (ColorOption) -> Unit,
    onModelSelect: (ModelOption) -> Unit,
    onStorageSelect: (StorageOption) -> Unit,
    onModifierQtyChange: (String, Int) -> Unit,
    onToggleModifierGroup: (String) -> Unit,
    onAddToCart: () -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    val product = state.product ?: return

    Surface(
        modifier = modifier.fillMaxSize(),
        color = Color.White,
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
        ) {
            Column(
                modifier = Modifier
                    .width(160.dp)
                    .fillMaxHeight()
                    .padding(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                AsyncImage(
                    model = state.mainImageUrl,
                    contentDescription = product.name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.FillHeight
                )
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(product.variants?.colors ?: emptyList()) { color ->
                        AsyncImage(
                            model = color.imageUrl,
                            contentDescription = color.name,
                            modifier = Modifier
                                .size(36.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .border(
                                    width = if (state.selectedColor?.id == color.id) 2.dp else 0.dp,
                                    color = if (state.selectedColor?.id == color.id) blueText else Color.Transparent,
                                    shape = RoundedCornerShape(6.dp)
                                )
                                .clickable { onColorSelect(color) },
                            contentScale = ContentScale.Crop
                        )
                    }
                }
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        CustomText(
                            text = product.name,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                        )
                        Text(
                            text = "AED ${String.format("%.2f", state.currentPrice)}",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = textBlue
                        )
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = onAddToCart,
                            shape = RoundedCornerShape(8.dp),
                            border = BorderStroke(1.dp, Color.Black),
                            colors = ButtonDefaults.buttonColors(containerColor = white)
                        ) {
                            CustomText(
                                text = "Add To Cart",
                                fontSize = 13.sp,
                                color = black,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        IconButton(onClick = onClose) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_close),
                                contentDescription = "Close",
                            )
                        }
                    }
                }
                product.variants?.colors?.let { colors ->
                    VariantSection(title = "Choose Color") {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            items(colors) { color ->
                                ColorOptionItem(
                                    color = color,
                                    isSelected = state.selectedColor?.id == color.id,
                                    onClick = { onColorSelect(color) }
                                )
                            }
                        }
                    }
                }

                product.variants?.models?.let { models ->
                    VariantSection(title = "Choose Model") {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(models) { model ->
                                ModelOptionItem(
                                    model = model,
                                    isSelected = state.selectedModel?.id == model.id,
                                    onClick = { onModelSelect(model) }
                                )
                            }
                        }
                    }
                }

                product.variants?.storages?.let { storages ->
                    VariantSection(title = "Choose Storage") {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(storages) { storage ->
                                StorageOptionItem(
                                    storage = storage,
                                    isSelected = state.selectedStorage?.id == storage.id,
                                    onClick = { onStorageSelect(storage) }
                                )
                            }
                        }
                    }
                }

                product.variants?.modifiers?.let { groups ->
                    groups.forEach { group ->
                        ModifierGroupSection(
                            group = group,
                            quantities = state.modifierQuantities,
                            isExpanded = group.id in state.expandedModifierGroups,
                            onToggle = { onToggleModifierGroup(group.id) },
                            onQtyChange = onModifierQtyChange
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun VariantSection(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        CustomText(
            text = title,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
        )
        content()
    }
}

@Composable
private fun ColorOptionItem(
    color: ColorOption,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }
    ) {
        Box(
            modifier = Modifier
                .size(52.dp)
                .clip(RoundedCornerShape(8.dp))
                .border(
                    width = if (isSelected) 1.5.dp else 1.dp,
                    color = if (isSelected) borderBlueShade else borderGrey,
                    shape = RoundedCornerShape(8.dp)
                )
        ) {
            AsyncImage(
                model = color.imageUrl,
                contentDescription = color.name,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = color.name.split(" ").first(),
            fontSize = 9.sp,
            color = if (isSelected) borderBlueShade else borderGrey,
        )
        Text(
            text = color.name.split(" ").drop(1).joinToString(" "),
            fontSize = 9.sp,
            color = if (isSelected) borderBlueShade else borderGrey,
        )
    }
}

@Composable
private fun ModelOptionItem(
    model: ModelOption,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(
            width = if (isSelected) 1.5.dp else 1.dp,
            color = if (isSelected) borderBlueShade else borderGrey,
        ),
        color = Color.White
    ) {
        Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
            CustomText(
                text = model.name,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                lineHeight = 15.sp
            )
            CustomText(
                text = model.displayInfo,
                fontSize = 10.sp,
                color = black,
                lineHeight = 14.sp

            )
        }
    }
}

@Composable
private fun StorageOptionItem(
    storage: StorageOption,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(
            width = if (isSelected) 1.5.dp else 1.dp,
            color = if (isSelected) borderBlueShade else borderGrey,
        ),
        color = Color.White,
        modifier = Modifier.defaultMinSize(minWidth = 72.dp)
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            CustomText(
                text = storage.label,
                fontSize = 13.sp,
                lineHeight = 14.sp,
                fontWeight = FontWeight.Medium,
            )
        }
    }
}

@Composable
private fun ModifierGroupSection(
    group: ModifierGroup,
    quantities: Map<String, Int>,
    isExpanded: Boolean,
    onToggle: () -> Unit,
    onQtyChange: (String, Int) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Surface(
            onClick = onToggle,
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(1.dp, bgGrey),
            color = Color.White
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = group.name, fontSize = 13.sp, color = black)
                Icon(
                    painter = painterResource(id = R.drawable.ic_expand),
                    contentDescription = null,
                    tint = black
                )
            }
        }

        if (isExpanded) {
            val chunked = group.items.chunked(2)
            chunked.forEach { rowItems ->
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    rowItems.forEach { item ->
                        ModifierItemRow(
                            item = item,
                            quantity = quantities[item.id] ?: 0,
                            onQtyChange = { delta -> onQtyChange(item.id, delta) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    if (rowItems.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
private fun ModifierItemRow(
    item: ModifierItem,
    quantity: Int,
    onQtyChange: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, bgGrey),
        color = Color.White,
        modifier = modifier
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(item.name, fontSize = 12.sp, fontWeight = FontWeight.Medium, color = black)
                Text(
                    "AED ${String.format("%.2f", item.price)}",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { onQtyChange(-1) }, modifier = Modifier.size(24.dp)) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_minus),
                        contentDescription = null,
                        modifier = Modifier.size(14.dp),
                        tint = black
                    )
                }
                CustomText(
                    text = quantity.toString(),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
                IconButton(onClick = { onQtyChange(1) }, modifier = Modifier.size(24.dp)) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_add),
                        contentDescription = null,
                        modifier = Modifier.size(14.dp),
                        tint = black
                    )
                }
            }
        }
    }
}
