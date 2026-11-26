package com.semestalabs.semestauikit.ui.templates.recipesapp.data

import androidx.annotation.DrawableRes
import com.dev.groomi.R

data class NavDrawerItem(
    val id: Int,
    val title: String,
    @DrawableRes val selectedIcon: Int,
    @DrawableRes val unselectedIcon: Int,
)

val drawerRecipeMainMenu = listOf(
    NavDrawerItem(
        id = 1,
        title = "Home",
        unselectedIcon = R.drawable.home_24px,
        selectedIcon = R.drawable.home_filled_24px
    ),
    NavDrawerItem(
        id = 2,
        title = "Meal Plan",
        unselectedIcon = R.drawable.calendar_today_24px,
        selectedIcon = R.drawable.calendar_today_filled_24px
    ),
    NavDrawerItem(
        id = 3,
        title = "Bookmarks",
        unselectedIcon = R.drawable.bookmarks_24px,
        selectedIcon = R.drawable.bookmarks_filled_24px
    ),
    NavDrawerItem(
        id = 4,
        title = "Shopping List",
        unselectedIcon = R.drawable.shopping_basket_24px,
        selectedIcon = R.drawable.shopping_basket_filled_24px
    )
)


val drawerRecipeSettingMenu = listOf(
    NavDrawerItem(
        id = 5,
        title = "Language",
        unselectedIcon = R.drawable.translate_24px,
        selectedIcon = R.drawable.translate_24px
    ),
    NavDrawerItem(
        id = 6,
        title = "Apperance",
        unselectedIcon = R.drawable.palette_24px,
        selectedIcon = R.drawable.palette_filled_24px
    ),
    NavDrawerItem(
        id = 8,
        title = "Privacy Policy",
        unselectedIcon = R.drawable.policy_24px,
        selectedIcon = R.drawable.policy_filled_24px
    ),
    NavDrawerItem(
        id = 9,
        title = "Logout",
        unselectedIcon = R.drawable.logout_24px,
        selectedIcon = R.drawable.logout_24px
    ),
)