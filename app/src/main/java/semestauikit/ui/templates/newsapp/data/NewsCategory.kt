package semestauikit.ui.templates.newsapp.data

data class NewsCategory(
    val emoji: String,
    val name: String
)

val categories = listOf(
    NewsCategory(
        emoji = "\uD83E\uDD1D\uD83C\uDFFB",
        name = "Completed"
    ),
    NewsCategory(
        emoji = "\uD83D\uDCBC",
        name = "Delayed"
    ),
    NewsCategory(
        emoji = "\uD83C\uDFC0",
        name = "Late"
    ),
    NewsCategory(
        emoji = "\uD83D\uDDA5\uFE0F",
        name = "Cancelled"
    ),
    NewsCategory(
        emoji = "\uD83D\uDE97",
        name = "Pending"
    ),
    NewsCategory(
        emoji = "\uD83E\uDDED",
        name = "Favorites"
    )
)