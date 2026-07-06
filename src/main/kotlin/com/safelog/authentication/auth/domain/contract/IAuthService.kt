package com.safelog.authentication.auth.domain.contract

import com.safelog.authentication.auth.data.dto.LoginRequestDto
import com.safelog.authentication.auth.data.dto.RefreshTokenValidateDto
import com.safelog.authentication.auth.data.dto.RegisterRequestDto
import com.safelog.authentication.auth.data.dto.TokenResponseDto
import com.safelog.authentication.user.data.dto.UserResponseDto

interface IAuthService {

    fun login(loginRequestDto: LoginRequestDto): TokenResponseDto

    fun register(registerRequestDto: RegisterRequestDto): UserResponseDto

    fun refreshToken(refreshTokenValidateDto: RefreshTokenValidateDto): TokenResponseDto

}