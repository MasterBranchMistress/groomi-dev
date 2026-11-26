package com.semestalabs.semestauikit.ui.pages.onboarding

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
import semestauikit.ui.navigation.WelcomeTypeOneScreenNav
import semestauikit.ui.navigation.WelcomeTypeThreeScreenNav
import semestauikit.ui.navigation.WelcomeTypeTwoScreenNav


@Composable
fun WelcomeContent(navHostController: NavHostController) {

    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.padding(24.dp)
    ) {
        OutlinedButton(
            onClick = {
                navHostController.navigate(WelcomeTypeOneScreenNav)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Type One")
        }

        OutlinedButton(
            onClick = {
                navHostController.navigate(WelcomeTypeTwoScreenNav)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Type Two")
        }

        OutlinedButton(
            onClick = {
                navHostController.navigate(WelcomeTypeThreeScreenNav)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Type Three")
        }

    }

}

