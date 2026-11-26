package com.semestalabs.semestauikit.ui.templates.messagingapp.navigation

import kotlinx.serialization.Serializable

@Serializable
data object LoginScreenNav

@Serializable
data object OtpScreenNav

@Serializable
data object MainScreenNav

@Serializable
data class ChatScreenNav(
    val userId: Int
)

@Serializable
data class ProfileScreenNav(
    val userId: Int
)