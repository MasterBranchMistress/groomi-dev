package com.dev.groomi.employees.api

import com.dev.groomi.employees.dto.create.CreateEmployeeRequest
import com.dev.groomi.employees.dto.create.CreateEmployeeResponse
import com.dev.groomi.employees.dto.delete.DeleteEmployeeRequest
import com.dev.groomi.employees.dto.delete.DeleteEmployeeResponse
import com.dev.groomi.employees.dto.read.ReadEmployeeRequest
import com.dev.groomi.employees.dto.read.ReadEmployeeResponse
import com.dev.groomi.employees.dto.update.UpdateEmployeeRequest
import com.dev.groomi.employees.dto.update.UpdateEmployeeResponse
import com.dev.groomi.shared.network.ApiResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface EmployeeApi {

    @POST("user/read-user")
    suspend fun readEmployee(
        @Body request: ReadEmployeeRequest
    ): ApiResponse<ReadEmployeeResponse>

    @POST("user/create-user")
    suspend fun createEmployee(
        @Body request: CreateEmployeeRequest
    ): ApiResponse<CreateEmployeeResponse>

    @POST("user/update-employee")
    suspend fun updateEmployee(
        @Body request: UpdateEmployeeRequest
    ): ApiResponse<UpdateEmployeeResponse>

    @POST("user/delete-user")
    suspend fun deleteEmployee(
        @Body request: DeleteEmployeeRequest
    ): ApiResponse<DeleteEmployeeResponse>




}

