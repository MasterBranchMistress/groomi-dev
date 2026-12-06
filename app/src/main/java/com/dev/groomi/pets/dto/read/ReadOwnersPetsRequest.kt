package com.dev.groomi.pets.dto.read

import java.util.UUID

data class ReadOwnersPetsRequest(val customerId: UUID?, val groomerToken: String)