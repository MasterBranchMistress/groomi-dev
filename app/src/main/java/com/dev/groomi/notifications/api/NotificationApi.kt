package com.dev.groomi.notifications.api

import com.dev.groomi.notifications.dto.MarkAsReadRequest
import com.dev.groomi.notifications.dto.MarkAsReadResponse
import com.dev.groomi.notifications.dto.ReadNotificationResponse
import com.dev.groomi.notifications.dto.ReadNotificationsRequest
import com.dev.groomi.notifications.dto.ReadNotificationsResponse
import com.dev.groomi.shared.network.ApiResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface NotificationApi {

    @POST("notifications/read-notifications")
    suspend fun readNotifications(
        @Body request: ReadNotificationsRequest
    ): ApiResponse<ReadNotificationsResponse>

    @POST("notifications/mark-as-read")
    suspend fun markAsRead(
        @Body request: MarkAsReadRequest
    ): ApiResponse<MarkAsReadResponse>


}

