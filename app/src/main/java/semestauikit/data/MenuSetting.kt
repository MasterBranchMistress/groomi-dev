package semestauikit.data

import androidx.annotation.DrawableRes
import com.dev.groomi.R


data class MenuSetting(
    val title: String,
    val supportingText: String? = null,
    @DrawableRes val icon: Int
)


val accountMenu = listOf(
    MenuSetting(
        title = "Personal Information",
        supportingText = "",
        icon = R.drawable.person_24px
    ),
    MenuSetting(
        title = "Password & Security",
        supportingText = "",
        icon = R.drawable.security_24px
    ),
    MenuSetting(
        title = "Notifications Preferences",
        supportingText = "",
        icon = R.drawable.notifications_24px
    )
)

val applicationMenu = listOf(
    MenuSetting(
        title = "Language",
        supportingText = "English",
        icon = R.drawable.language_24px
    ),
    MenuSetting(
        title = "Apperance",
        supportingText = "Light",
        icon = R.drawable.palette_24px
    ),
    MenuSetting(
        title = "Download Options",
        supportingText = "Wifi Only",
        icon = R.drawable.download_24px
    ),
)

val othersMenu = listOf(
    MenuSetting(
        title = "Frequently Asked Questions",
        supportingText = "",
        icon = R.drawable.help_24px
    ),
    MenuSetting(
        title = "Contact Support",
        supportingText = "",
        icon = R.drawable.support_agent_24px
    ),
    MenuSetting(
        title = "Term of Services",
        supportingText = "",
        icon = R.drawable.history_edu_24px
    ),
)

