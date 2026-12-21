package com.dev.groomi.appointment.dto.update

import com.dev.groomi.dashboard.dto.dashboard_summary.AppointmentStatus
import com.dev.groomi.services.dto.read.ReadServiceResponse
import java.util.UUID

data class UpdateAppointmentRequest(
    val appointmentId: UUID?,
    val customerId: UUID?,
    val petId: UUID?,
    val assignedGroomerId: UUID?,
    val serviceIds: List<UUID>,
    val appointmentDate: String,
    val endDate: String,
    val notes: String,
    val cancellationReason: String?,
    val appointmentStatus: AppointmentStatus,
    val groomerToken: String
)


