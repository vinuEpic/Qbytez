import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp


@Composable
fun StackedShades(modifier: Modifier = Modifier) {
    val shades = listOf(
        Color(0xFF007BFF),
        Color(0xFF0056B3),
        Color(0xFF004085)
    )

    Box(
        modifier = modifier
            .width(40.dp)
            .fillMaxHeight()
    ) {
        shades.forEachIndexed { index, color ->
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(fraction = 1f - ((index+1) * 0.25f))
                    .align(Alignment.CenterEnd)
                    .padding(start = 2.dp)
                    .background(
                        color = color,
                        shape = RoundedCornerShape(
                            topEnd = 15.dp,
                            bottomEnd = 15.dp
                        )
                    )
            )
        }
    }
}