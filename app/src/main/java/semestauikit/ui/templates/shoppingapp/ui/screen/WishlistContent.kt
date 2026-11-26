package com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.screen

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.shoppingapp.data.fashionProducts
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component.ProductListItem
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component.TitleWithIconSection
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.theme.SemestaShoppingAppTheme


@Composable
fun WishlistContent(
    modifier: Modifier = Modifier,
    navHostController: NavHostController
) {

    LazyColumn(
        contentPadding = PaddingValues(bottom = 8.dp),
        modifier = modifier
    ) {

        item {
            TitleWithIconSection(
                title = "8 Products",
                actionIcon = R.drawable.grid_view_24px,
                modifier = Modifier.padding(vertical = 0.dp, horizontal = 16.dp)
            )
        }

        items(fashionProducts.take(8)) { product ->
            ProductListItem(
                product = product,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            ) {

            }
        }
    }
}


@PreviewLightDark
@Composable
private fun WishlistContentPreview() {
    SemestaShoppingAppTheme {
        Surface {
            WishlistContent(navHostController = rememberNavController())
        }
    }
}