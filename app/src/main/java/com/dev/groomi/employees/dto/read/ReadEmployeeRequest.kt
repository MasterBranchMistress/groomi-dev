package com.dev.groomi.employees.dto.read

import java.util.UUID

data class ReadEmployeeRequest(
    val userId: UUID,
    val groomerToken: String
)
