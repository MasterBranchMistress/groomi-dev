package com.semestalabs.semestauikit.ui.templates.travelapp.data

import androidx.annotation.DrawableRes
import com.dev.groomi.R

data class Booking(
    val id: Int,
    val tourName: String,
    val destination: String,
    @DrawableRes val category: Int,
    val bookingId: String,
    val bookingDate: String,
    val tourDate: String,
    val status: String,
    val totalPaid: String
)

val bookingList = listOf(
    Booking(
        id = 1,
        tourName = "Sunny Beach Escape Tour",
        destination = "Kuta Beach, Bali, Indonesia",
        category = R.drawable.spa_filled_24px,
        bookingId = "BK00123",
        bookingDate = "April 10, 2025",
        tourDate = "May 1, 2025",
        status = "Confirmed",
        totalPaid = "$450"
    ),
    Booking(
        id = 2,
        tourName = "Tropical Adventure Trek",
        destination = "Mount Batur, Bali, Indonesia",
        category = R.drawable.hiking_filled_24px,
        bookingId = "BK00124",
        bookingDate = "April 12, 2025",
        tourDate = "June 15, 2025",
        status = "Pending",
        totalPaid = "$1200"
    ),
    Booking(
        id = 3,
        tourName = "Bali Cities Explorer",
        destination = "Ubud Town, Bali, Indonesia",
        category = R.drawable.location_city_filled_24px,
        bookingId = "BK00125",
        bookingDate = "April 15, 2025",
        tourDate = "May 20, 2025",
        status = "Cancelled",
        totalPaid = "$300"
    ),
    Booking(
        id = 4,
        tourName = "Wildlife Safari Bali",
        destination = "Gianyar, Bali, Indonesia",
        category = R.drawable.forest_filled_24px,
        bookingId = "BK00126",
        bookingDate = "April 18, 2025",
        tourDate = "July 1, 2025",
        status = "Confirmed",
        totalPaid = "$2200"
    ),
    Booking(
        id = 5,
        tourName = "Cultural Journey Bali",
        destination = "Uluwatu Temple, Bali, Indonesia",
        category = R.drawable.location_city_filled_24px,
        bookingId = "BK00127",
        bookingDate = "April 20, 2025",
        tourDate = "May 10, 2025",
        status = "Confirmed",
        totalPaid = "$850"
    )
)
