package com.example.qbytezproduct.presentation.items
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.qbytezproduct.ui.theme.borderBlue

@Composable
fun DefaultItem(
    title: String,
    subTitle: String
) {

    val fontStyle = LocalTextStyle.current.copy(
        lineHeight = 12.sp,
        fontSize = 11.sp,
        fontWeight = FontWeight.Bold,
        platformStyle = PlatformTextStyle(
            includeFontPadding = false
        )
    )

    Box(
        modifier = Modifier.padding(all = 2.dp)
            .clip(RoundedCornerShape(20.dp))
            .border(1.dp, borderBlue, RoundedCornerShape(20.dp))
            .padding(horizontal = 18.dp, vertical = 4.dp),){
        Column() {
            Text(title, style = fontStyle)
            Text(subTitle, style = fontStyle)
        }
    }

}