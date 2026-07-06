package com.safelog.authentication.user.data.mapper

import com.safelog.authentication.auth.data.dto.RegisterRequestDto
import com.safelog.authentication.user.data.dto.UserResponseDto
import com.safelog.authentication.user.domain.entity.UserEntity
import com.safelog.authentication.user.domain.enums.Role

fun UserEntity.toDTO(): UserResponseDto {
    return UserResponseDto(
        id = this.id!!,
        name = this.name,
        email = this.email,
        role = Role.valueOf(this.role.name),

    )
}

fun RegisterRequestDto.toEntity(password: String): UserEntity {
    return UserEntity(
        name = this.name,
        email = this.email,
        password = password,
        role = this.role,
    )
}