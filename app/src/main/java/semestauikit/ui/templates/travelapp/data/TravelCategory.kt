package com.semestalabs.semestauikit.ui.templates.travelapp.data

import androidx.annotation.DrawableRes
import com.dev.groomi.R


data class TravelCategory(
    val id: Int,
    @DrawableRes val icon: Int,
    val name: String
)

val travelCategories = listOf(
    TravelCategory(
        id = 1,
        icon = R.drawable.hiking_filled_24px,
        name = "Adventure"
    ),
    TravelCategory(
        id = 2,
        icon = R.drawable.forest_filled_24px,
        name = "Wildlife"
    ),
    TravelCategory(
        id = 3,
        icon = R.drawable.location_city_filled_24px,
        name = "City"
    ),
    TravelCategory(
        id = 4,
        icon = R.drawable.local_dining_filled_24px,
        name = "Culinary"
    ),
    TravelCategory(
        id = 5,
        icon = R.drawable.spa_filled_24px,
        name = "Wellness"
    ),
    TravelCategory(
        id = 6,
        icon = R.drawable.scuba_diving_filled_24px,
        name = "Diving"
    ),
)