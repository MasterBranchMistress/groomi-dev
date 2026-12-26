package com.dev.groomi.user.repository

import com.dev.groomi.user.dto.update.UpdateUserRequest
import com.dev.groomi.user.dto.update.UpdateUserResponse


sealed interface UpdateUserResult {
    data class Success(val data: UpdateUserResponse) : UpdateUserResult
    data class Failure(val error: String) : UpdateUserResult
}

interface UserRepositoryInterface {
    suspend fun updateUser(
        request: UpdateUserRequest
    ): UpdateUserResult
}

