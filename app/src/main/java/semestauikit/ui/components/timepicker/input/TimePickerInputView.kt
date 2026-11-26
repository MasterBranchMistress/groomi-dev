package com.semestalabs.semestauikit.ui.components.timepicker.input

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimeInput
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme
import java.util.*


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimePickerInputView(
    onConfirm: (String) -> Unit,
    onDismiss: () -> Unit,
) {

    val currentTime = Calendar.getInstance()

    val timePickerState = rememberTimePickerState(
        initialHour = currentTime.get(Calendar.HOUR_OF_DAY),
        initialMinute = currentTime.get(Calendar.MINUTE),
        is24Hour = false,
    )

    Column(modifier = Modifier.padding(24.dp)) {
        TimeInput(
            state = timePickerState
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .align(Alignment.End)
                .padding(top = 16.dp)
        ) {

            TextButton(
                onClick = { onDismiss() }
            ) {
                Text(
                    text = "Cancel",
                    style = MaterialTheme.typography.labelLarge
                )
            }

            TextButton(
                onClick = { onConfirm("${timePickerState.hour}:${timePickerState.minute}") }
            ) {
                Text(
                    text = "OK",
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}


@Preview
@Composable
private fun TimePickerInputPreview() {
    SemestaUIKitTheme {
        Surface {
            TimePickerInputView(
                onConfirm = { },
                onDismiss = {  }
            )
        }
    }
}