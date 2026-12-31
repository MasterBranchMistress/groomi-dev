package com.dev.groomi.employees.dto.delete

import java.util.UUID

data class DeleteEmployeeRequest(
    val userId: UUID,
    val groomerToken: String
)

//UUID userId;
//String groomerToken;


