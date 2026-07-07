package com.safelog.authentication.user.domain.service

import com.safelog.authentication.exception.InvalidCredentialException
import com.safelog.authentication.user.data.dto.UserResponseDto
import com.safelog.authentication.user.data.mapper.toDTO
import com.safelog.authentication.user.data.repository.IUserRepository
import com.safelog.authentication.user.domain.contract.IUserService
import org.springframework.stereotype.Service

@Service
class UserService(
    private val userRepository: IUserRepository,
): IUserService {
    override fun me(username:String): UserResponseDto {
        val userEntity = userRepository.findByEmail(username)?: throw InvalidCredentialException("User not found")

        return userEntity.toDTO()
    }
}