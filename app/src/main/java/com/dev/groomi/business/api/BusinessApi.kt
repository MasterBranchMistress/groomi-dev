package com.dev.groomi.business.api

import com.dev.groomi.business.dto.create.CreateBusinessRequest
import com.dev.groomi.business.dto.create.CreateBusinessResponse
import com.dev.groomi.business.dto.delete.DeleteBusinessRequest
import com.dev.groomi.business.dto.delete.DeleteBusinessResponse
import com.dev.groomi.business.dto.read.ReadAllBusinessesRequest
import com.dev.groomi.business.dto.read.ReadAllBusinessesResponse
import com.dev.groomi.business.dto.read.ReadBusinessRequest
import com.dev.groomi.business.dto.read.ReadBusinessResponse
import com.dev.groomi.business.dto.read.ReadGroomerDropdownOptionsRequest
import com.dev.groomi.business.dto.read.ReadGroomerDropdownOptionsResponse
import com.dev.groomi.business.dto.update.UpdateBusinessRequest
import com.dev.groomi.business.dto.update.UpdateBusinessResponse
import com.dev.groomi.business.repository.CreateBusinessResult
import com.dev.groomi.shared.network.ApiResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface BusinessApi {

    @POST("businesses/read-business-members")
    suspend fun readGroomerDropdownOptions(
        @Body request: ReadGroomerDropdownOptionsRequest
    ): ApiResponse<ReadGroomerDropdownOptionsResponse>

    @POST("businesses/read-all-businesses")
    suspend fun readAllBusinesses(
        @Body request: ReadAllBusinessesRequest
    ): ApiResponse<ReadAllBusinessesResponse>

    @POST("businesses/read-business")
    suspend fun readBusiness(
        @Body request: ReadBusinessRequest
    ): ApiResponse<ReadBusinessResponse>

    @POST("businesses/create-business")
    suspend fun createBusiness(
        @Body request: CreateBusinessRequest
    ): ApiResponse<CreateBusinessResponse>

    @POST("businesses/update-business")
    suspend fun updateBusiness(
        @Body request: UpdateBusinessRequest
    ): ApiResponse<UpdateBusinessResponse>


    @POST("businesses/delete-business")
    suspend fun deleteBusiness(
        @Body request: DeleteBusinessRequest
    ): ApiResponse<DeleteBusinessResponse>



}

