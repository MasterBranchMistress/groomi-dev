package com.semestalabs.semestauikit.ui.templates.eduapp.data

import androidx.annotation.DrawableRes
import com.dev.groomi.R

data class Comment(
    val id: Int,
    val name: String,
    @DrawableRes val image: Int,
    val date: String,
    val comment: String,
    val likes: Int,
    val replies: Int
)

val comments = listOf(
    Comment(
        id = 1,
        name = "Sophia Green",
        image = R.drawable.sample_user_profile_05,
        date = "2024-02-10",
        comment = "I really enjoyed this e-course! The content was clear and easy to understand. The examples provided were very relevant and helped me grasp the concepts better. Looking forward to more courses like this.",
        likes = 25,
        replies = 5
    ),
    Comment(
        id = 2,
        name = "James Carter",
        image = R.drawable.sample_user_profile_04,
        date = "2024-04-10",
        comment = "This e-course was fantastic! The instructor explained everything in detail and the pacing was perfect. I appreciated the interactive elements that kept me engaged. Highly recommend it to anyone wanting to learn more about this topic.",
        likes = 189,
        replies = 45
    ),
    Comment(
        id = 3,
        name = "Emily Wong",
        image = R.drawable.sample_user_profile_03,
        date = "2023-11-10",
        comment = "A well-structured e-course with valuable insights. The modules were concise yet comprehensive, and the supplementary materials were very helpful. I feel much more confident in my understanding of the subject after completing this course.",
        likes = 10,
        replies = 2
    )
)