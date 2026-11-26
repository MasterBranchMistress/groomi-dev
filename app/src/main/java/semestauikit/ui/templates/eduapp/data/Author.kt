package com.semestalabs.semestauikit.ui.templates.eduapp.data

import com.dev.groomi.R

data class Author(
    val id: Int,
    val name: String,
    val image: Int,
    val role: String
)

val authors = listOf(
    Author(1, "Jane Doe", R.drawable.sample_user_profile_03, "Mobile Dev"),
    Author(2, "John Smith", R.drawable.sample_user_profile_01, "Data Scientist"),
    Author(3, "Emily Green", R.drawable.sample_user_profile_05, "UI/UX Designer"),
    Author(4, "Michael Brown", R.drawable.sample_user_profile_07, "Full-Stack Dev"),
    Author(5, "Anna Lee", R.drawable.sample_user_profile_06, "Photographer"),
    Author(6, "Chris Walker", R.drawable.sample_user_profile_04, "Marketer"),
    Author(7, "Robert White", R.drawable.sample_user_profile_09, "Backend Dev"),
    Author(8, "Linda Gray", R.drawable.sample_user_profile_10, "Public Speaker"),
)