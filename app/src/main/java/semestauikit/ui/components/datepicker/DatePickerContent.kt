package com.semestalabs.semestauikit.ui.components.datepicker

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.components.TitleView
import com.semestalabs.semestauikit.ui.components.datepicker.docked.DockedDatePickerView
import com.semestalabs.semestauikit.ui.components.datepicker.modal.DatePickerModalView
import com.semestalabs.semestauikit.ui.components.datepicker.modalinput.DatePickerModalInputView

@Composable
fun DatePickerContent() {

    Column(
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier.padding(24.dp)) {

        // Docked Date Picker
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            TitleView(text = "Docked Date Picker")
            DockedDatePickerView()
        }

        // Date Picker Modal
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            TitleView(text = "Date Picker Modal")
            DatePickerModalView()
        }

        // Date Picker Modal Input
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            TitleView(text = "Date Picker Modal Input")
            DatePickerModalInputView()
        }


    }
}

