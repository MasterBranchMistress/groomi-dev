package com.dev.groomi.appointment.dto.create

import java.time.LocalDateTime
import java.util.UUID

data class CreateAppointmentRequest(
    val businessId: UUID?,
    val customerId: UUID?,
    val petId: UUID,
    val assignedGroomerId: UUID?,
    val serviceIds: List<UUID>?,
    val appointmentDate: String?,
    val endDate: String?,
    val notes: String,
    val groomerToken: String
)

//@Getter
//@Setter
//public class CreateAppointmentRequest {
//    private UUID businessId;
//    private UUID customerId;
//    private UUID petId;
//    private UUID assignedGroomerId;
//    private List<UUID> serviceIds;
//    private LocalDateTime appointmentDate;
//    private LocalDateTime endDate;
//    private String notes;
//    private String groomerToken;
//}

