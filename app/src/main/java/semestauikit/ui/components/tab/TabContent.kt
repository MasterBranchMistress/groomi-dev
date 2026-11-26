package com.semestalabs.semestauikit.ui.components.tab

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
import semestauikit.ui.navigation.TabWithIconOnlyScreenNav
import semestauikit.ui.navigation.TabWithTextAndIconScreenNav
import semestauikit.ui.navigation.TabWithTextOnlyScreenNav


@Composable
fun TabContent(navHostController: NavHostController) {


    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.padding(24.dp)
    ) {
        OutlinedButton(
            onClick = {
                navHostController.navigate(TabWithTextOnlyScreenNav)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Text Only")
        }

        OutlinedButton(
            onClick = {
                navHostController.navigate(TabWithIconOnlyScreenNav)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Icon Only")
        }

        OutlinedButton(
            onClick = {
                navHostController.navigate(TabWithTextAndIconScreenNav)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Text & Icon")
        }
    }

}

