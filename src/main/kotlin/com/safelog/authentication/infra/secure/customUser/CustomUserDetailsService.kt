package com.safelog.authentication.infra.secure.customUser

import com.safelog.authentication.exception.UserExisteException
import com.safelog.authentication.user.data.repository.IUserRepository
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.core.userdetails.UserDetailsService

class CustomUserDetailsService(
    private val userRepository: IUserRepository
): UserDetailsService {
    override fun loadUserByUsername(username: String): UserDetails {
        return userRepository.findByEmail(username)?.let {
            user ->
            CustomUserDetails(user)
        }?:throw UserExisteException("User $username not found")
    }
}