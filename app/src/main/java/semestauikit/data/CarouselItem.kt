package semestauikit.data

import androidx.annotation.DrawableRes

data class CarouselItem(
    val id: Int,
    @DrawableRes val image: Int,
    val contentDescription: String
)
