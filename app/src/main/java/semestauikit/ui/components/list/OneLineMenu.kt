package com.semestalabs.semestauikit.ui.components.list

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import semestauikit.ui.navigation.ListScreenNav

@Composable
fun OneLineMenu(navHostController: NavHostController) {

    OutlinedButton(
        onClick = {
            navHostController.navigate(
                ListScreenNav(
                    listType = ListType.OneLineTextOnly.name,
                    title = "Text Only"
                )
            )
        },
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(text = "Text Only")
    }

    OutlinedButton(
        onClick = {
            navHostController.navigate(
                ListScreenNav(
                    listType = ListType.OneLineWithIcon.name,
                    title = "With Icon"
                )
            )
        },
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(text = "With Icon")
    }

    OutlinedButton(
        onClick = {
            navHostController.navigate(
                ListScreenNav(
                    listType = ListType.OneLineWithTextAvatar.name,
                    title = "With Text Avatar"
                )
            )
        },
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(text = "With Text Avatar")
    }

    OutlinedButton(
        onClick = {

            navHostController.navigate(
                ListScreenNav(
                    listType = ListType.OneLineWithAvatarImage.name,
                    title = "With Avatar Image"
                )
            )
        },
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(text = "With Avatar Image")
    }

    OutlinedButton(
        onClick = {

            navHostController.navigate(
                ListScreenNav(
                    listType = ListType.OneLineWithImage.name,
                    title = "With Image"
                )
            )
        },
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(text = "With Image")
    }
}