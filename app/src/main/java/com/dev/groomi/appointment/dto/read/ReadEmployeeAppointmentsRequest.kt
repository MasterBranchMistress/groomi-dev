package com.dev.groomi.appointment.dto.read

import java.util.UUID

data class ReadEmployeeAppointmentsRequest(
    var employeeId: UUID? = null,
    var groomerToken: String? = null
)


