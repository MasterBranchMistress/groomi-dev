package com.dev.groomi.customers.dto.owner_summary.add

import android.net.Uri

data class AddCustomerRequest(
    val firstName: String,
    val lastName: String,
    val email: String,
    val phoneNumber: String,
    val photoUrl: String,
    val groomerToken: String
)

//  "firstName": "Test",
//
//  "lastName": "Owner",
//
//  "email": "owner@gmail.com",
//
//  "phoneNumber": "777-777-7777",
//
//  "photoUrl": "https://images.unsplash.com/photo-1542583479-28899e4763ea?q=80&w=687&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=NHwxMjA3fDA%3D",

