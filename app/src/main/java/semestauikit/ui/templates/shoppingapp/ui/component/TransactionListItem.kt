package com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.templates.shoppingapp.data.Transaction
import com.semestalabs.semestauikit.ui.templates.shoppingapp.data.transactionHistory
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.theme.SemestaShoppingAppTheme


@Composable
fun TransactionListItem(
    modifier: Modifier = Modifier,
    transaction: Transaction,
    onTransactionItemClicked: (Int) -> Unit
) {
    OutlinedCard(
        modifier = modifier.padding(vertical = 8.dp),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)
        ),
        onClick = {
            onTransactionItemClicked(transaction.id)
        }
    ) {
        Column {
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Image(
                    painter = painterResource(transaction.items[0].image),
                    contentDescription = "Product Image",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(56.dp)
                        .clip(RoundedCornerShape(8.dp))
                )

                Column(
                    modifier = Modifier
                        .weight(1f)
                ) {
                    Text(
                        text = "Wed, 12 Oct 2023",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Light,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        color = MaterialTheme.colorScheme.onSurface,
                    )

                    Text(
                        text = transaction.items[0].name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Normal,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )

                    val totalItems = transaction.items.size
                    if (totalItems > 1) {
                        val totalMoreItem = totalItems - 1
                        val itemText = if (totalMoreItem == 1) "item" else "items"
                        Text(
                            text = "+$totalMoreItem more $itemText",
                            style = MaterialTheme.typography.labelMedium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            color = MaterialTheme.colorScheme.primaryContainer,
                        )
                    }

                }
            }
        }

        HorizontalDivider()

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "Total Amount:",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Normal,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "$${transaction.totalAmount}",
                    style = MaterialTheme.typography.titleMedium,
                )
            }


            val statusBackgroundColor = when (transaction.status) {
                "Order Completed" -> Color(0XFFE2FAE8)
                "Order in Delivery" -> Color(0XFFF7E9FD)
                "Cancelled" -> Color(0XFFF9E3E3)
                else -> Color(0XFFF9E3E3)
            }

            val statusLabelColor = when (transaction.status) {
                "Order Completed" -> Color(0XFF31623D)
                "Order in Delivery" -> Color(0XFF924B9A)
                "Cancelled" -> Color(0XFF882423)
                else -> Color(0XFFF9E3E3)
            }

            Text(
                text = transaction.status,
                style = MaterialTheme.typography.labelMedium,
                color = statusLabelColor,
                modifier = Modifier
                    .background(
                        color = statusBackgroundColor,
                        shape = RoundedCornerShape(8.dp)
                    )
                    .padding(horizontal = 8.dp, vertical = 6.dp)
            )

        }
    }
}


@PreviewLightDark
@Composable
private fun TransactionListItemPreview() {
    SemestaShoppingAppTheme {
        Surface() {
            TransactionListItem(
                transaction = transactionHistory[0]
            ) {

            }
        }
    }
}