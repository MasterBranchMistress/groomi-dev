package com.semestalabs.semestauikit.ui.main.data

import androidx.annotation.DrawableRes
import com.dev.groomi.R


data class TabItem(
    val title: String? = null,
    @DrawableRes val selectedIcon: Int,
    @DrawableRes val unselectedIcon: Int,
)

val homeTabItems = listOf(
    TabItem(
        title = "Components",
        selectedIcon = R.drawable.view_object_track_filled_24px,
        unselectedIcon = R.drawable.view_object_track_24px
    ),
    TabItem(
        title = "Pages",
        selectedIcon = R.drawable.note_stack_filled_24px,
        unselectedIcon = R.drawable.note_stack_24px
    ),
    TabItem(
        title = "Templates",
        selectedIcon = R.drawable.web_stories_filled_24px,
        unselectedIcon = R.drawable.web_stories_24px
    )
)