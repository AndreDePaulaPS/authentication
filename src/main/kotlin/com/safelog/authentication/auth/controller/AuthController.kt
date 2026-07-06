package com.safelog.authentication.auth.controller

import com.safelog.authentication.auth.data.dto.LoginRequestDto
import com.safelog.authentication.auth.data.dto.RefreshTokenValidateDto
import com.safelog.authentication.auth.data.dto.RegisterRequestDto
import com.safelog.authentication.auth.data.dto.TokenResponseDto
import com.safelog.authentication.auth.domain.contract.IAuthService
import com.safelog.authentication.user.data.dto.UserResponseDto
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController


@RestController
@RequestMapping("/auth")
class AuthController(
    private val authService: IAuthService
) {

    @PostMapping("/login")
    @ResponseStatus(HttpStatus.ACCEPTED)
    fun login(
        @Valid
        @RequestBody
        loginRequestDto: LoginRequestDto): TokenResponseDto {

        return authService.login(loginRequestDto)

    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    fun register(@Valid @RequestBody registerRequestDto: RegisterRequestDto): UserResponseDto {
        return authService.register(registerRequestDto)
    }

    @PostMapping("/refresh-token")
    @ResponseStatus(HttpStatus.ACCEPTED)
    fun refreshToken(@Valid @RequestBody refreshTokenValidateDto: RefreshTokenValidateDto): TokenResponseDto{
        return authService.refreshToken(refreshTokenValidateDto)
    }
}