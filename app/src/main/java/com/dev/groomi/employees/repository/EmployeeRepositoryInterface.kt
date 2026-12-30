package com.dev.groomi.employees.repository

import com.dev.groomi.appointment.repository.CreateAppointmentResult
import com.dev.groomi.employees.dto.create.CreateEmployeeRequest
import com.dev.groomi.employees.dto.create.CreateEmployeeResponse
import com.dev.groomi.employees.dto.read.ReadEmployeeResponse
import com.dev.groomi.shared.network.ApiResponse
import java.util.UUID


sealed interface ReadEmployeeResult{
    data class Success(val data: ApiResponse<ReadEmployeeResponse>): ReadEmployeeResult
    data class Failure(val error: String): ReadEmployeeResult
}

sealed interface CreateEmployeeResult {
    data class Success(val data: ApiResponse<CreateEmployeeResponse>): CreateEmployeeResult
    data class Failure(val error: String): CreateEmployeeResult
}

interface EmployeeRepositoryInterface {
    suspend fun onReadEmployee(
        userId: UUID,
        groomerToken: String
    ): ReadEmployeeResult

    suspend fun onCreateEmployee(
        request: CreateEmployeeRequest
    ): CreateEmployeeResult
}

