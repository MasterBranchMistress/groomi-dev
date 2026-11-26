package com.semestalabs.semestauikit.ui.templates.travelapp.data

import androidx.annotation.DrawableRes
import com.dev.groomi.R


data class AccountMenu(
    val id: Int,
    val title: String,
    val supportingText: String,
    @DrawableRes val icon: Int
)


val accountMenus = listOf(
    AccountMenu(
        id = 1,
        title = "Personal Information",
        supportingText = "Edit your name, photo, and contact information",
        icon = R.drawable.account_circle_24px
    ),
    AccountMenu(
        id = 2,
        title = "Reviews",
        supportingText = "Write and manage your tour reviews",
        icon = R.drawable.mode_comment_24px
    ),
    AccountMenu(
        id = 3,
        title = "Payment Methods",
        supportingText = "Add or remove your credit and debit cards",
        icon = R.drawable.credit_card_24px
    ),
    AccountMenu(
        id = 4,
        title = "Notification Preferences",
        supportingText = "Manage how you receive alerts and updates",
        icon = R.drawable.edit_notifications_24px
    ),
    AccountMenu(
        id = 5,
        title = "Language & Currency",
        supportingText = "Set your preferred language and currency",
        icon = R.drawable.language_24px
    ),
    AccountMenu(
        id = 6,
        title = "Help & Support",
        supportingText = "FAQs and contact support for assistance",
        icon = R.drawable.support_agent_24px
    ),
    AccountMenu(
        id = 7,
        title = "Privacy Settings",
        supportingText = "Control your data and app permissions",
        icon = R.drawable.security_24px
    ),
    AccountMenu(
        id = 8,
        title = "Logout",
        supportingText = "Sign out of your account",
        icon = R.drawable.logout_24px
    ),
)
