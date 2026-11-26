package com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.semestalabs.semestauikit.ui.templates.shoppingapp.data.fashionProducts
import com.semestalabs.semestauikit.ui.templates.shoppingapp.data.promoBanners
import com.semestalabs.semestauikit.ui.templates.shoppingapp.navigation.ProductDetailScreenNav
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component.BannerSlider
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component.CategoryList
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component.ProductGridItem
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component.ProductListInRowContent
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component.SaleTitleSection
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component.SearchBox
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component.TitleSection
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.theme.SemestaShoppingAppTheme
import java.util.*


@Composable
fun HomeContent(
    modifier: Modifier = Modifier,
    navHostController: NavHostController
) {

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(bottom = 8.dp),
        modifier = modifier
    ) {
        item(span = { GridItemSpan(2) }) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = MaterialTheme.colorScheme.primary)
            ) {
                SearchBox {
                    // Open search page on clicked
                }
            }
        }

        item(span = { GridItemSpan(2) }) {
            CategoryList(
                modifier = Modifier
                    .padding(top = 20.dp, bottom = 8.dp)
            )
        }

        item(span = { GridItemSpan(2) }) {
            BannerSlider(
                bannerList = promoBanners,
                modifier = Modifier
                    .padding(vertical = 8.dp)
            )
        }

        item(span = { GridItemSpan(2) }) {
            SaleTitleSection(
                title = "Flash Sale",
                subtitle = "Ends in",
                timer = "03:24:04",
                actionLabel = "See More",
                modifier = Modifier.padding(
                        start = 16.dp, end = 16.dp, top = 8.dp
                    )
            )

        }

        item(span = { GridItemSpan(2) }) {
            ProductListInRowContent(productList = fashionProducts.take(5)) { id ->
                navHostController.navigate(
                    ProductDetailScreenNav(productId = id)
                )
            }
        }

        item(span = { GridItemSpan(2) }) {
            Column {
                TitleSection(
                    modifier = Modifier.padding(
                        start = 16.dp,
                        top = 8.dp,
                        end = 16.dp
                    ),
                    title = "Popular Products",
                    actionLabel = "See More".uppercase(Locale.getDefault())
                ) {

                }

                ProductListInRowContent(productList = fashionProducts.takeLast(5)) { id ->
                    navHostController.navigate(
                        ProductDetailScreenNav(productId = id)
                    )
                }


            }
        }

        item(span = { GridItemSpan(2) }) {
            TitleSection(
                title = "New Products",
                actionLabel = "See More".uppercase(),
                modifier = Modifier.padding(
                    start = 16.dp,
                    top = 8.dp,
                    end = 16.dp
                ),
            ) {

            }
        }

        itemsIndexed(fashionProducts) { index, product ->
            var startPadding = 0.dp
            var topPadding = 0.dp
            var endPadding = 0.dp
            var bottomPadding = 0.dp

            if (index == 0) {
                startPadding = 16.dp
                topPadding = 4.dp
                endPadding = 8.dp
                bottomPadding = 8.dp
            }else if (index == 1) {
                startPadding = 8.dp
                topPadding = 4.dp
                endPadding = 16.dp
                bottomPadding = 8.dp
            } else {
                if (index % 2 == 1) {
                    startPadding = 8.dp
                    topPadding = 8.dp
                    endPadding = 16.dp
                    bottomPadding = 8.dp
                } else if (index % 2 == 0) {
                    startPadding = 16.dp
                    topPadding = 8.dp
                    endPadding = 8.dp
                    bottomPadding = 8.dp
                }
            }


            ProductGridItem(
                modifier = Modifier.padding(
                    start = startPadding,
                    top = topPadding,
                    end = endPadding,
                    bottom = bottomPadding
                ),
                product = product
            ) {
                navHostController.navigate(
                    ProductDetailScreenNav(
                        productId = product.id
                        )
                )
            }
        }

    }
}



@PreviewLightDark
@Composable
private fun HomeContentPreview() {
    SemestaShoppingAppTheme {
        Surface {
            HomeContent(navHostController = rememberNavController())
        }
    }
}
