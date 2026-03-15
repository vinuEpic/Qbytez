package com.example.qbytezproduct.presentation.items

import StackedShades
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.qbytezproduct.domain.model.Product
import com.example.qbytezproduct.ui.theme.bgGrey
import com.example.qbytezproduct.ui.theme.greenShade
import com.example.qbytezproduct.ui.theme.greenText
import com.example.qbytezproduct.ui.theme.white
import com.example.qbytezproduct.R
import androidx.compose.material3.Icon
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import com.example.qbytezproduct.ui.theme.blueShade
import com.example.qbytezproduct.ui.theme.blueText
import com.example.qbytezproduct.ui.theme.purpleShade
import com.example.qbytezproduct.ui.theme.purpleText
import com.example.qbytezproduct.ui.theme.textBlue

@Composable
fun ProductListItem(
    product: Product,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = white),
        modifier = Modifier
            .padding(horizontal = 8.dp)

    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onClick() }
                .height(IntrinsicSize.Min),
            verticalAlignment = Alignment.Top
        ) {
            AsyncImage(
                model = product.imageUrl,
                contentDescription = product.name,
                modifier = Modifier
                    .fillMaxWidth(fraction = 0.3f)
                    .fillMaxHeight()
                    .padding(all = 5.dp)
                    .clip(
                        RoundedCornerShape(
                            topStart = 8.dp,
                            bottomStart = 8.dp,
                            topEnd = 8.dp,
                            bottomEnd = 8.dp
                        )
                    )
                    .border(
                        width = 1.dp,
                        color = bgGrey,
                        shape = RoundedCornerShape(
                            topStart = 8.dp,
                            bottomStart = 8.dp,
                            topEnd = 8.dp,
                            bottomEnd = 8.dp
                        )
                    ),
                contentScale = ContentScale.Fit
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 5.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                CustomText(
                    text = product.name,
                    fontSize = 12.sp,
                    maxLine = 2,
                    fontWeight = FontWeight.SemiBold,
                )


                Column() {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = product.barcode,
                        fontSize = 10.sp,
                        color = bgGrey,
                        lineHeight = 12.sp,
                        modifier = Modifier.alpha(if (product.barcode.isNotEmpty()) 1f else 0f),
                    )
                    Spacer(modifier = Modifier.height(2.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .alpha(if (product.unit == "BOX") 1f else 0f),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Box(
                            modifier = Modifier
                                .padding(all = 2.dp)
                                .clip(RoundedCornerShape(15.dp))
                                .background(color = greenShade)
                                .weight(2f)
                                .padding(horizontal = 6.dp, vertical = 2.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    painter = painterResource(id = R.drawable.ic_deploye),
                                    contentDescription = "Package Icon",
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                CustomText(
                                    text = "1721",
                                    fontSize = 10.sp,
                                    color = greenText,
                                )
                            }
                        }

                        Box(
                            modifier = Modifier
                                .padding(all = 2.dp)
                                .clip(RoundedCornerShape(15.dp))
                                .background(color = purpleShade)
                                .weight(2f)
                                .padding(horizontal = 6.dp, vertical = 4.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CustomText(
                                text = "Unit: ${product.unit}",
                                fontSize = 10.sp,
                                color = purpleText,
                            )
                        }


                        Box(
                            modifier = Modifier
                                .padding(all = 2.dp)
                                .clip(RoundedCornerShape(15.dp))
                                .background(color = blueShade)
                                .weight(1f)
                                .padding(horizontal = 6.dp, vertical = 4.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CustomText(
                                text = "9432",
                                fontSize = 10.sp,
                                color = blueText,
                            )
                        }

                    }

                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 2.dp),
                    verticalAlignment = Alignment.Bottom

                ) {
                    Text(
                        text = buildAnnotatedString {
                            withStyle(style = SpanStyle(fontSize = 12.sp, color = textBlue)) {
                                append("AED ")
                            }

                            withStyle(
                                style = SpanStyle(
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = textBlue
                                )
                            ) {
                                append("${product.price}")
                            }
                        },
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = textBlue
                    )
                }
            }

            if (product.hasVariants) {
                StackedShades()
            }
        }
    }
}