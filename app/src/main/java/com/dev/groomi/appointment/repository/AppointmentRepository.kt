package com.dev.groomi.appointment.repository

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import com.dev.groomi.appointment.api.AppointmentApi
import com.dev.groomi.appointment.dto.create.CreateAppointmentRequest
import com.dev.groomi.appointment.dto.read.ReadAllAppointmentsRequest
import com.dev.groomi.shared.local.auth.TokenManager
import com.dev.groomi.shared.utils.parseErrorMessage
import retrofit2.HttpException
import java.io.IOException
import java.time.LocalDateTime
import java.util.UUID
import javax.inject.Inject

class AppointmentRepository @Inject constructor(
    private val api: AppointmentApi,
    private val tokenManager: TokenManager
) : AppointmentRepositoryInterface {

    @RequiresApi(Build.VERSION_CODES.O)
    override suspend fun createAppointment(
        businessId: UUID?,
        customerId: UUID?,
        petId: UUID,
        assignedGroomerId: UUID?,
        serviceIds: List<UUID>?,
        appointmentDate: LocalDateTime?,
        endDate: LocalDateTime,
        notes: String
    ): CreateAppointmentResult {
        return try {
            val response = api.createAppointment(
                CreateAppointmentRequest(
                    businessId,
                    customerId,
                    petId,
                    assignedGroomerId,
                    serviceIds,
                    appointmentDate.toString(),
                    appointmentDate.toString(),
                    notes,
                    tokenManager.getToken().toString()
                )
            )
            Log.d("CREATE_APP_RESPONSE: ", response.toString())
            CreateAppointmentResult.Success(
                response
            )
        } catch (error: HttpException) {
            val errorResponse = parseErrorMessage(error)
            Log.d("CREATE_APP_RESPONSE: ", errorResponse)
            CreateAppointmentResult.Failure(errorResponse)
            CreateAppointmentResult.Failure(
                "Network Unavailable. Check your internet connection and try again."
            )
        }
    }

    override suspend fun readAllAppointments(
        businessId: UUID?
    ): ReadAllAppointmentsResult {
        return try {
            val response = api.readAllAppointments(
                ReadAllAppointmentsRequest(
                    businessId,
                    tokenManager.getToken().toString()
                )
            )
            ReadAllAppointmentsResult.Success(response)
        } catch (
            error: HttpException
        ) {
            ReadAllAppointmentsResult.Failure(parseErrorMessage(error))
        } catch (error: IOException) {
            ReadAllAppointmentsResult.Failure(
                "Network Unavailable. Check your internet connection and try again."
            )
        }
    }
}

