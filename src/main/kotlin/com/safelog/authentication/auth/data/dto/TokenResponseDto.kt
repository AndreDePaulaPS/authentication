package com.safelog.authentication.auth.data.dto

data class TokenResponseDto(
    val accessToken: String,
    val refreshToken: String,
    val type: String = "Bearer",
    val expiresInMs: Long
)