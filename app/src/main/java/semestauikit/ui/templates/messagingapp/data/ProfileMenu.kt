package com.semestalabs.semestauikit.ui.templates.messagingapp.data

import androidx.annotation.DrawableRes
import com.dev.groomi.R


data class ProfileMenu(
    val title: String,
    val supportingText: String? = null,
    @DrawableRes val icon: Int
)


val generalMenu = listOf(
    ProfileMenu(
        title = "Photos, Videos and Files",
        supportingText = "1,234",
        icon = R.drawable.photo_library_24px
    ),
    ProfileMenu(
        title = "Notifications",
        supportingText = "Ring",
        icon = R.drawable.notifications_active_24px
    ),
    ProfileMenu(
        title = "Apperance",
        supportingText = "Light",
        icon = R.drawable.palette_24px
    ),
    ProfileMenu(
        title = "Lock Chat",
        supportingText = "Unlocked",
        icon = R.drawable.lock_24px
    ),
)

val crusialMenu  = listOf(
    ProfileMenu(
        title = "Clear Chat",
        supportingText = "",
        icon = R.drawable.chat_error_24px
    ),
    ProfileMenu(
        title = "Block & Report",
        supportingText = "",
        icon = R.drawable.person_alert_24px
    )
)
