package com.safelog.authentication.auth.data.dto

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Size


data class LoginRequestDto(

    @field:NotNull("Email é obrigatorio")
    @field:Email("Email invalido")
    val email: String,

    @field:NotNull("Password invalido")
    @field:Size(min = 8, max = 20, message = "Password must be between 8 and 20 characters.")
    val password: String
)
