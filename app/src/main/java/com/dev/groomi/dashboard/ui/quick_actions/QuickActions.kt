package com.dev.groomi.dashboard.ui.quick_actions

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dev.groomi.dashboard.ui.RecentActivity.SectionHeader
import com.dev.groomi.shared.ui.components.buttons.QuickActionButton

@Composable
fun QuickActions(onAddAppointment: () -> Unit, onAddCustomer: () -> Unit, onViewMessages: () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SectionHeader(title = "Quick Actions")
        Row(
            modifier =
                Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            QuickActionButton(
                label = "Appointments",
                modifier = Modifier.weight(1f),
                onClick = onAddAppointment
            )
            QuickActionButton(
                label =
                    "Customers", modifier = Modifier.weight(1f), onClick = onAddCustomer
            )
            QuickActionButton (label = "Messages", modifier = Modifier.weight(1f), onClick = onViewMessages)
        }
    }
}