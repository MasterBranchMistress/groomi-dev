package com.semestalabs.semestauikit.ui.pages.state

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import semestauikit.ui.navigation.ErrorStateTypeOneScreenNav
import semestauikit.ui.navigation.ErrorStateTypeTwoScreenNav
import com.semestalabs.semestauikit.ui.pages.state.typethree.ErrorStateTypeThreeScreen


@Composable
fun StateContent(navHostController: NavHostController) {

    var isErrorStateOpen by remember { mutableStateOf(false) }

    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.padding(24.dp)
    ) {
        OutlinedButton(
            onClick = {
                navHostController.navigate(ErrorStateTypeOneScreenNav)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Type One")
        }

        OutlinedButton(
            onClick = {
                navHostController.navigate(ErrorStateTypeTwoScreenNav)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Type Two")
        }

        OutlinedButton(
            onClick = {
                isErrorStateOpen = true
          },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Type Three")
        }

    }


    if (isErrorStateOpen) {
        ErrorStateTypeThreeScreen {
            isErrorStateOpen = false
        }
    }

}

