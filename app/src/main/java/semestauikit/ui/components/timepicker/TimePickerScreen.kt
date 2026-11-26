package com.semestalabs.semestauikit.ui.components.timepicker

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import com.semestalabs.semestauikit.ui.components.timepicker.dial.TimePickerDialView
import com.semestalabs.semestauikit.ui.components.timepicker.input.TimePickerInputView
import com.semestalabs.semestauikit.ui.components.topappbar.small.SmallAppBarView
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


enum class TimePickerType {
    Dial, Input
}

@Composable
fun TimePickerScreen(
    navHostController: NavHostController,
    timePickerType: String
) {

    var isTimePickerOpen by remember { mutableStateOf(false) }
    var selectedTime by remember { mutableStateOf("") }

    SemestaUIKitTheme {
        Scaffold(
            topBar = { SmallAppBarView(timePickerType) },
            containerColor = MaterialTheme.colorScheme.surface
        ) { innerPadding ->

            Box(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxWidth()
                    .fillMaxHeight(),
                contentAlignment = Alignment.Center
            ) {

                when(timePickerType) {
                    TimePickerType.Dial.name -> {
                        TimePickerDialView(
                            onConfirm = { date -> selectedTime = date },
                            onDismiss = { isTimePickerOpen = false }
                        )
                    }
                    TimePickerType.Input.name -> {
                        TimePickerInputView(
                            onConfirm = { date -> selectedTime = date },
                            onDismiss = { isTimePickerOpen = false }
                        )
                    }
                }


            }
        }
    }

}
