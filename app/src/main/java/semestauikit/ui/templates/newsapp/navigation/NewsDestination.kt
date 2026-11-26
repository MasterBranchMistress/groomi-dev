package com.semestalabs.semestauikit.ui.templates.newsapp.navigation

import kotlinx.serialization.Serializable

@Serializable
data object MainScreenNav

@Serializable
data class NewsDetailScreenNav(
    val newsId: Int
)