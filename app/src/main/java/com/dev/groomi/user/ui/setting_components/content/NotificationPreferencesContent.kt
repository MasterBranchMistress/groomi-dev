package com.dev.groomi.user.ui.setting_components.content

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun NotificationsPreferencesContent(
    modifier: Modifier = Modifier
) {
    var appointmentsEnabled by remember { mutableStateOf(true) }
    var messagesEnabled by remember { mutableStateOf(true) }
    var customerUpdatesEnabled by remember { mutableStateOf(true) }
    var teamUpdatesEnabled by remember { mutableStateOf(true) }
    var businessUpdatesEnabled by remember { mutableStateOf(true) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {

        // Header
        Column(
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "Notification Preferences",
                style = MaterialTheme.typography.headlineSmall
            )

            Text(
                text = "Choose which updates you'd like to receive.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Appointment Notifications
        NotificationPreferenceItem(
            title = "Appointments",
            description = "Bookings, cancellations, and schedule changes.",
            checked = appointmentsEnabled,
            onCheckedChange = { appointmentsEnabled = it }
        )

        HorizontalDivider()

        // Messages
        NotificationPreferenceItem(
            title = "Messages",
            description = "New messages and customer replies.",
            checked = messagesEnabled,
            onCheckedChange = { messagesEnabled = it }
        )

        HorizontalDivider()

        // Customer Updates
        NotificationPreferenceItem(
            title = "Customer Updates",
            description = "Changes to customer and pet information.",
            checked = customerUpdatesEnabled,
            onCheckedChange = { customerUpdatesEnabled = it }
        )

        HorizontalDivider()

        // Team Updates
        NotificationPreferenceItem(
            title = "Team Updates",
            description = "Employee assignments and team activity.",
            checked = teamUpdatesEnabled,
            onCheckedChange = { teamUpdatesEnabled = it }
        )

        HorizontalDivider()

        // Business Updates
        NotificationPreferenceItem(
            title = "Business Updates",
            description = "Important announcements and account updates.",
            checked = businessUpdatesEnabled,
            onCheckedChange = { businessUpdatesEnabled = it }
        )
    }
}

@Composable
private fun NotificationPreferenceItem(
    title: String,
    description: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall
            )

            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
    }
}
