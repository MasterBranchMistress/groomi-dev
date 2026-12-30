package com.dev.groomi.employees.dto.update

import com.dev.groomi.shared.enums.UserType
import java.util.UUID

data class UpdateEmployeeRequest(
    val employeeId: UUID,
    val firstName: String,
    val lastName: String,
    val email:String,
    val phoneNumber: String?,
    val businessId: UUID,
    val userType: UserType,
    val groomerToken: String
)

//UUID employeeId;
//String firstName;
//String lastName;
//String email;
//String phoneNumber;
//UUID businessGroupId;
//UUID businessId;
//UserType userType;
//String groomerToken;




