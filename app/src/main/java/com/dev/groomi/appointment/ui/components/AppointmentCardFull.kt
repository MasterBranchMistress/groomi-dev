package com.dev.groomi.appointment.ui.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.dev.groomi.appointment.dto.read.ReadAppointmentResponse
import com.dev.groomi.shared.utils.toDisplayDate
import com.dev.groomi.shared.utils.toDisplayTime
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppointmentCardFull(
    appointment: ReadAppointmentResponse
) {

    val totalDuration = appointment.serviceIds.sumOf {
        it.duration
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${appointment.serviceIds[0].name} w/ ${appointment.pet.name}" +
                            " @ ${LocalDateTime.parse(appointment.appointmentDate).toDisplayTime()}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

            }

            Surface(
                shape = MaterialTheme.shapes.small,
                color = MaterialTheme.colorScheme.primaryContainer
            ) {
                Text(
                    text = appointment.appointmentStatus ?: "UNKNOWN"
                        .replace("_", " "),
                    modifier = Modifier.padding(
                        horizontal = 10.dp,
                        vertical = 5.dp
                    ),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
            Text(
                text = "${LocalDateTime.parse(appointment.appointmentDate).toDisplayDate()}: " +
                        "${LocalDateTime.parse(appointment.appointmentDate).toDisplayTime()} - " +
                        LocalDateTime.parse(appointment.endDate).toDisplayTime(),
                style = MaterialTheme.typography.bodyMedium
            )

            HorizontalDivider()

            Text(
                text = "Customer: ${appointment.customer.firstName} ${appointment.customer.lastName}",
                style = MaterialTheme.typography.bodyMedium
            )

            Text(
                text = "Pet: ${appointment.pet.name}",
                style = MaterialTheme.typography.bodyMedium
            )

            Text(
                text = appointment.groomerName.let {
                    "Assigned groomer: $it"
                } ?: "Unassigned",
                style = MaterialTheme.typography.bodyMedium
            )
            HorizontalDivider()
            Text(
                text = "Services",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold
            )

            appointment.serviceIds.forEach { service ->
                Text(
                    text = "• ${service.name} (${service.duration} min)",
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Text(
                text = "Total duration: $totalDuration minutes",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            if (appointment.notes?.isNotBlank() ?: false) {
                Text(
                    text = "Notes: ${appointment.notes}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
