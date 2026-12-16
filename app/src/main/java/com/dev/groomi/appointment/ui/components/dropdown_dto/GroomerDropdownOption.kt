package com.dev.groomi.appointment.ui.components.dropdown_dto

import com.dev.groomi.shared.enums.UserType
import java.util.UUID

data class GroomerDropdownOption(
    val memberId: UUID,
    val userId: UUID,
    val firstName: String,
    val lastName: String,
    val role: UserType
)
