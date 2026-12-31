package com.dev.groomi.appointment.repository

import com.dev.groomi.appointment.dto.create.CreateAppointmentRequest
import com.dev.groomi.appointment.dto.create.CreateAppointmentResponse
import com.dev.groomi.appointment.dto.read.ReadAllAppointmentsResponse
import com.dev.groomi.appointment.dto.read.ReadAppointmentRequest
import com.dev.groomi.appointment.dto.read.ReadAppointmentResponse
import com.dev.groomi.appointment.dto.read.ReadEmployeeAppointmentsRequest
import com.dev.groomi.appointment.dto.read.ReadEmployeeAppointmentsResponse
import com.dev.groomi.appointment.dto.update.UpdateAppointmentRequest
import com.dev.groomi.appointment.dto.update.UpdateAppointmentResponse
import com.dev.groomi.shared.network.ApiResponse
import java.time.LocalDateTime
import java.util.UUID


sealed interface CreateAppointmentResult {
    data class Success(
        val data: ApiResponse<CreateAppointmentResponse>
    ) : CreateAppointmentResult

    data class Failure(val error: String) : CreateAppointmentResult
}

sealed interface ReadAllAppointmentsResult {
    data class Success(
        val data: ApiResponse<ReadAllAppointmentsResponse>
    ) : ReadAllAppointmentsResult

    data class Failure(val error: String) : ReadAllAppointmentsResult
}

sealed interface UpdateAppointmentResult {
    data class Success(
        val data: ApiResponse<UpdateAppointmentResponse>
    ) : UpdateAppointmentResult

    data class Failure(val error: String) : UpdateAppointmentResult
}
sealed interface ReadAppointmentResult {
    data class Success(
        val data: ApiResponse<ReadAppointmentResponse>
    ) : ReadAppointmentResult

    data class Failure(val error: String) : ReadAppointmentResult
}

sealed interface ReadEmployeeScheduleResult {
    data class Success(
        val data: ApiResponse<ReadEmployeeAppointmentsResponse>
    ): ReadEmployeeScheduleResult
    data class  Failure(val error: String): ReadEmployeeScheduleResult
}




interface AppointmentRepositoryInterface {
    suspend fun createAppointment(
        request: CreateAppointmentRequest
    ): CreateAppointmentResult

    suspend fun readAllAppointments(
        businessId: UUID?,
    ): ReadAllAppointmentsResult

    suspend fun updateAppointment(
        request: UpdateAppointmentRequest,
    ): UpdateAppointmentResult

    suspend fun readAppointment(
        appointmentId: UUID?,
    ): ReadAppointmentResult

    suspend fun readEmployeeSchedule(
        employeeId: UUID
    ): ReadEmployeeScheduleResult

}

