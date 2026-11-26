package com.semestalabs.semestauikit.ui.templates.travelapp.navigation

import kotlinx.serialization.Serializable

@Serializable
data object WelcomeScreenNav

@Serializable
data object MainScreenNav

@Serializable
data class TravelDetailScreenNav(
    val travelId: Int
)