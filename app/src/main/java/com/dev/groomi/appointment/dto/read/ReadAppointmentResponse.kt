package com.dev.groomi.appointment.dto.read

import java.math.BigDecimal
import java.util.UUID

data class ReadAppointmentResponse(
    val id: UUID,
    val business: AppointmentBusinessResponse,
    val assignedGroomer: String?,
    val groomerName: String?,
    val customer: AppointmentCustomerResponse,
    val pet: AppointmentPetResponse,
    val serviceIds: List<AppointmentServiceResponse>,
    val appointmentDate: String,
    val endDate: String,
    val notes: String?,
    val cancellationReason: String?,
    val appointmentStatus: String
)

data class AppointmentBusinessResponse(
    val id: UUID,
    val businessGroupId: UUID,
    val name: String,
    val addressLine1: String?,
    val addressLine2: String?,
    val city: String?,
    val state: String?,
    val postalCode: String?,
    val country: String?,
    val email: String?,
    val phone: String?,
    val createdAt: String?,
    val updatedAt: String?
)
data class AppointmentCustomerResponse(
    val id: UUID,
    val businessGroupId: UUID,
    val firstName: String,
    val lastName: String,
    val email: String?,
    val phoneNumber: String?,
    val photoUrl: String?,
    val createdAt: String?,
    val updatedAt: String?
)

data class AppointmentPetResponse(
    val id: UUID,
    val customerId: UUID,
    val businessGroupId: UUID,
    val name: String,
    val breed: String?,
    val species: String,
    val gender: String?,
    val dateOfBirth: String?,
    val notes: String?,
    val photoUrl: String?,
    val weight: Double?,
    val createdAt: String?,
    val updatedAt: String?
)

data class AppointmentServiceResponse(
    val serviceId: UUID,
    val name: String,
    val description: String?,
    val price: BigDecimal,
    val duration: Int,
    val isActive: Boolean,
    val createdAt: String?,
    val updatedAt: String?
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


