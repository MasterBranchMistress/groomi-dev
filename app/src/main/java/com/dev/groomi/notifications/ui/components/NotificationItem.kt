package com.dev.groomi.notifications.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.material.icons.filled.EditCalendar
import androidx.compose.material.icons.filled.FreeCancellation
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Alarm
import androidx.compose.material.icons.filled.AssignmentInd
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.EventAvailable
import androidx.compose.material.icons.filled.EventBusy
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.ManageAccounts
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.PersonRemove
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.SystemUpdate
import androidx.compose.material.icons.filled.WavingHand
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dev.groomi.notifications.dto.ReadNotificationResponse
import com.dev.groomi.notifications.enums.NotificationType
import java.util.UUID

@Composable
fun NotificationItem(
    notification: ReadNotificationResponse,
    actionLabel: String,
    onAction: () -> Unit,
    onMarkAsRead: (UUID) -> Unit,
    modifier: Modifier = Modifier
) {
    val icon = when (notification.notificationType) {
        // Appointments
        NotificationType.NEW_APPOINTMENT -> Icons.Default.CalendarMonth
        NotificationType.UPDATE_APPOINTMENT -> Icons.Default.EditCalendar
        NotificationType.CANCEL_APPOINTMENT -> Icons.Default.FreeCancellation
        NotificationType.APPOINTMENT_REMINDER -> Icons.Default.Alarm
        NotificationType.APPOINTMENT_COMPLETED -> Icons.Default.EventAvailable

        // Assignments
        NotificationType.NEW_ASSIGNMENT -> Icons.Default.AssignmentInd
        NotificationType.ASSIGNMENT_ACCEPTED -> Icons.Default.CheckCircle
        NotificationType.ASSIGNMENT_DECLINED -> Icons.Default.EventBusy
        NotificationType.ASSIGNMENT_REMOVED -> Icons.Default.PersonRemove

        // Business
        NotificationType.WELCOME -> Icons.Default.WavingHand
        NotificationType.EMPLOYEE_ADDED -> Icons.Default.PersonAdd
        NotificationType.EMPLOYEE_REMOVED -> Icons.Default.PersonRemove
        NotificationType.ROLE_UPDATED -> Icons.Default.ManageAccounts
        NotificationType.BUSINESS_UPDATE -> Icons.Default.Business

        // Messaging
        NotificationType.NEW_MESSAGE -> Icons.Default.Chat
        NotificationType.TEAM_UPDATE -> Icons.Default.Groups

        // System
        NotificationType.ACCOUNT_SECURITY -> Icons.Default.Security
        NotificationType.SYSTEM_UPDATE -> Icons.Default.SystemUpdate
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (!notification.isRead)
                MaterialTheme.colorScheme.secondaryContainer
            else
                MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    tint = MaterialTheme.colorScheme.primary
                )

                Spacer(Modifier.width(12.dp))

                Text(
                    text = notification.title,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f)
                )

                if (!notification.isRead) {
                    Text(
                        text = "NEW",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Text(
                text = notification.message,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = onAction,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(actionLabel)
                }

                OutlinedButton(
                    onClick = {
                        if (!notification.isRead) {
                            onMarkAsRead(notification.id)
                        }
                    },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    border = BorderStroke(
                        1.dp,
                        MaterialTheme.colorScheme.outlineVariant
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.Done,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    if (notification.isRead) {
                        Text("Acknowledged")
                    } else {
                        Text("Mark as Read")
                    }
                }
            }
        }
    }
}
