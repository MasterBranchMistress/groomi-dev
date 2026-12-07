package com.dev.groomi.services.dto.read

import java.util.UUID

data class ReadServiceRequest(
    val serviceId: UUID,
    val groomerToken: String
) {
}