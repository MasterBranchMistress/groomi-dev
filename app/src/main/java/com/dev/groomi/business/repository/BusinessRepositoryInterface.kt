package com.dev.groomi.business.repository

import com.dev.groomi.business.dto.read.ReadGroomerDropdownOptionsResponse
import com.dev.groomi.shared.network.ApiResponse
import java.util.UUID


sealed interface ReadGroomerDropdownResult{
    data class Success(
        val data: ApiResponse<ReadGroomerDropdownOptionsResponse>
    ): ReadGroomerDropdownResult
    data class Failure(val error: String): ReadGroomerDropdownResult
}


interface BusinessRepositoryInterface {
    suspend fun readGroomerDropdownOptions(
        businessGroupId: UUID?): ReadGroomerDropdownResult
}

