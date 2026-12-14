package com.dev.groomi.appointment.dto.read

import com.dev.groomi.dashboard.dto.dashboard_summary.AppointmentStatus
import com.dev.groomi.services.dto.read.ReadServiceResponse
import java.util.UUID

data class ReadAppointmentResponse(
    val id: UUID,
    val business: UUID,
    val assignedGroomer:UUID,
    val customerId: UUID,
    val petId: UUID,
    val serviceIds: List<ReadServiceResponse>,
    val appointmentDate: String,
    val endDate: String,
    val notes: String,
    val cancellationReason: String,
    val appointmentStatus: AppointmentStatus
)

//UUID id,
//UUID business,
//UUID assignedGroomer,
//UUID customerId,
//UUID petId,
//List<ReadServiceResponse> serviceIds,
//LocalDateTime appointmentDate,
//LocalDateTime endDate,
//String notes,
//String cancellationReason,
//AppointmentStatus appointmentStatus


