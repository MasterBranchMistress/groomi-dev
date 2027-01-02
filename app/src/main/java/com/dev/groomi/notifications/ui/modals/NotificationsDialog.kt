package com.dev.groomi.notifications.ui.modals

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import com.dev.groomi.notifications.enums.NotificationType
import com.dev.groomi.notifications.ui.components.NotificationItem
import com.dev.groomi.notifications.viewmodel.ReadNotificationsUiState
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationsDialog(
    uiState: ReadNotificationsUiState,
    onMarkAsRead: (UUID) -> Unit,
    onDismiss: () -> Unit
) {
    BasicAlertDialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false
        )
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.surfaceContainerHigh
        ) {
            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                // Header
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Notifications,
                        contentDescription = null
                    )

                    Text(
                        text = "Notifications",
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = 12.dp)
                    )

                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close"
                        )
                    }
                }

                // Notification Content
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    when {
                        uiState.isLoading -> {
                            CircularProgressIndicator(
                                modifier = Modifier
                                    .align(Alignment.CenterHorizontally)
                                    .padding(top = 32.dp)
                            )
                        }

                        !uiState.error.isNullOrBlank() -> {
                            Text(
                                text = uiState.error,
                                color = MaterialTheme.colorScheme.error
                            )
                        }

                        uiState.notifications.isEmpty() -> {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 48.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Notifications,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                                )

                                Text(
                                    text = "You're all caught up!",
                                    style = MaterialTheme.typography.titleMedium
                                )

                                Text(
                                    text = "New notifications will appear here.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        else -> {
                            Text(
                                text = "Recent",
                                style = MaterialTheme.typography.titleSmall
                            )

                            Column(
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                uiState.notifications.forEach { notification ->
                                    NotificationItem(
                                        notification = notification,
                                        actionLabel = when (notification.notificationType) {
                                            NotificationType.NEW_APPOINTMENT,
                                            NotificationType.UPDATE_APPOINTMENT,
                                            NotificationType.CANCEL_APPOINTMENT,
                                            NotificationType.APPOINTMENT_REMINDER,
                                            NotificationType.APPOINTMENT_COMPLETED,
                                            NotificationType.NEW_ASSIGNMENT,
                                            NotificationType.ASSIGNMENT_ACCEPTED,
                                            NotificationType.ASSIGNMENT_DECLINED,
                                            NotificationType.ASSIGNMENT_REMOVED -> "View Appointment"

                                            NotificationType.WELCOME,
                                            NotificationType.EMPLOYEE_ADDED,
                                            NotificationType.EMPLOYEE_REMOVED,
                                            NotificationType.ROLE_UPDATED,
                                            NotificationType.BUSINESS_UPDATE -> "View Update"

                                            NotificationType.ACCOUNT_SECURITY -> "View Account"

                                            NotificationType.SYSTEM_UPDATE -> "View Update"

                                            else -> "View"
                                        },
                                        onAction = {
                                            // Handle notification action
                                        },
                                        onMarkAsRead = {onMarkAsRead(notification.id)},
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
