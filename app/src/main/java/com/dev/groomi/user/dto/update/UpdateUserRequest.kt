package com.dev.groomi.user.dto.update

import java.util.UUID

data class UpdateUserRequest(
    val userId: UUID,
    val firstName: String?,
    val lastName: String?,
    val email: String?,
    val phoneNumber: String?,
    val photoUrl: String?,
    val groomerToken: String?
)

//UUID userId;
//String firstName;
//String lastName;
//String email;
//String phoneNumber;
//String photoUrl;
//String groomerToken;


