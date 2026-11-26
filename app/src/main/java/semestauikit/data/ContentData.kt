package semestauikit.data

import androidx.annotation.DrawableRes


data class ContentData(
    @DrawableRes val image: Int,
    val title: String,
    val subtitle: String,
)
