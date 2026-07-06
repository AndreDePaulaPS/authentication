package com.safelog.authentication.auth.data.dto

import com.safelog.authentication.user.domain.enums.Role
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Size

data class RegisterRequestDto(

    @field:NotBlank("O campo do nome é obrigatório")
    val name: String,

    @field:NotBlank("O campo email é obrigatório")
    @field:Email("Email inválido")
    val email: String,

    @field:NotNull("O campo de senha é obrigatório")
    @field:Size(min = 8, max = 20)
    val password: String,

    @field:NotNull("O campo de role é obrigatório")
    val role: Role,
)
