package com.semestalabs.semestauikit.ui.templates.travelapp.data

import androidx.annotation.DrawableRes
import com.dev.groomi.R

data class TourPackage(
    val id: Int,
    val title: String,
    val pricePerPerson: Int,
    val rating: Float,
    val ratingCount: Int,
    val location: String,
    @DrawableRes val image: Int
)

val tourPackages = listOf(
    TourPackage(
        id = 1,
        title = "Nusa Penida Island Adventure",
        pricePerPerson = 350,
        rating = 4.9f,
        ratingCount = 1234,
        location = "Nusa Penida, Bali",
        image = R.drawable.sample_image_nusa_penida
    ),
    TourPackage(
        id = 2,
        title = "Mount Batur Sunrise Trekking",
        pricePerPerson = 200,
        rating = 4.7f,
        ratingCount = 567,
        location = "Kintamani, Bali",
        image = R.drawable.sample_image_batur_trekking
    ),
    TourPackage(
        id = 3,
        title = "Bali Snorkeling Experience",
        pricePerPerson = 180,
        rating = 4.8f,
        ratingCount = 890,
        location = "Amed, Bali",
        image = R.drawable.sample_image_bali_snorkeling),
    TourPackage(
        id = 4,
        title ="Uluwatu Sunset & Kecak Dance",
        pricePerPerson = 220,
        rating = 4.9f,
        ratingCount = 345,
        location = "Uluwatu, Bali",
        image = R.drawable.sample_image_uluwatu_sunset),
    TourPackage(
        id = 5,
        title = "Ubud Cultural Day Tour",
        pricePerPerson = 250,
        rating = 4.8f,
        ratingCount = 678,
        location = "Ubud, Bali",
        image = R.drawable.sample_image_ubud_culture
    ),
    TourPackage(
        id = 6,
        title = "Bali ATV Jungle Adventure",
        pricePerPerson = 270,
        rating = 4.6f,
        ratingCount = 901,
        location = "Ubud, Bali",
        image = R.drawable.sample_image_bali_atv
    ),
    TourPackage(
        id = 7,
        title = "Tanah Lot & Temple Tour",
        pricePerPerson = 210,
        rating = 4.7f,
        ratingCount = 234,
        location = "Tabanan, Bali",
        image = R.drawable.sample_image_tanah_lot
    ),
    TourPackage(
        id = 8,
        title = "Balinese Cooking Class",
        pricePerPerson = 190,
        rating = 4.8f,
        ratingCount = 789,
        location = "Ubud, Bali",
        image = R.drawable.sample_image_tanah_lot),
    TourPackage(
        id = 9,
        title = "Seminyak Surfing Lessons",
        pricePerPerson = 175,
        rating = 4.7f,
        ratingCount = 456,
        location = "Seminyak, Bali",
        image = R.drawable.sample_image_bali_surfing
    ),
    TourPackage(
        id = 10,
        title = "Tegenungan Waterfall & Jungle Swing",
        pricePerPerson = 230,
        rating = 4.8f,
        ratingCount = 123,
        location = "Gianyar, Bali",
        image = R.drawable.sample_image_tegenungan_waterfall
    )
)
