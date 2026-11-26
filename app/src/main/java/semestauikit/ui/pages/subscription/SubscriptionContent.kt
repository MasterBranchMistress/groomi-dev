package com.semestalabs.semestauikit.ui.pages.subscription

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
import semestauikit.ui.navigation.SubscriptionTypeOneScreenNav
import semestauikit.ui.navigation.SubscriptionTypeTwoScreenNav


@Composable
fun SubscriptionContent(navHostController: NavHostController) {

    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.padding(24.dp)
    ) {
        OutlinedButton(
            onClick = {
                navHostController.navigate(SubscriptionTypeOneScreenNav)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Type One")
        }

        OutlinedButton(
            onClick = {
                navHostController.navigate(SubscriptionTypeTwoScreenNav)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Type Two")
        }

    }

}

