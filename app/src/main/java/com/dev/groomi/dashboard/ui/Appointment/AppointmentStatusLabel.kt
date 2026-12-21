
package com.dev.groomi.dashboard.ui.Appointment

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.dev.groomi.dashboard.dto.dashboard_summary.AppointmentStatus

@Composable
fun AppointmentStatusLabel(status: AppointmentStatus) {

    val label = when (status) {
        AppointmentStatus.PENDING -> "Pending"
        AppointmentStatus.IN_PROGRESS -> "In Progress"
        AppointmentStatus.COMPLETED -> "Completed"
        AppointmentStatus.CANCELLED -> "Cancelled"
        AppointmentStatus.CONFIRMED -> "Confirmed"
        AppointmentStatus.NO_SHOW -> "No Show"
    }

    val containerColor = when (status) {
        AppointmentStatus.PENDING ->
            MaterialTheme.colorScheme.secondaryContainer

        AppointmentStatus.IN_PROGRESS ->
            MaterialTheme.colorScheme.primaryContainer

        AppointmentStatus.COMPLETED ->
            MaterialTheme.colorScheme.tertiaryContainer

        AppointmentStatus.CANCELLED ->
            MaterialTheme.colorScheme.errorContainer

        AppointmentStatus.NO_SHOW ->
            MaterialTheme.colorScheme.onSecondaryContainer

        AppointmentStatus.CONFIRMED ->
            MaterialTheme.colorScheme.onPrimaryContainer

    }

    val contentColor = when (status) {
        AppointmentStatus.PENDING ->
            MaterialTheme.colorScheme.onSecondaryContainer

        AppointmentStatus.IN_PROGRESS ->
            MaterialTheme.colorScheme.onPrimaryContainer

        AppointmentStatus.COMPLETED ->
            MaterialTheme.colorScheme.onTertiaryContainer

        AppointmentStatus.CANCELLED ->
            MaterialTheme.colorScheme.onErrorContainer

        AppointmentStatus.NO_SHOW ->
            MaterialTheme.colorScheme.onSecondaryContainer

        AppointmentStatus.CONFIRMED ->
            MaterialTheme.colorScheme.onPrimaryContainer


    }

    Surface(
        shape = RoundedCornerShape(8.dp),
        color = containerColor
    ) {
        Text(
            text = label,
            modifier = Modifier.padding(
                horizontal = 8.dp,
                vertical = 6.dp
            ),
            style = MaterialTheme.typography.labelSmall,
            color = contentColor,
            fontWeight = FontWeight.Medium
        )
    }
}
