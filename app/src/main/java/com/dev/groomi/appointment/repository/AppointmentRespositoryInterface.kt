package com.dev.groomi.appointment.repository

import com.dev.groomi.appointment.dto.create.CreateAppointmentRequest
import com.dev.groomi.appointment.dto.create.CreateAppointmentResponse
import com.dev.groomi.appointment.dto.read.ReadAllAppointmentsResponse
import com.dev.groomi.shared.network.ApiResponse
import java.time.LocalDateTime
import java.util.UUID


sealed interface CreateAppointmentResult{
    data class Success(
        val data: ApiResponse<CreateAppointmentResponse>
    ): CreateAppointmentResult
    data class Failure(val error: String): CreateAppointmentResult
}

sealed interface ReadAllAppointmentsResult {
    data class Success(
        val data: ApiResponse<ReadAllAppointmentsResponse>
    ) : ReadAllAppointmentsResult
    data class Failure(val error: String) : ReadAllAppointmentsResult
}


    interface AppointmentRepositoryInterface {
    suspend fun createAppointment(
        request: CreateAppointmentRequest
        ): CreateAppointmentResult

    suspend fun readAllAppointments(
        businessId: UUID?,
    ): ReadAllAppointmentsResult
}

