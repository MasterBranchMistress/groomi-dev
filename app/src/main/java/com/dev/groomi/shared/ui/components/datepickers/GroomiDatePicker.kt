package com.dev.groomi.shared.ui.components.datepickers

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.dev.groomi.shared.utils.toLocalDateTimeOrNull
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter

@RequiresApi(Build.VERSION_CODES.O)
private val dateFormatter = DateTimeFormatter.ofPattern("MM/dd/yyyy")

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun GroomiDatePicker(
    value: String?,
    onDateSelected: (LocalDate?) -> Unit,
    modifier: Modifier = Modifier,
    label: String = "Date of Birth",
    allowFuture: Boolean
) {
    var isDatePickerOpen by remember { mutableStateOf(false) }

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = value?.format(dateFormatter) ?: "",
            onValueChange = {},
            readOnly = true,
            singleLine = true,
            label = {
                Text(label)
            },
            trailingIcon = {
                IconButton(
                    onClick = { isDatePickerOpen = true },
                    colors = IconButtonDefaults.iconButtonColors(
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                ) {
                    Icon(
                        imageVector = ImageVector.vectorResource(
                            R.drawable.calendar_today_24px
                        ),
                        contentDescription = "Select date of birth",
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        )
    }

    if (isDatePickerOpen) {
        GroomiDatePickerModal(
            initialDate = value.toLocalDateTimeOrNull()?.toLocalDate(),
            onDateSelected = {
                onDateSelected(it)
                isDatePickerOpen = false
            },
            onDismiss = {
                isDatePickerOpen = false
            },
            allowFuture = allowFuture
        )
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun GroomiDatePickerModal(
    initialDate: LocalDate?,
    onDateSelected: (LocalDate) -> Unit,
    onDismiss: () -> Unit,
    allowFuture: Boolean =  false
) {
    val today = LocalDate.now()

    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = initialDate
            ?.atStartOfDay(ZoneOffset.UTC)
            ?.toInstant()
            ?.toEpochMilli(),
        yearRange = if (allowFuture) {
            today.year..today.year + 100
        } else {
            1900..today.year
        },
        selectableDates = object : androidx.compose.material3.SelectableDates {
            override fun isSelectableDate(utcTimeMillis: Long): Boolean {
                val selectedDate = Instant.ofEpochMilli(utcTimeMillis)
                    .atZone(ZoneOffset.UTC)
                    .toLocalDate()

                return if (allowFuture) {
                    !selectedDate.isBefore(today)
                } else {
                    !selectedDate.isAfter(today)
                }
            }
        }
    )
    DatePickerDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(
                onClick = {
                    datePickerState.selectedDateMillis?.let { millis ->
                        val date = Instant.ofEpochMilli(millis)
                            .atZone(ZoneOffset.UTC)
                            .toLocalDate()

                        onDateSelected(date)
                    }
                },
                enabled = datePickerState.selectedDateMillis != null
            ) {
                Text("OK")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    ) {
        DatePicker(
            state = datePickerState,
            showModeToggle = false
        )
    }
}
