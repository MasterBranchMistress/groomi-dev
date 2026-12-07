package com.dev.groomi.services.dto.read

import java.math.BigDecimal
import java.time.LocalDateTime
import java.util.UUID

data class ReadServiceResponse(
    val serviceId: UUID,
    val name: String,
    val description: String,
    val price: BigDecimal,
    val duration: Int,
    val isActive: Boolean,
    val createdAt: String,
    val updatedAt: String
) {
}
//
//UUID serviceId,
//String name,
//String description,
//BigDecimal price,
//Integer duration,
//Boolean isActive,
//LocalDateTime createdAt,
//LocalDateTime updatedAt

