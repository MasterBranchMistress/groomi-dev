package com.dev.groomi.employees.repository

import com.dev.groomi.employees.dto.read.ReadEmployeeResponse
import com.dev.groomi.shared.network.ApiResponse
import java.util.UUID


sealed interface ReadEmployeeResult{
    data class Success(val data: ApiResponse<ReadEmployeeResponse>): ReadEmployeeResult
    data class Failure(val error: String): ReadEmployeeResult
}

interface EmployeeRepositoryInterface {
    suspend fun onReadEmployee(
        userId: UUID,
        groomerToken: String
    ): ReadEmployeeResult
}

