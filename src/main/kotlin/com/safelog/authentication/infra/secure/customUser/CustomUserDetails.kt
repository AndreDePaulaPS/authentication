package com.safelog.authentication.infra.secure.customUser

import com.safelog.authentication.user.domain.entity.UserEntity
import org.springframework.security.core.GrantedAuthority
import org.springframework.security.core.userdetails.UserDetails

class CustomUserDetails(
    private val userEntity: UserEntity,
): UserDetails {
    override fun getAuthorities(): Collection<out GrantedAuthority> {
        return listOf()
    }

    override fun getPassword(): String {
        return userEntity.password
    }

    override fun getUsername(): String {
        return userEntity.name
    }
}