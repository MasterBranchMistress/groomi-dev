package com.dev.groomi.business.dto.read

import com.dev.groomi.business.dto.dropdown.GroomerDropdownOption
import java.util.UUID

data class ReadBusinessResponse(
    val id: UUID,
    val businessGroupId: UUID,
    val name: String,
    val email: String,
    val phoneNumber: String?,
    val addressLine1: String?,
    val addressLine2: String?,
    val city: String?,
    val state: String?,
    val postalCode: String?,
    val country: String?,
    val businessLogo: String?,
    val memberList: List<GroomerDropdownOption>
)

//UUID id,
//UUID businessGroupId,
//String name,
//String email,
//String phoneNumber,
//String addressLine1,
//String addressLine2,
//String city,
//String state,
//String postalCode,
//String country,
//String businessLogo

