package com.semestalabs.semestauikit.ui.templates.shoppingapp.data

import androidx.annotation.DrawableRes
import com.dev.groomi.R

data class SettingsMenuItem(
    val id: Int,
    val title: String,
    val subtitle: String,
    @DrawableRes val icon: Int,
)

val accountSettingsMenu = listOf(
    SettingsMenuItem(
        id = 1,
        title = "Address Book",
        subtitle = "Manage delivery addresses",
        icon = R.drawable.house_24px,
    ),
    SettingsMenuItem(
        id = 2,
        title = "Payment Methods",
        subtitle = "Add or remove payment options",
        icon = R.drawable.credit_card_24px,
    ),
    SettingsMenuItem(
        id = 3,
        title = "Change Password",
        subtitle = "Secure account by updating password",
        icon = R.drawable.password_24px,
    ),
    SettingsMenuItem(
        id = 4,
        title = "Notification Preferences",
        subtitle = "Manage email and push notifications",
        icon = R.drawable.edit_notifications_24px,
    ),
    SettingsMenuItem(
        id = 5,
        title = "Language Preferences",
        subtitle = "Choose your preferred language",
        icon = R.drawable.translate_24px,
    ),
)

val supportsMenu = listOf(
    SettingsMenuItem(
        id = 6,
        title = "Help & Support",
        subtitle = "Get assistance with your account or orders",
        icon = R.drawable.support_agent_24px,
    ),
    SettingsMenuItem(
        id = 7,
        title = "Privacy Settings",
        subtitle = "Control your data and privacy settings",
        icon = R.drawable.policy_24px
    ),
    SettingsMenuItem(
        id = 8,
        title = "Terms of Service",
        subtitle = "Learn more about our terms and conditions",
        icon = R.drawable.gavel_24px
    )
)

val logoutMenu = SettingsMenuItem(
        id = 10,
        title = "Logout",
        subtitle = "Sign out of your account",
        icon = R.drawable.logout_24px,
    )
