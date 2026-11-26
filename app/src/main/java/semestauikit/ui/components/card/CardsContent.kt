package com.semestalabs.semestauikit.ui.components.card

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import semestauikit.ui.navigation.BigImageCardScreenNav
import semestauikit.ui.navigation.SmallImageCardScreenNav
import semestauikit.ui.navigation.TextOnlyCardScreenNav
import semestauikit.ui.navigation.UserCommentCardScreenNav


@Composable
fun CardsContent(navHostController: NavHostController) {

    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.padding(24.dp)) {

        OutlinedButton(
            onClick = {
                navHostController.navigate(TextOnlyCardScreenNav)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Text Only")
        }

        OutlinedButton(
            onClick = {
                navHostController.navigate(BigImageCardScreenNav)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Big Image")
        }

        OutlinedButton(
            onClick = {
                navHostController.navigate(SmallImageCardScreenNav)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Small Image")
        }

        OutlinedButton(
            onClick = {
                navHostController.navigate(UserCommentCardScreenNav)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "User Comment")
        }


    }
}

