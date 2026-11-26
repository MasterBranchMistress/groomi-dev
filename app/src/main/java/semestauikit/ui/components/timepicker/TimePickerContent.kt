package com.semestalabs.semestauikit.ui.components.timepicker

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.semestalabs.semestauikit.ui.components.timepicker.dialog.TimePickerDialogView
import semestauikit.ui.navigation.TimePickerScreenNav

@Composable
fun TimePickerContent(navHostController: NavHostController) {

    Column(
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    ) {

        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {

            OutlinedButton(
                onClick = {
                    navHostController.navigate(
                        TimePickerScreenNav(timePickerType = TimePickerType.Dial.name)
                    )
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Dial")
            }

            OutlinedButton(
                onClick = {
                    navHostController.navigate(
                        TimePickerScreenNav(timePickerType = TimePickerType.Input.name)
                    )
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Input")
            }

            TimePickerDialogView()

        }

    }
}
