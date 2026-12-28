package com.dev.groomi.business.dto.update

import java.util.UUID

data class UpdateBusinessRequest(
    val businessId: UUID,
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
    val groomerToken: String
)

//UUID businessId;
//UUID businessGroupId;
//String name;
//String email;
//String phoneNumber;
//String addressLine1;
//String addressLine2;
//String city;
//String state;
//String postalCode;
//String country;
//String businessLogo;
//String groomerToken;


