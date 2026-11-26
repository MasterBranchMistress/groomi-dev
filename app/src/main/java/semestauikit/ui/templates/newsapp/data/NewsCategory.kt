package com.semestalabs.semestauikit.ui.templates.newsapp.data

data class NewsCategory(
    val emoji: String,
    val name: String
)

val categories = listOf(
    NewsCategory(
        emoji = "\uD83E\uDD1D\uD83C\uDFFB",
        name = "Politics"
    ),
    NewsCategory(
        emoji = "\uD83D\uDCBC",
        name = "Business"
    ),
    NewsCategory(
        emoji = "\uD83C\uDFC0",
        name = "Sports"
    ),
    NewsCategory(
        emoji = "\uD83D\uDDA5\uFE0F",
        name = "Technology"
    ),
    NewsCategory(
        emoji = "\uD83D\uDE97",
        name = "Automotive"
    ),
    NewsCategory(
        emoji = "\uD83E\uDDED",
        name = "Travel"
    ),
    NewsCategory(
        emoji = "\uD83C\uDFB8",
        name = "Entertainment"
    ),

)