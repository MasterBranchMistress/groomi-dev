package com.dev.groomi.customers.dto.owner_summary.delete

import java.util.UUID


data class DeleteCustomerRequest(
    val ownerId: UUID?,
    val groomerToken: String
)