package com.semestalabs.semestauikit.ui.components.navigationrail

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
import semestauikit.ui.navigation.BasicNavigationRailScreenNav
import semestauikit.ui.navigation.NavigationRailWithMenuAndFabScreenNav
import semestauikit.ui.navigation.NavigationRailWithMenuScreenNav


@Composable
fun NavigationRailContent(navHostController: NavHostController) {


    Column(
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier.padding(24.dp)) {

        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedButton(
                onClick = {
                    navHostController.navigate(BasicNavigationRailScreenNav)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Basic")
            }

            OutlinedButton(
                onClick = {
                    navHostController.navigate(NavigationRailWithMenuScreenNav)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "With Menu")
            }
            OutlinedButton(
                onClick = {
                    navHostController.navigate(NavigationRailWithMenuAndFabScreenNav)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "With Menu & Fab")
            }
        }

    }
}

