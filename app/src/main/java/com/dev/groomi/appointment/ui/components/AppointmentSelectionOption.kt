package com.dev.groomi.appointment.ui.components

import java.util.UUID

data class AppointmentServiceOption(
    val serviceId: UUID,
    val name: String,
    val durationMinutes: Int
)