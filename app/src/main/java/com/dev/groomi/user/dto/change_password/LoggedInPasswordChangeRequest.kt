package com.dev.groomi.user.dto.change_password

data class LoggedInPasswordChangeRequest(
    val currentPassword: String,
    val newPassword: String,
    val confirmPassword: String,
    val groomerToken: String
)
