package com.dev.groomi.customers.api

import com.dev.groomi.customers.dto.owner_summary.add.AddCustomerRequest
import com.dev.groomi.customers.dto.owner_summary.add.AddCustomerResponse
import com.dev.groomi.customers.dto.owner_summary.delete.DeleteCustomerRequest
import com.dev.groomi.customers.dto.owner_summary.delete.DeleteCustomerResponse
import com.dev.groomi.customers.dto.owner_summary.read.GetAllCustomersRequest
import com.dev.groomi.customers.dto.owner_summary.read.GetAllCustomersResponse
import com.dev.groomi.customers.dto.owner_summary.read.OwnerSummaryRequest
import com.dev.groomi.customers.dto.owner_summary.read.OwnerSummaryResponse
import com.dev.groomi.customers.dto.owner_summary.update.UpdateCustomerRequest
import com.dev.groomi.customers.dto.owner_summary.update.UpdateCustomerResponse
import com.dev.groomi.shared.network.ApiResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface OwnerApi {

    @POST("customer/read-customer")
    suspend fun readPetOwner(
        @Body request: OwnerSummaryRequest
    ): ApiResponse<OwnerSummaryResponse>

    @POST("customer/all-customers")
    suspend fun readAllPetOwners(
        @Body request: GetAllCustomersRequest
    ): ApiResponse<GetAllCustomersResponse>

    @POST("customer/create-customer")
    suspend fun addCustomer(
        @Body request: AddCustomerRequest
    ): ApiResponse<AddCustomerResponse>

    @POST("customer/delete-customer")
    suspend fun deleteCustomer(
        @Body request: DeleteCustomerRequest
    ): ApiResponse<DeleteCustomerResponse>

    @POST("customer/update-customer")
    suspend fun updateCustomer(
        @Body request: UpdateCustomerRequest
    ): ApiResponse<UpdateCustomerResponse>




}