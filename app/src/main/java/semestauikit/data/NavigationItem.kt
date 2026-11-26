package semestauikit.data

import androidx.annotation.DrawableRes


data class NavigationItem(
    val title: String? = null,
    @DrawableRes val selectedIcon: Int,
    @DrawableRes val unselectedIcon: Int,
)
