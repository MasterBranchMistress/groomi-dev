package com.dev.groomi.appointment.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenu
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dev.groomi.appointment.ui.components.dropdown_dto.ServiceDropdownOption
import java.util.UUID


@Composable
fun AppointmentMultiSelectionField(
    label: String,
    placeholder: String,
    options: List<AppointmentServiceOption>,
    selectedIds: List<UUID>?,
    onSelected: (List<UUID>) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    val selectedLabels = options
        .filter { selectedIds?.contains(it.serviceId) == true }
        .joinToString { it.name }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        OutlinedTextField(
            value = selectedLabels.ifBlank { placeholder },
            onValueChange = {},
            label = { Text(label) },
            readOnly = true,
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(
                    expanded = expanded
                )
            },
            modifier = Modifier
                .menuAnchor(
                    ExposedDropdownMenuAnchorType.PrimaryNotEditable
                )
                .fillMaxWidth()
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { service ->
                val isSelected =
                    selectedIds?.contains(service.serviceId) == true

                DropdownMenuItem(
                    text = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Checkbox(
                                checked = isSelected,
                                onCheckedChange = null
                            )

                            Column {
                                Text(service.name)
                                Text(
                                    "${service.durationMinutes} min • $${service.price}"
                                )
                            }
                        }
                    },
                    onClick = {
                        val currentIds = selectedIds.orEmpty()

                        val updatedIds = if (isSelected) {
                            currentIds - service.serviceId
                        } else {
                            currentIds + service.serviceId
                        }

                        onSelected(updatedIds)
                    }
                )
            }
        }
    }
}


