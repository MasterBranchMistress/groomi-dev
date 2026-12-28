package com.dev.groomi.user.api

import com.dev.groomi.shared.network.ApiResponse
import com.dev.groomi.user.dto.update.UpdateUserRequest
import com.dev.groomi.user.dto.update.UpdateUserResponse
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.PUT

interface UserApi {

    @POST("user/update-user")
    suspend fun updateUser(
        @Body request: UpdateUserRequest
    ): ApiResponse<UpdateUserResponse>

}

