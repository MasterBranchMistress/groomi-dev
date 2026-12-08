package com.dev.groomi.services.dto.delete

import java.util.UUID

data class DeleteServiceRequest(
    val serviceId: UUID,
    val groomerToken: String
) {
}