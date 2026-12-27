package com.dev.groomi.business.repository

import com.dev.groomi.business.dto.create.CreateBusinessRequest
import com.dev.groomi.business.dto.create.CreateBusinessResponse
import com.dev.groomi.business.dto.read.ReadAllBusinessesResponse
import com.dev.groomi.business.dto.read.ReadBusinessResponse
import com.dev.groomi.business.dto.read.ReadGroomerDropdownOptionsResponse
import com.dev.groomi.shared.network.ApiResponse
import java.util.UUID


sealed interface ReadGroomerDropdownResult{
    data class Success(
        val data: ApiResponse<ReadGroomerDropdownOptionsResponse>
    ): ReadGroomerDropdownResult
    data class Failure(val error: String): ReadGroomerDropdownResult
}

sealed interface  ReadBusinessResult{
    data class Success(
        val data: ApiResponse<ReadBusinessResponse>
    ): ReadBusinessResult
    data class Failure(val error: String): ReadBusinessResult
}

sealed interface ReadAllBusinessesResult{
    data class Success(
        val data: ApiResponse<ReadAllBusinessesResponse>
    ): ReadAllBusinessesResult
    data class Failure(val error: String): ReadAllBusinessesResult
}

sealed interface CreateBusinessResult{
    data class Success(
        val data: ApiResponse<CreateBusinessResponse>
    ): CreateBusinessResult
    data class Failure(val error: String): CreateBusinessResult
}






interface BusinessRepositoryInterface {
    suspend fun readGroomerDropdownOptions(
        businessGroupId: UUID?): ReadGroomerDropdownResult

    suspend fun readBusiness(
        businessId: UUID
    ): ReadBusinessResult

    suspend fun readAllBusinesses(
        businessGroupId: UUID
    ): ReadAllBusinessesResult

    suspend fun createBusiness(
        request: CreateBusinessRequest
    ): CreateBusinessResult
}

