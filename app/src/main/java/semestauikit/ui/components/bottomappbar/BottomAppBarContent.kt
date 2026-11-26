package com.semestalabs.semestauikit.ui.components.bottomappbar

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
import semestauikit.ui.navigation.BottomAppBarWithActionAndFabScreenNav
import semestauikit.ui.navigation.BottomAppBarWithActionScreenNav

@Composable
fun BottomAppBarContent(navHostController: NavHostController) {

    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.padding(24.dp)
    ) {
        OutlinedButton(
            onClick = {
                navHostController.navigate(BottomAppBarWithActionScreenNav)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "With Actions")
        }

        OutlinedButton(
            onClick = {
                navHostController.navigate(BottomAppBarWithActionAndFabScreenNav)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "With Actions & Fab")
        }
    }

}

