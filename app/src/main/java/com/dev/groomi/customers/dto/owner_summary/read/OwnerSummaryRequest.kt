package com.dev.groomi.customers.dto.owner_summary.read

import java.util.UUID

data class OwnerSummaryRequest (val ownerId: UUID?, val groomerToken: String)


