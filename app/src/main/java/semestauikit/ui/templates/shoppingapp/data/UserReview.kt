package com.semestalabs.semestauikit.ui.templates.shoppingapp.data

import androidx.annotation.DrawableRes
import com.dev.groomi.R

data class UserReview(
    val id: Int,
    val name: String,
    val date: String,
    val rating: Float,
    val review: String,
    @DrawableRes val image: Int
)

val userReviews = listOf(
    UserReview(
        id = 1,
        name = "Alice Johnson",
        date = "2023-12-15",
        rating = 4.5f,
        review = "This product is amazing! The quality is top-notch, and it exceeded my expectations. Highly recommend it to everyone.",
        image = R.drawable.sample_user_profile_08
    ),
    UserReview(
        id = 2,
        name = "Mark Peterson",
        date = "2023-12-12",
        rating = 3.8f,
        review = "The product is decent, but it could use some improvements in terms of design. Overall, it gets the job done.",
        image = R.drawable.sample_user_profile_09
    ),
    UserReview(
        id = 3,
        name = "Sophia Lee",
        date = "2023-12-10",
        rating = 5.0f,
        review = "Absolutely love it! The quality, style, and comfort are perfect. Will definitely purchase again from this brand.",
        image = R.drawable.sample_user_profile_10
    )
)
