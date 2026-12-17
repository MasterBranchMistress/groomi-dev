package com.dev.groomi.business.api

import com.dev.groomi.business.dto.read.ReadGroomerDropdownOptionsRequest
import com.dev.groomi.business.dto.read.ReadGroomerDropdownOptionsResponse
import com.dev.groomi.shared.network.ApiResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface BusinessApi {

    @POST("businesses/read-business-members")
    suspend fun readGroomerDropdownOptions(
        @Body request: ReadGroomerDropdownOptionsRequest
    ): ApiResponse<ReadGroomerDropdownOptionsResponse>
}

