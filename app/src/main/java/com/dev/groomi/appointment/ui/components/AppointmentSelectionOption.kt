package com.dev.groomi.appointment.ui.components

import java.math.BigDecimal
import java.util.UUID

data class AppointmentServiceOption(
    val serviceId: UUID,
    val name: String,
    val price:  BigDecimal,
    val durationMinutes: Int
)