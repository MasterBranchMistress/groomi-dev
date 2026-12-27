package com.dev.groomi.business.dto.dropdown

import com.dev.groomi.shared.enums.UserType
import java.util.UUID

data class GroomerDropdownOption(
    val memberId: UUID,
    val groomerId: UUID,
    val groomerFirstName: String,
    val groomerLastName: String,
    val photoUrl: String?,
    val userType: UserType
)

//public record BusinessMemberDropdownOption(
//UUID memberId,
//UUID groomerId,
//String groomerFirstName,
//String groomerLastName,
//UserType userType
//
//) {
//}

