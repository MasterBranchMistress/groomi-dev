package com.dev.groomi.notifications.repository

import coil.network.HttpException
import com.dev.groomi.notifications.api.NotificationApi
import com.dev.groomi.notifications.dto.MarkAsReadRequest
import com.dev.groomi.notifications.dto.ReadNotificationResponse
import com.dev.groomi.notifications.dto.ReadNotificationsRequest
import com.dev.groomi.notifications.dto.ReadNotificationsResponse
import com.dev.groomi.shared.utils.parseErrorMessage
import okio.IOException
import javax.inject.Inject

class NotificationRepository @Inject constructor(
    private val api: NotificationApi
) : NotificationRepositoryInterface {

    override suspend fun readNotifications(request: ReadNotificationsRequest): ReadNotificationsResult {
        return try{
            val request = ReadNotificationsRequest(request.groomerToken)
            val response =  api.readNotifications(request)
            ReadNotificationsResult.Success(response)
        } catch (error: HttpException){
            ReadNotificationsResult.Failure(error.message)
        } catch (error: IOException){
            ReadNotificationsResult.Failure(error.message)
        }
    }

    override suspend fun markAsRead(request: MarkAsReadRequest): MarkAsReadResult {
        return try{
            val request = MarkAsReadRequest(request.notificationId)
            val response =  api.markAsRead(request)
            MarkAsReadResult.Success(response)
        } catch (error: HttpException){
            MarkAsReadResult.Failure(error.message)
        } catch (error: IOException){
            MarkAsReadResult.Failure(error.message)
        }
    }
}

