package com.semestalabs.semestauikit.ui.templates.travelapp.data

import androidx.annotation.DrawableRes
import com.dev.groomi.R

data class TabItem(
    val title: String? = null,
    @DrawableRes val selectedIcon: Int,
    @DrawableRes val unselectedIcon: Int,
)


val tabItems = listOf(
    TabItem(
        title = "Home",
        unselectedIcon = R.drawable.home_24px,
        selectedIcon = R.drawable.home_filled_24px
    ),
    TabItem(
        title = "Booking",
        unselectedIcon = R.drawable.library_books_24px,
        selectedIcon = R.drawable.library_books_filled_24px
    ),
    TabItem(
        title = "Wishlist",
        unselectedIcon = R.drawable.favorite_24px,
        selectedIcon = R.drawable.favorite_filled_24px
    ),
    TabItem(
        title = "Account",
        unselectedIcon = R.drawable.person_24px,
        selectedIcon = R.drawable.person_24px
    )
)
