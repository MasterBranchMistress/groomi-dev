package com.dev.groomi.dashboard.ui.schedule

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dev.groomi.dashboard.dto.dashboard_summary.DashboardAppointment
import com.dev.groomi.dashboard.ui.Appointment.AppointmentCard
import com.dev.groomi.dashboard.ui.RecentActivity.SectionHeader

@Composable
fun DailySchedule(
    appointments: List<DashboardAppointment>,
    onAppointmentClick: (String) -> Unit,
    onViewAllClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SectionHeader(
            title = "Today's Schedule",
            action = "View all",
            onActionClick = onViewAllClick
        )
        if (appointments.isEmpty()) {
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)
        ) {
            Text(
                text = "No appointments scheduled for today.",
                modifier = Modifier.padding(20.dp),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    } else {
        appointments.forEach { appointment ->
            AppointmentCard(
                appointment = appointment,
                onClick = { onAppointmentClick(appointment.id) })
            }
        }
    }
}