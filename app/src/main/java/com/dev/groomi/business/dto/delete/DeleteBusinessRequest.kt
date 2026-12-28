package com.dev.groomi.business.dto.delete

import java.util.UUID

data class DeleteBusinessRequest(
    val businessId: UUID,
    val groomerToken: String
)
