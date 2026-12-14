package com.dev.groomi.appointment.dto.read

import java.util.UUID

data class ReadAllAppointmentsRequest(
    val businessId: UUID?,
    val groomerToken: String
)