package com.semestalabs.semestauikit.ui.templates.newsapp.data

import androidx.annotation.DrawableRes
import com.dev.groomi.R

data class TabItem(
    val title: String? = null,
    @DrawableRes val selectedIcon: Int,
    @DrawableRes val unselectedIcon: Int,
)


val tabItems = listOf(
    TabItem(
        unselectedIcon = R.drawable.home_24px,
        selectedIcon = R.drawable.home_filled_24px
    ),
    TabItem(
        unselectedIcon = R.drawable.explore_24px,
        selectedIcon = R.drawable.explore_filled_24px
    ),
    TabItem(
        unselectedIcon = R.drawable.bookmark_24px,
        selectedIcon = R.drawable.bookmark_filled_24px
    ),
    TabItem(
        unselectedIcon = R.drawable.account_circle_24px,
        selectedIcon = R.drawable.account_circle_filled_24px
    )
)

