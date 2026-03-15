package com.example.qbytezproduct.presentation.items

import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp

@Composable
fun CustomText(
    modifier: Modifier = Modifier,
    text: String,
    style: TextStyle = LocalTextStyle.current,
    fontSize: TextUnit = 12.sp,
    color: Color = Color.Black,
    fontWeight: FontWeight = FontWeight.Normal,
    maxLine: Int = 1,
    lineHeight : TextUnit = 12.sp,
) {
    Text(
        modifier = modifier,
        text = text,
        style = style,
        fontSize = fontSize,
        fontWeight = fontWeight,
        maxLines = maxLine,
        lineHeight = lineHeight,
        color = color,
    )
}