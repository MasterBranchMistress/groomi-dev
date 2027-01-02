package com.dev.groomi.notifications.repository

import com.dev.groomi.notifications.dto.MarkAsReadRequest
import com.dev.groomi.notifications.dto.MarkAsReadResponse
import com.dev.groomi.notifications.dto.ReadNotificationResponse
import com.dev.groomi.notifications.dto.ReadNotificationsRequest
import com.dev.groomi.notifications.dto.ReadNotificationsResponse
import com.dev.groomi.shared.network.ApiResponse


sealed interface ReadNotificationsResult {
    data class Success(val data: ApiResponse<ReadNotificationsResponse>) : ReadNotificationsResult
    data class Failure(val error: String?) : ReadNotificationsResult
}

sealed interface MarkAsReadResult {
    data class Success(val data: ApiResponse<MarkAsReadResponse>) : MarkAsReadResult
    data class Failure(val error: String?) : MarkAsReadResult
}



interface NotificationRepositoryInterface {
    suspend fun readNotifications(
        request: ReadNotificationsRequest
    ): ReadNotificationsResult

    suspend fun markAsRead(
        request: MarkAsReadRequest
    ): MarkAsReadResult


}

