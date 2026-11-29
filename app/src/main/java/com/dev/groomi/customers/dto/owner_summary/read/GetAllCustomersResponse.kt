package com.dev.groomi.customers.dto.owner_summary.read

data class GetAllCustomersResponse(
    val customers: List<OwnerSummaryResponse>
) {
}