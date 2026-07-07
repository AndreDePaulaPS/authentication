package com.safelog.authentication.user.controller

import com.safelog.authentication.infra.secure.customUser.CustomUserDetails
import com.safelog.authentication.user.data.dto.UserResponseDto
import com.safelog.authentication.user.domain.contract.IUserService
import org.springframework.security.core.Authentication
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.security.Principal

@RestController
@RequestMapping("/user")
class UserController(
    private val userService: IUserService,
) {

    @GetMapping("/me")
    fun me(authentication: Authentication): UserResponseDto {
        val name = authentication
        return userService.me(name.name)
    }

}