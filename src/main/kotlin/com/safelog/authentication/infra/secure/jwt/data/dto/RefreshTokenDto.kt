package com.safelog.authentication.infra.secure.jwt.data.dto

import org.springframework.beans.factory.annotation.Value
import java.util.UUID

data class RefreshTokenDto(
    val id: UUID,
    val email: String,
    val refreshToken: String,
    @Value("\${jwt.expiration-refresh-ms}")
    private val expirationRefresh: Long,
    )
