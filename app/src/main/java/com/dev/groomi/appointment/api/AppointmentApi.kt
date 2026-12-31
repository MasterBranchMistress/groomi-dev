package com.dev.groomi.appointment.api

import com.dev.groomi.appointment.dto.create.CreateAppointmentRequest
import com.dev.groomi.appointment.dto.create.CreateAppointmentResponse
import com.dev.groomi.appointment.dto.read.ReadAllAppointmentsRequest
import com.dev.groomi.appointment.dto.read.ReadAllAppointmentsResponse
import com.dev.groomi.appointment.dto.read.ReadAppointmentRequest
import com.dev.groomi.appointment.dto.read.ReadAppointmentResponse
import com.dev.groomi.appointment.dto.read.ReadEmployeeAppointmentsRequest
import com.dev.groomi.appointment.dto.read.ReadEmployeeAppointmentsResponse
import com.dev.groomi.appointment.dto.update.UpdateAppointmentRequest
import com.dev.groomi.appointment.dto.update.UpdateAppointmentResponse
import com.dev.groomi.shared.network.ApiResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface AppointmentApi {
    @POST("appointments/create-appointment")
    suspend fun createAppointment(
        @Body request: CreateAppointmentRequest
    ): ApiResponse<CreateAppointmentResponse>

    @POST("appointments/read-all-appointments")
    suspend fun readAllAppointments(
        @Body request: ReadAllAppointmentsRequest
    ): ApiResponse<ReadAllAppointmentsResponse>

    @POST("appointments/update-appointment")
    suspend fun updateAppointment(
        @Body request: UpdateAppointmentRequest
    ): ApiResponse<UpdateAppointmentResponse>

    @POST("appointments/read-appointment")
    suspend fun readAppointment(
        @Body request: ReadAppointmentRequest
    ): ApiResponse<ReadAppointmentResponse>

    @POST("appointments/read-employee-schedule")
    suspend fun readEmployeeSchedule(
        @Body request: ReadEmployeeAppointmentsRequest
    ): ApiResponse<ReadEmployeeAppointmentsResponse>


}

