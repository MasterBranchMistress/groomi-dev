package com.dev.groomi.customers.dto.owner_summary.read

import java.util.UUID

data class OwnerSummaryResponse(
    val id: UUID,
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
   val email: String,
    val photoUrl: String,
    val groomerId: UUID
)

