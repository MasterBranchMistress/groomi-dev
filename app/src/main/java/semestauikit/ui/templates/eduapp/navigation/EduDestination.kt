package com.semestalabs.semestauikit.ui.templates.eduapp.navigation

import kotlinx.serialization.Serializable


@Serializable
data object LoginScreenNav

@Serializable
data object MainScreenNav

@Serializable
data class DetailCourseScreenNav(
    val courseId: Int
)
