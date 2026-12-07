package com.dev.groomi.dashboard.dto

import java.util.UUID

data class LoadUserDashboardResponse(
    val firstName: String,
    val lastName: String,
    val email: String,
    val businessId: UUID
)
