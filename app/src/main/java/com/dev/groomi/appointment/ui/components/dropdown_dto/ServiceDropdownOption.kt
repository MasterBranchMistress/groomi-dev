package com.dev.groomi.appointment.ui.components.dropdown_dto

import java.util.UUID

data class ServiceDropdownOption(
    val id: UUID,
    val name: String,
    val description: String
)
