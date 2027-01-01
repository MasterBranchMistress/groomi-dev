package com.dev.groomi.notifications.dto

import com.dev.groomi.notifications.enums.NotificationType
import java.util.UUID

data class ReadNotificationResponse(
    val id: UUID = UUID.randomUUID(),
    val title: String =  "New Notification",
    val message: String = "A new notification for you.",
    val notificationType: NotificationType,
    val isRead: Boolean = false
)
