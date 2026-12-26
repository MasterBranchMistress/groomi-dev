package com.dev.groomi.business.dto.read

import java.util.UUID


data class ReadAllBusinessesRequest(
    val businessGroupId: UUID,
    val groomerToken: String
)