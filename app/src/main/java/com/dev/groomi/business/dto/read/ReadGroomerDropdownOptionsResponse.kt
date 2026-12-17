package com.dev.groomi.business.dto.read

import com.dev.groomi.business.dto.dropdown.GroomerDropdownOption

data class ReadGroomerDropdownOptionsResponse(
    val message: String,
    val groomerList: List<GroomerDropdownOption>
)
