package com.semestalabs.semestauikit.ui.templates.shoppingapp.data

import androidx.annotation.DrawableRes
import com.dev.groomi.R

data class PromoBanner(
    val id: Int,
    val title: String,
    val subtitle: String,
    val callToAction: String,
    @DrawableRes val image: Int
)

val promoBanners = listOf(
    PromoBanner(
        id = 1,
        title = "New Arrivals",
        subtitle = "Trendy Styles for 2025",
        callToAction = "Explore",
        image = R.drawable.sample_image_01_banner_fashion
    ),
    PromoBanner(
        id = 2,
        title = "Limited Time Offer",
        subtitle = "Buy 2 Get 1 Free on T-Shirts",
        callToAction = "Buy Now",
        image = R.drawable.sample_image_02_banner_fashion
    ),
    PromoBanner(
        id = 3,
        title = "End of Season Sale!",
        subtitle = "Up to 50% OFF on all categories",
        callToAction = "Grab Now",
        image = R.drawable.sample_image_03_banner_fashion
    ),
    PromoBanner(
        id = 4,
        title = "Weekend Flash Sale",
        subtitle = "Extra 20% OFF on Bags & Accessories",
        callToAction = "Shop Now",
        image = R.drawable.sample_image_04_banner_fashion
    )
)
