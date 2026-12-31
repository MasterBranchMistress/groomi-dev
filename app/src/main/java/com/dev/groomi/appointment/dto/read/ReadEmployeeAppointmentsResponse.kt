package com.dev.groomi.appointment.dto.read

data class ReadEmployeeAppointmentsResponse(
    val employeeAppointments: List<ReadAppointmentResponse> = emptyList()
)
