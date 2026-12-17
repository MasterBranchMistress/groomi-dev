package com.dev.groomi.dashboard.dto

import com.dev.groomi.shared.enums.UserType
import java.util.UUID

data class LoadUserDashboardResponse(
    val firstName: String,
    val lastName: String,
    val email: String,
    val businessGroupId: UUID,
    val businessId: UUID,
    val businessGroupName: String,
    val businessName: String,
    val userType: UserType,
    val onboardingRequired: Boolean
)
//  "firstName": "jimmie",
//
//        "lastName": "smith",
//
//        "email": "masterbranchmistress@gmail.com",
//
//        "businessGroupId": "040f32b1-beee-44c5-879a-5147241772b2",
//
//        "businessId": "211a2e38-f350-49af-ba42-5430110afad5",
//
//        "businessGroupName": "Test Grooming Workspace",
//
//        "businessName": "Test Grooming Studio",
//
//        "userType": "OWNER",
//
//        "onboardingRequired": false


