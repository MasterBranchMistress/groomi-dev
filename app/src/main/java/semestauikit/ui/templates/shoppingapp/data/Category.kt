package com.semestalabs.semestauikit.ui.templates.shoppingapp.data

import androidx.annotation.DrawableRes
import com.dev.groomi.R

data class Category(
    val id: Int,
    val name: String,
    @DrawableRes val image: Int,
)

val categories = listOf(
    Category(
        id = 1,
        name = "Women",
        image = R.drawable.sample_image_women_fashion
    ),
    Category(
        id = 2,
        name = "Men",
        image = R.drawable.sample_image_men_fashion
    ),
    Category(
        id = 3,
        name = "Teens",
        image = R.drawable.sample_image_teen_fashion
    ),
    Category(
        id = 4,
        name = "Kids",
        image = R.drawable.sample_image_kids_fashion
    ),
    Category(
        id = 5,
        name = "Baby",
        image = R.drawable.sample_image_baby_fashion
    ),
)