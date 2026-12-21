package com.dev.groomi.appointment.dto.read

import java.util.UUID

data class ReadAppointmentRequest(
    val appointmentId: UUID?,
    val groomerToken: String
)
