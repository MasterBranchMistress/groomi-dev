package com.dev.groomi.appointment.repository

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import com.dev.groomi.appointment.api.AppointmentApi
import com.dev.groomi.appointment.dto.create.CreateAppointmentRequest
import com.dev.groomi.appointment.dto.read.ReadAllAppointmentsRequest
import com.dev.groomi.appointment.dto.read.ReadAppointmentRequest
import com.dev.groomi.appointment.dto.read.ReadEmployeeAppointmentsRequest
import com.dev.groomi.appointment.dto.read.ReadEmployeeAppointmentsResponse
import com.dev.groomi.appointment.dto.update.UpdateAppointmentRequest
import com.dev.groomi.shared.local.auth.TokenManager
import com.dev.groomi.shared.utils.parseErrorMessage
import retrofit2.HttpException
import java.io.IOException
import java.util.UUID
import javax.inject.Inject

class AppointmentRepository @Inject constructor(
    private val api: AppointmentApi,
    private val tokenManager: TokenManager
) : AppointmentRepositoryInterface {

    @RequiresApi(Build.VERSION_CODES.O)
    override suspend fun createAppointment(
        request: CreateAppointmentRequest
    ): CreateAppointmentResult {
        return try {
            val response = api.createAppointment(
                CreateAppointmentRequest(
                    request.businessId,
                    request.customerId,
                    request.petId,
                    request.assignedGroomerId,
                    request.serviceIds,
                    request.appointmentDate,
                    request.endDate,
                    request.notes,
                    tokenManager.getToken().toString()
                )
            )
            Log.d("CREATE_APP_RESPONSE: ", response.toString())
            CreateAppointmentResult.Success(
                response
            )
        } catch (error: HttpException) {
            val errorResponse = parseErrorMessage(error)
            Log.d("CREATE_APP_RESPONSE ERR: ", errorResponse)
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

    override suspend fun updateAppointment(request: UpdateAppointmentRequest): UpdateAppointmentResult {
        return try{
            val response = api.updateAppointment(
                UpdateAppointmentRequest(
                    request.appointmentId,
                    request.customerId,
                    request.petId,
                    request.assignedGroomerId,
                    request.serviceIds,
                    request.appointmentDate,
                    request.endDate,
                    request.notes,
                    request.cancellationReason,
                    request.appointmentStatus,
                    tokenManager.getToken().toString()
                )
            )
            UpdateAppointmentResult.Success(response)
        }catch (
            error: HttpException
        ) {
            UpdateAppointmentResult.Failure(parseErrorMessage(error))
        } catch (error: IOException) {
            UpdateAppointmentResult.Failure(
                "Network Unavailable. Check your internet connection and try again."
            )
        }


    }

    override suspend fun readAppointment(appointmentId: UUID?): ReadAppointmentResult {
        return try {
            val response = api.readAppointment(
                ReadAppointmentRequest(
                    appointmentId,
                    tokenManager.getToken().toString()
                )
            )
            ReadAppointmentResult.Success(response)
        }catch (
            error: HttpException
        ) {
            ReadAppointmentResult.Failure(parseErrorMessage(error))
        } catch (error: IOException) {
            ReadAppointmentResult.Failure(
                "Network Unavailable. Check your internet connection and try again."
            )
        }
    }

    override suspend fun readEmployeeSchedule(employeeId: UUID): ReadEmployeeScheduleResult {
        return try{
            val request = ReadEmployeeAppointmentsRequest(employeeId, tokenManager.getToken().toString())
            val response =  api.readEmployeeSchedule(request)
            ReadEmployeeScheduleResult.Success(response)
        } catch (
            error: HttpException
        ) {
            ReadEmployeeScheduleResult.Failure(parseErrorMessage(error))
        } catch (error: IOException) {
            ReadEmployeeScheduleResult.Failure(
                "Network Unavailable. Check your internet connection and try again."
            )
        }
    }
}

