package semestauikit.data

import androidx.annotation.DrawableRes

data class Option(
    val text: String,
    @DrawableRes val icon: Int? = null,
)