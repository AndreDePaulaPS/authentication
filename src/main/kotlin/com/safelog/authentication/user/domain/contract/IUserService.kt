package com.safelog.authentication.user.domain.contract

import com.safelog.authentication.user.data.dto.UserResponseDto

interface IUserService {

    fun me(username:String): UserResponseDto
}