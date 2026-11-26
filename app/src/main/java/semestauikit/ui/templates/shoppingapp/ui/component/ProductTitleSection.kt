package com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.shoppingapp.data.Product
import com.semestalabs.semestauikit.ui.templates.shoppingapp.data.fashionProducts
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.theme.SemestaShoppingAppTheme


@Composable
fun ProductTitleSection(
    modifier: Modifier = Modifier,
    product: Product,
    onFavoriteClick: () -> Unit = {}
) {

    Row(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = product.brand,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Light,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onSurface,
                )

                ProductRatingSection(
                    rating = product.rating,
                    totalRating = product.totalRating
                )
            }

            Text(
                text = product.name,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Normal,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                modifier = Modifier.padding(top = 6.dp),
                text = buildAnnotatedString {
                    withStyle(
                        style = SpanStyle(
                            color = if (product.specialPrice > 0) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant,
                            fontSize = MaterialTheme.typography.titleLarge.fontSize,
                            fontWeight = FontWeight.SemiBold
                        )
                    ) {
                        append(
                            "$${
                                if (product.specialPrice > 0) {
                                    product.specialPrice
                                } else {
                                    product.normalPrice
                                }
                            }"
                        )
                    }
                    if (product.specialPrice > 0) {
                        append(" ")
                        withStyle(
                            style = SpanStyle(
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontSize = MaterialTheme.typography.titleMedium.fontSize,
                                fontWeight = FontWeight.Normal,
                                textDecoration = TextDecoration.LineThrough
                            )
                        ) {
                            append("$${product.normalPrice}")
                        }
                    }

                }
            )
        }
        IconButton(
            onClick = {
                onFavoriteClick()
            }
        ) {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.favorite_24px),
                contentDescription = "Favorite"
            )
        }
    }
}

@PreviewLightDark
@Composable
private fun ProductTitleSectionPreview() {
    SemestaShoppingAppTheme {
        Surface() {
            ProductTitleSection(
                product = fashionProducts[0]
            ) {

            }
        }
    }
}
