package com.dev.groomi.employees.dto.read

import com.dev.groomi.shared.enums.UserType
import java.util.UUID

data class ReadEmployeeResponse(
    val userId: UUID,
    val firstName: String,
    val lastName: String,
    val email: String,
    val phoneNumber: String?,
    val photoUrl: String?,
    val businessGroupId: UUID,
    val businessId: UUID,
    val businessGroupName: String,
    val businessName: String,
    val userType: UserType
)
//UUID userId,
//String firstName,
//String lastName,
//String email,
//String phoneNumber,
//String photoUrl,
//UUID businessGroupId,
//UUID businessId,
//String businessGroupName,
//String businessName,
//ThemePreference themePreference,
//UserType userType


