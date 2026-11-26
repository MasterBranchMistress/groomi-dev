package com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.templates.shoppingapp.data.Category
import com.semestalabs.semestauikit.ui.templates.shoppingapp.data.categories
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.theme.SemestaShoppingAppTheme


@Composable
fun CategoryItem(
    modifier: Modifier = Modifier,
    category: Category,
    onCategoryClicked: (Int) -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.clickable {
            onCategoryClicked(category.id)
        }
    ) {
        Image(
            painter = painterResource(category.image),
            contentDescription = "Category",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape)
        )
        Text(
            text = category.name,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Light,
            modifier = Modifier.padding(top = 6.dp)
        )
    }
}

@PreviewLightDark
@Composable
private fun CategoryItemPreview() {
    SemestaShoppingAppTheme {
        Surface {
            CategoryItem(
                category = categories[1]
            ) {

            }
        }
    }
}