package com.dev.groomi.employees.repository

import com.dev.groomi.appointment.repository.CreateAppointmentResult
import com.dev.groomi.employees.dto.create.CreateEmployeeRequest
import com.dev.groomi.employees.dto.create.CreateEmployeeResponse
import com.dev.groomi.employees.dto.delete.DeleteEmployeeRequest
import com.dev.groomi.employees.dto.delete.DeleteEmployeeResponse
import com.dev.groomi.employees.dto.read.ReadEmployeeResponse
import com.dev.groomi.employees.dto.update.UpdateEmployeeRequest
import com.dev.groomi.employees.dto.update.UpdateEmployeeResponse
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

sealed interface  UpdateEmployeeResult {
    data class Success(val data: ApiResponse<UpdateEmployeeResponse>): UpdateEmployeeResult
    data class Failure(val error: String): UpdateEmployeeResult
}


sealed interface DeleteEmployeeResult {
    data class Success(val data: ApiResponse<DeleteEmployeeResponse>): DeleteEmployeeResult
    data class Failure(val error: String): DeleteEmployeeResult
}



interface EmployeeRepositoryInterface {
    suspend fun onReadEmployee(
        userId: UUID,
        groomerToken: String
    ): ReadEmployeeResult

    suspend fun onCreateEmployee(
        request: CreateEmployeeRequest
    ): CreateEmployeeResult

    suspend fun onUpdateEmployee(
        request: UpdateEmployeeRequest,
    ): UpdateEmployeeResult

    suspend fun onDeleteEmployee(
        request: DeleteEmployeeRequest
    ): DeleteEmployeeResult
}

