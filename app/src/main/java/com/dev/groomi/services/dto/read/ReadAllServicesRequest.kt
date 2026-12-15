package com.dev.groomi.services.dto.read

import java.util.UUID

data class ReadAllServicesRequest(
    val businessId: UUID?,
    val groomerToken: String
) {
}