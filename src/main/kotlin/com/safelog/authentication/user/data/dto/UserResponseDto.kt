package com.safelog.authentication.user.data.dto

import com.safelog.authentication.user.domain.enums.Role
import java.util.UUID

data class UserResponseDto(
    val id: UUID,
    val name: String,
    val email: String,
    val role: Role,
)
