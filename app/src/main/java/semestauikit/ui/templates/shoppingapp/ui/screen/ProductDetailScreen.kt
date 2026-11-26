package com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.semestalabs.semestauikit.ui.templates.shoppingapp.data.fashionProducts
import com.semestalabs.semestauikit.ui.templates.shoppingapp.data.userReviews
import com.semestalabs.semestauikit.ui.templates.shoppingapp.navigation.MyCartScreenNav
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component.ProductAppBar
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component.ProductBottomAppBar
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component.ProductImageSlider
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component.ProductTitleSection
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component.ProductVariantSection
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component.TitleSection
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component.UserReviewItem
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.theme.SemestaShoppingAppTheme


@Composable
fun ProductDetailScreen(
    navHostController: NavHostController,
    productId: Int
) {

    val product = fashionProducts.find { product -> product.id == productId } ?: fashionProducts[0]


    val imageList by remember {
        mutableStateOf(
            listOf(
                product.image,
                product.image,
                product.image,
                product.image
            )
        )
    }

    val colors = listOf("#DDEBB8", "#C3C9D3", "#E6C5DD")
    var selectedColor by remember { mutableStateOf(colors[0]) }

    val sizes = listOf("S", "M", "L")
    var selectedSize by remember { mutableStateOf(sizes[0]) }


    Scaffold(
        topBar = {
            ProductAppBar(navHostController = navHostController) {
                navHostController.navigate(MyCartScreenNav)
            }
        },
        bottomBar = {
            ProductBottomAppBar(
                primaryActionLabel = "Add to Cart",
                secondaryActionLabel = "Buy Now"
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.padding(innerPadding)
        ) {

            item {

                ProductImageSlider(
                    imageList = imageList,
                    modifier = Modifier.padding(top = 16.dp)
                )

            }
            
            item {
                ProductTitleSection(
                    product = product,
                    modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp)
                ) {

                }
            }

            item {
                ProductVariantSection(
                    modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp),
                    colors = colors,
                    selectedColor = selectedColor,
                    sizes = sizes,
                    selectedSize = selectedSize,
                    onColorSelected = { selectedColor = it },
                    onSizeSelected = { selectedSize = it }
                )
            }

            item {
                Column(
                    modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp)
                ) {
                    Text(
                        text = "Description:",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(text = product.description)
                }
            }

            item {
                TitleSection(
                    title = "User Reviews",
                    actionLabel = "See More",
                    modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp)
                )
            }

            items(userReviews) { userReview ->
                UserReviewItem(
                    userReview = userReview,
                    modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
                )
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun ProductDetailScreenPreview() {
    SemestaShoppingAppTheme {
        ProductDetailScreen(
            navHostController = rememberNavController(),
            productId = 1
        )

    }
}