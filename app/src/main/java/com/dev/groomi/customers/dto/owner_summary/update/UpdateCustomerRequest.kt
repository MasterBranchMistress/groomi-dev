package com.dev.groomi.customers.dto.owner_summary.update

import android.net.Uri
import java.util.UUID


data class UpdateCustomerRequest(
    val ownerId: UUID?,
    val customer: Customer,
    val groomerToken: String
)

data class Customer(
    val firstName: String,
    val lastName: String,
    val email: String,
    val phoneNumber: String,
    val photoUrl: String?
)