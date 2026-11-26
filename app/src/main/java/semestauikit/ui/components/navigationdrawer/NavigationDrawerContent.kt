package com.semestalabs.semestauikit.ui.components.navigationdrawer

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
import semestauikit.ui.navigation.BasicNavigationDrawerScreenNav
import semestauikit.ui.navigation.HeaderNavigationDrawerScreenNav

@Composable
fun NavigationDrawerContent(navHostController: NavHostController) {

    Column(
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier.padding(24.dp)) {

        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedButton(
                onClick = {
                    navHostController.navigate(BasicNavigationDrawerScreenNav)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Basic")
            }

            OutlinedButton(
                onClick = {
                    navHostController.navigate(HeaderNavigationDrawerScreenNav)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "With Header")
            }
        }

    }
}