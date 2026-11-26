package com.semestalabs.semestauikit.ui.templates.travelapp.data

import androidx.annotation.DrawableRes
import com.dev.groomi.R

data class TourReview(
    val reviewId: Int,
    val tourName: String,
    val userName: String,
    @DrawableRes val userAvatar: Int,
    val rating: String,
    val reviewDate: String,
    val comment: String
)


val reviewList = listOf(
    TourReview(
        reviewId = 1,
        tourName = "Sunny Beach Escape",
        userName = "Jessica Moane",
        userAvatar = R.drawable.sample_user_profile_03,
        rating = "4.5",
        reviewDate = "May 6, 2025",
        comment = "Absolutely loved the vibe at Kuta Beach! Everything was well-organized and relaxing. Would definitely book again."
    ),
    TourReview(
        reviewId = 2,
        tourName = "Tropical Adventure Trek",
        userName = "Daniel Rirchard",
        userAvatar = R.drawable.sample_user_profile_07,
        rating = "4.0",
        reviewDate = "June 23, 2025",
        comment = "Challenging but rewarding! The sunrise hike on Mount Batur was unforgettable. Could use better snacks though."
    ),
    TourReview(
        reviewId = 3,
        tourName = "Cultural Journey Bali",
        userName = "Alicia Key",
        userAvatar = R.drawable.sample_user_profile_08,
        rating = "5.0",
        reviewDate = "May 16, 2025",
        comment = "The Uluwatu Temple tour was mesmerizing. Loved the traditional dance performance and the scenic views!"
    )
)
