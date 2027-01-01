package com.dev.groomi.notifications.repository

import com.dev.groomi.notifications.dto.ReadNotificationResponse
import com.dev.groomi.notifications.dto.ReadNotificationsRequest
import com.dev.groomi.notifications.dto.ReadNotificationsResponse
import com.dev.groomi.shared.network.ApiResponse


sealed interface ReadNotificationsResult {
    data class Success(val data: ApiResponse<ReadNotificationsResponse>) : ReadNotificationsResult
    data class Failure(val error: String?) : ReadNotificationsResult
}

interface NotificationRepositoryInterface {
    suspend fun readNotifications(
        request: ReadNotificationsRequest
    ): ReadNotificationsResult
}

