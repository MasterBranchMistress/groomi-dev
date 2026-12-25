package com.dev.groomi.user.menu

import androidx.annotation.DrawableRes
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.dev.groomi.R


data class MenuSetting(
    val id: MenuSettingId,
    val title: String,
    val supportingText: String? = null,
    @DrawableRes val icon: Int
)

val accountMenu = listOf(
    MenuSetting(
        id = MenuSettingId.PERSONAL_INFORMATION,
        title = "Personal Information",
        supportingText = "",
        icon = R.drawable.person_24px
    ),
    MenuSetting(
        id = MenuSettingId.BUSINESS_SETTINGS,
        title = "Business Settings",
        supportingText = "",
        icon = R.drawable.work_24px
    ),


    MenuSetting(
        id = MenuSettingId.PASSWORD_SECURITY,
        title = "Password & Security",
        supportingText = "",
        icon = R.drawable.security_24px
    ),
    MenuSetting(
        id = MenuSettingId.NOTIFICATIONS,
        title = "Notifications Preferences",
        supportingText = "",
        icon = R.drawable.notifications_24px
    )
)

val applicationMenu = listOf(
//    MenuSetting(
//        id = MenuSettingId.LANGUAGE,
//        title = "Language",
//        supportingText = "English",
//        icon = R.drawable.language_24px
//    ),
    MenuSetting(
        id = MenuSettingId.APPEARANCE,
        title = "Appearance",
        supportingText = "Light",
        icon = R.drawable.palette_24px
    ),
//    MenuSetting(
//        id = MenuSettingId.DOWNLOAD_OPTIONS,
//        title = "Download Options",
//        supportingText = "Wifi Only",
//        icon = R.drawable.download_24px
//    ),
)

val othersMenu = listOf(
    MenuSetting(
        id = MenuSettingId.FAQ,
        title = "Frequently Asked Questions",
        supportingText = "",
        icon = R.drawable.help_24px
    ),
    MenuSetting(
        id = MenuSettingId.CONTACT_SUPPORT,
        title = "Contact Support",
        supportingText = "",
        icon = R.drawable.support_agent_24px
    ),
    MenuSetting(
        id = MenuSettingId.TERMS_OF_SERVICE,
        title = "Term of Services",
        supportingText = "",
        icon = R.drawable.history_edu_24px
    ),
)

