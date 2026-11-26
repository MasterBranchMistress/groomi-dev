package com.semestalabs.semestauikit.ui.components.topappbar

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
import semestauikit.ui.navigation.CenterAlignedAppBarScreenNav
import semestauikit.ui.navigation.LargeAppBarScreenNav
import semestauikit.ui.navigation.MediumAppBarScreenNav
import semestauikit.ui.navigation.SmallAppBarScreenNav


@Composable
fun TopAppBarContent(navHostController: NavHostController) {

    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier
            .padding(24.dp)
    ) {
        OutlinedButton(
            onClick = {
                navHostController.navigate(CenterAlignedAppBarScreenNav)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Center-Aligned")
        }

        OutlinedButton(
            onClick = {
                navHostController.navigate(SmallAppBarScreenNav)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Small")
        }

        OutlinedButton(
            onClick = {
                navHostController.navigate(MediumAppBarScreenNav)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Medium")
        }

        OutlinedButton(
            onClick = {
                navHostController.navigate(LargeAppBarScreenNav)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Large")
        }
    }

}

