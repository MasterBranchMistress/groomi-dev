package com.dev.groomi.employees.dto.create

import com.dev.groomi.shared.enums.UserType
import java.util.UUID

data class CreateEmployeeRequest(
    val firstName: String,
    val lastName: String,
    val email: String,
    val phoneNumber: String?,
    val photoUrl: String?,
    val businessId: UUID,
    val userType: UserType,
    val groomerToken: String
)

//String firstName;
//String lastName;
//String email;
//String phoneNumber;
//String photoUrl;
//UUID businessId;
//UserType userType;
//String groomerToken;


