package com.semestalabs.semestauikit.ui.components.list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.semestalabs.semestauikit.ui.components.TitleView

@Composable
fun ListContent(navHostController: NavHostController) {


    Column(
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    ) {

        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {

            TitleView("One Line Item")
            OneLineMenu(navHostController)

        }

        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {

            TitleView("Two Line Item")
            TwoLineMenu(navHostController)

        }

        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {

            TitleView("Three Line Item")
            ThreeLineMenu(navHostController)

        }



    }
}