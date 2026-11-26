package com.semestalabs.semestauikit.ui.templates.newsapp.data

import androidx.annotation.DrawableRes
import com.dev.groomi.R


data class AccountMenu(
    val title: String,
    val supportingText: String? = null,
    @DrawableRes val icon: Int
)


val generalMenu = listOf(
    AccountMenu(
        title = "Subcriptions",
        supportingText = "Premium",
        icon = R.drawable.paid_24px
    ),
    AccountMenu(
        title = "Language",
        supportingText = "English",
        icon = R.drawable.translate_24px
    ),
    AccountMenu(
        title = "Notifications",
        supportingText = "News and Comment",
        icon = R.drawable.notifications_24px
    ),
    AccountMenu(
        title = "Apperance",
        supportingText = "Light",
        icon = R.drawable.palette_24px
    ),
)


val supportMenu = listOf(
    AccountMenu(
        title = "Report an Issue",
        icon = R.drawable.flag_24px
    ),
    AccountMenu(
        title = "FAQ",
        icon = R.drawable.help_24px
    ),
    AccountMenu(
        title = "Privacy Policy",
        icon = R.drawable.policy_24px
    ),
    AccountMenu(
        title = "Logout",
        icon = R.drawable.logout_24px
    )
)

