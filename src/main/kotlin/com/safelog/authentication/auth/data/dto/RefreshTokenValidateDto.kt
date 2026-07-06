package com.safelog.authentication.auth.data.dto

import jakarta.validation.constraints.NotBlank

data class RefreshTokenValidateDto(
    @field:NotBlank("Refresh Token é obrigatorio")
    val refreshToken: String,
)