package com.dev.groomi.employees.dto.dropdown

import java.util.UUID

data class BusinessDropdownOption(
    val id: UUID,
    val businessName: String,
    val businessLogo: String?
)
