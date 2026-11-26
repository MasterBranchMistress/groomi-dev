package com.semestalabs.semestauikit.ui.templates.eduapp.data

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
        title = "Explore",
        unselectedIcon = R.drawable.explore_24px,
        selectedIcon = R.drawable.explore_filled_24px
    ),
    TabItem(
        title = "My Courses",
        unselectedIcon = R.drawable.play_circle_24px,
        selectedIcon = R.drawable.play_circle_filled_24px
    ),
    TabItem(
        title = "Account",
        unselectedIcon = R.drawable.person_24px,
        selectedIcon = R.drawable.person_24px
    )
)
