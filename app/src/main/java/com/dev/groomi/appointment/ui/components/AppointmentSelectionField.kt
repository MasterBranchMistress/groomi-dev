package com.dev.groomi.appointment.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import java.util.UUID

data class DropdownOption(
    val id: UUID,
    val name: String,
    val description: String? =  ""
)
@Composable
fun AppointmentSelectionField(
    label: String,
    placeholder: String,
    options: List<DropdownOption>,
    selectedId: UUID?,
    onSelected: (UUID) -> Unit,
    enabled: Boolean = true,
    allowNone: Boolean = false
) {
    val selectedLabel = options.firstOrNull {
        it.id == selectedId
    }?.name ?: placeholder

    OutlinedTextField(
        value = selectedLabel,
        onValueChange = {},
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth(),
        readOnly = true,
        enabled = enabled
    )
}

