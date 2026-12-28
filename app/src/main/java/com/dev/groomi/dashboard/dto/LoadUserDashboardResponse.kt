package com.dev.groomi.dashboard.dto

import com.dev.groomi.shared.enums.ThemePreference
import com.dev.groomi.shared.enums.UserType
import java.util.UUID

data class LoadUserDashboardResponse(
    val userId: UUID,
    val firstName: String,
    val lastName: String,
    val email: String,
    val phoneNumber: String,
    val photoUrl: String,
    val businessGroupId: UUID,
    val businessId: UUID,
    val businessGroupName: String,
    val businessName: String,
    val themePreference: ThemePreference,
    val userType: UserType,
    val emailVerified: Boolean
)
//String firstName,
//String lastName,
//String email,
//String photoUrl,
//UUID businessGroupId,
//UUID businessId,
//String businessGroupName,
//String businessName,
//UserType userType,
//Boolean emailVerified


