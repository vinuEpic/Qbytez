import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.qbytezproduct.R
import com.example.qbytezproduct.presentation.items.CustomText
import com.example.qbytezproduct.ui.theme.checkOutBg
import com.example.qbytezproduct.ui.theme.white
import com.qbytez.pos.domain.model.Cart

@Composable
fun CheckoutPanel(
    onCheckout: () -> Unit,
    modifier: Modifier = Modifier,
    cartState: Cart
) {
    Column(
        modifier = modifier
            .fillMaxHeight()
            .fillMaxWidth()
            .background(Color.White)
            .padding(8.dp),

        ) {

        CategoryGrid(modifier = Modifier.weight(1f))



        Button(
            onClick = onCheckout,
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = checkOutBg)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_coin),
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Checkout",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        painter = painterResource(id = R.drawable.ic_arrow),
                        contentDescription = null,
                        modifier = Modifier.size(14.dp)
                    )
                }

                CustomText(
                    text = "AED ${String.format("%.2f", cartState.total)}",
                    color = white,
                    fontWeight = FontWeight.SemiBold,
                    lineHeight = 14.sp
                )

            }
        }
    }
}


@Composable
fun CategoryGrid(
    modifier: Modifier = Modifier
) {
    val categoryColors = listOf(
        Color(0xFF9E9E9E),
        Color(0xFFFF9800),
        Color(0xFF00BCD4),
        Color(0xFF7C9FE8),
        Color(0xFFE53935),
        Color(0xFF4CAF50),
        Color(0xFFE53935),
        Color(0xFFE040FB),
        Color(0xFF1DE9B6),
        Color(0xFF9C27B0),
        Color(0xFF1DE9B6),
        Color(0xFF673AB7),
    )

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier
    ) {
        items(categoryColors) { color ->
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(color = color)
                    .clickable { }
            )
        }
    }
}
