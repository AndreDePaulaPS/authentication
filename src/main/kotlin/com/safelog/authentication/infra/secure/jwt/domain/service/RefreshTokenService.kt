package com.safelog.authentication.infra.secure.jwt.domain.service

import com.safelog.authentication.infra.secure.jwt.data.repository.IRefreshRepository
import com.safelog.authentication.infra.secure.jwt.domain.contract.IRefreshService
import com.safelog.authentication.infra.secure.jwt.domain.entity.RefreshEntity
import org.springframework.stereotype.Service

@Service
class RefreshTokenService(
    private val refreshTokenRepository: IRefreshRepository
): IRefreshService {

    override fun saveToken(refreshEntity: RefreshEntity): RefreshEntity {
        try {
            return refreshTokenRepository.save(refreshEntity)
        } catch (e: Exception) {
            throw RuntimeException("Could not save refresh token", e)
        }
    }

    override fun validateRefreshToken(token: String): RefreshEntity {
        try {
            return refreshTokenRepository.findByToken(token)
        } catch (e: Exception) {
            throw RuntimeException("Could not validate refresh token", e)
        }

    }
}