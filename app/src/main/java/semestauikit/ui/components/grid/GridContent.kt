package com.semestalabs.semestauikit.ui.components.grid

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
import semestauikit.ui.navigation.GridScreenNav

@Composable
fun GridContent(navHostController: NavHostController) {

    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.padding(24.dp)
    ) {
        OutlinedButton(
            onClick = {
                navHostController.navigate(
                    GridScreenNav(
                        gridType = GridType.ImageOnly.name,
                        title = "Image Only"
                    )
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Image Only")
        }

        OutlinedButton(
            onClick = {
                navHostController.navigate(
                    GridScreenNav(
                        gridType = GridType.ImageWithText.name,
                        title = "Image & Text"
                    )
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "With Image & Text")
        }

        OutlinedButton(
            onClick = {
                navHostController.navigate(
                    GridScreenNav(
                        gridType = GridType.Staggered.name,
                        title = "Staggered"
                    )
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Staggered")
        }
    }

}

