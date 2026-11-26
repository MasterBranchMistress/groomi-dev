package com.semestalabs.semestauikit.ui.templates.messagingapp.data

import androidx.annotation.DrawableRes
import com.dev.groomi.R

data class User(
    val id: Int,
    val name: String,
    val phone: String,
    @DrawableRes val image: Int,
    val messages: List<Message>
)

data class Message(
    val id: Int,
    val text: String,
    val time: String,
    val isSentByMe: Boolean,
    val isUnread: Boolean = false,
    @DrawableRes val image: Int? = null,
)

val users = listOf(
    User(
        id = 1,
        name = "Alice Johnson",
        phone = "+62 1234 5500 988",
        image = R.drawable.sample_user_profile_10,
        messages = listOf(
            Message(id = 1, text = "Hi there!", time = "05:01", isSentByMe = false),
            Message(id = 2, text = "Hello! How are you?", time = "05:05", isSentByMe = true),
            Message(id = 4, text = "What are you up to?", time = "05:06", isSentByMe = true),
            Message(id = 3, text = "I'm good, thanks! How about you?", time = "05:10", isSentByMe = false, isUnread = true),
            Message(id = 5, text = "Just working on some code for the new messaging app feature. It's quite challenging but fun!", time = "05:10", isSentByMe = false, isUnread = true)
        )
    ),
    User(
        id = 2,
        name = "Bob Smith",
        phone = "+62 3434 0990 111",
        image = R.drawable.sample_user_profile_09,
        messages = listOf(
            Message(id = 1, text = "Hey, did you finish the project?", time = "06:34", isSentByMe = false),
            Message(id = 2, text = "Not yet, still working on it.", time = "06:35", isSentByMe = true),
            Message(id = 3, text = "Let me know if you need help.", time = "06:36", isSentByMe = false, isUnread = true)
        )
    ),
    User(
        id = 3,
        name = "Charlie Brown",
        phone = "+62 8888 2030 123",
        image = R.drawable.sample_user_profile_07,
        messages = listOf(
            Message(id = 1, text = "What's up?", time = "06:38", isSentByMe = false),
            Message(id = 2, text = "Not much, just chilling.", time = "06:38", isSentByMe = true),
            Message(id = 3, text = "Cool, let's hangout at the bar tonight! What do you thing?", time = "06:40", isSentByMe = false, isUnread = true)
        )
    ),
    User(
        id = 4,
        name = "Diana Evans",
        phone = "+62 1122 5500 767",
        image = R.drawable.sample_user_profile_08,
        messages = listOf(
            Message(id = 1, text = "Hey, are you free tomorrow? I was thinking we could hang out and do something fun together. It’s been a while!", time = "10:25", isSentByMe = false),
            Message(id = 2, text = "Yeah, I should be free! What do you have in mind? Any specific plans?", time = "10:28", isSentByMe = true),
            Message(id = 3, text = "How about going to see a movie? There’s a new one out that looks really good, and we could grab some snacks too!", time = "11:14", isSentByMe = false)
        )
    ),
    User(
        id = 5,
        name = "Eve Green",
        phone = "+62 3344 2121 999",
        image = R.drawable.sample_user_profile_06,
        messages = listOf(
            Message(id = 1, text = "Hey, did you get the notes from class? I missed some parts and could really use them.", time = "11:05", isSentByMe = false),
            Message(id = 2, text = "Yeah, I got them! I’ll share them with you in a bit. Do you want me to send them as a PDF or just copy the key points?", time = "11:11", isSentByMe = true),
            Message(id = 3, text = "That would be awesome! Thanks a lot, I really appreciate it!", time = "11:21", isSentByMe = false)
        )
    ),
    User(
        id = 6,
        name = "Frank White",
        phone = "+62 1234 5665 787",
        image = R.drawable.sample_user_profile_04,
        messages = listOf(
            Message(id = 1, text = "Hey, are you coming to the party tonight? It’s going to be a lot of fun!", time = "11:21", isSentByMe = false),
            Message(id = 2, text = "Yes, I’ll be there! I wouldn’t miss it. What time are you heading over?", time = "11:22", isSentByMe = true),
            Message(id = 3, text = "Awesome! I’ll probably get there around 7. See you then!", time = "11:23", isSentByMe = false)
        )
    ),
    User(
        id = 7,
        name = "Grace Taylor",
        phone = "+62 1100 0009 988",
        image = R.drawable.sample_user_profile_05,
        messages = listOf(
            Message(id = 1, text = "Hey, can you send me the report? I need it for the meeting later.", time = "11:24", isSentByMe = false),
            Message(id = 2, text = "Sure! I’ll email it to you in a few minutes. Let me know if you need anything else.", time = "11:25", isSentByMe = true),
            Message(id = 3, text = "That’s perfect, thanks! I really appreciate it.", time = "11:25", isSentByMe = false)
        )
    ),
    User(
        id = 8,
        name = "Hank Wilson",
        phone = "+62 3224 1234 999",
        image = R.drawable.sample_user_profile_02,
        messages = listOf(
            Message(id = 1, text = "Hey, did you watch the game last night? It was absolutely intense!", time = "11:23", isSentByMe = false),
            Message(id = 2, text = "Yes! It was amazing! The last few minutes had me on the edge of my seat.", time = "11:24", isSentByMe = true),
            Message(id = 3, text = "I know, right? That comeback was insane!", time = "11:26", isSentByMe = false, image = R.drawable.sample_image_digital_marketing_01)
        )
    ),
    User(
        id = 9,
        name = "Ivy Parker",
        phone = "+62 1234 5432 900",
        image = R.drawable.sample_user_profile_03,
        messages = listOf(
            Message(id = 1, text = "Hey, what’s for dinner tonight? I’m getting hungry.", time = "11:30", isSentByMe = false),
            Message(id = 2, text = "I’m thinking pizza. It’s been a while since we had some!", time = "11:32", isSentByMe = true),
            Message(id = 3, text = "Sounds good to me! Let’s do it. \uD83C\uDF55", time = "11:33", isSentByMe = false, image = R.drawable.sample_image_pizza_recipe)
        )
    ),
    User(
        id = 10,
        name = "Jack Miller",
        phone = "+62 9090 8989 000",
        image = R.drawable.sample_user_profile_01,
        messages = listOf(
            Message(id = 1, text = "Hey, are you busy right now? I could use a hand with something.", time = "11:33", isSentByMe = false),
            Message(id = 2, text = "Not really, what’s up?", time = "11:34", isSentByMe = true),
            Message(id = 3, text = "Can you help me with something? It won’t take too long!", time = "11:34", isSentByMe = false, image = R.drawable.sample_image_countryside)
        )
    )
)