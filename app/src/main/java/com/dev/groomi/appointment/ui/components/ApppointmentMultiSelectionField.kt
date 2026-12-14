package com.dev.groomi.appointment.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.dev.groomi.appointment.ui.components.dropdown_dto.ServiceDropdownOption
import java.util.UUID

@Composable
fun AppointmentMultiSelectionField(
    label: String,
    placeholder: String,
    options: List<AppointmentServiceOption>,
    selectedIds: List<UUID>?,
    onSelected: (List<ServiceDropdownOption>) -> Unit
) {
    val selectedLabels = options
        .filter { selectedIds?.contains(it.serviceId) == true }
        .joinToString { it.name }

    OutlinedTextField(
        value = selectedLabels.ifBlank { placeholder },
        onValueChange = {},
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth(),
        readOnly = true
    )
}

