package semestauikit.data

import androidx.annotation.DrawableRes
import com.dev.groomi.R


data class Template(
    val id: Int,
    val name: String,
    @DrawableRes val icon: Int,
    val total: Int
)

val templates: List<Template> = listOf(
    Template(
        id = 1,
        name = "News",
        icon = R.drawable.newspaper_24px,
        total = 5
    ),
    Template(
        id = 2,
        name = "Recipes",
        icon = R.drawable.skillet_24px,
        total = 5
    ),
    Template(
        id = 3,
        name = "Education",
        icon = R.drawable.school_24px,
        total = 6
    ),
    Template(
        id = 4,
        name = "Shopping",
        icon = R.drawable.shopping_bag_24px,
        total = 8
    ),
    Template(
        id = 5,
        name = "Messaging",
        icon = R.drawable.forum_24px,
        total = 6
    ),
    Template(
        id = 6,
        name = "Travel",
        icon = R.drawable.explore_24px,
        total = 6
    ),
    Template(
        id = 6,
        name = "More Templates",
        icon = R.drawable.more_horiz_24px,
        total = 5
    )
)
