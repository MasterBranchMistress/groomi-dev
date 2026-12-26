package com.dev.groomi.business.dto.read

import java.util.UUID

data class ReadBusinessRequest(val businessId: UUID?, val groomerToken: String)