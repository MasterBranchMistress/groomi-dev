package com.dev.groomi.user.repository

import com.dev.groomi.shared.network.ApiResponse
import com.dev.groomi.user.dto.change_password.LoggedInPasswordChangeRequest
import com.dev.groomi.user.dto.change_password.LoggedInPasswordChangeResponse
import com.dev.groomi.user.dto.update.UpdateUserRequest
import com.dev.groomi.user.dto.update.UpdateUserResponse


sealed interface UpdateUserResult {
    data class Success(val data: UpdateUserResponse) : UpdateUserResult
    data class Failure(val error: String) : UpdateUserResult
}

sealed interface ChangePasswordResult {
    data class Success(val data: ApiResponse<LoggedInPasswordChangeResponse>): ChangePasswordResult
    data class Failure(val error: String): ChangePasswordResult
}

interface UserRepositoryInterface {
    suspend fun updateUser(
        request: UpdateUserRequest
    ): UpdateUserResult

    suspend fun changePassword(
        request: LoggedInPasswordChangeRequest
    ): ChangePasswordResult
}

