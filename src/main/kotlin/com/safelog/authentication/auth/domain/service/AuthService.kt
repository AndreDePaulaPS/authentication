package com.safelog.authentication.auth.domain.service

import com.safelog.authentication.auth.data.dto.LoginRequestDto
import com.safelog.authentication.auth.data.dto.RefreshTokenValidateDto
import com.safelog.authentication.auth.data.dto.RegisterRequestDto
import com.safelog.authentication.auth.data.dto.TokenResponseDto
import com.safelog.authentication.exception.InvalidCredentialException
import com.safelog.authentication.exception.UserExisteException
import com.safelog.authentication.auth.domain.contract.IAuthService
import com.safelog.authentication.infra.secure.jwt.domain.contract.IRefreshService
import com.safelog.authentication.infra.secure.jwt.domain.entity.RefreshEntity
import com.safelog.authentication.infra.secure.jwt.domain.service.JwtService
import com.safelog.authentication.user.data.dto.UserResponseDto
import com.safelog.authentication.user.data.mapper.toDTO
import com.safelog.authentication.user.data.mapper.toEntity
import com.safelog.authentication.user.data.repository.IUserRepository
import com.safelog.authentication.user.domain.entity.UserEntity
import org.springframework.beans.factory.annotation.Value
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import java.time.Instant

@Service
class AuthService(
    private val refreshTokenService: IRefreshService,
    private val userRepository: IUserRepository,
    private val passwordEncoder: PasswordEncoder,
    private val jwtService: JwtService,
    @Value("\${jwt.expiration-ms}")
    private val expirationMs: Long,
    @Value("\${jwt.expiration-refresh-ms}")
private val expirationRefreshMs: Long,
): IAuthService {
    override fun login(loginRequestDto: LoginRequestDto): TokenResponseDto {
        val userEntity = userRepository.findByEmail(loginRequestDto.email)?: throw InvalidCredentialException("User or password does not match")

        val passwordValid = passwordEncoder.matches(loginRequestDto.password, userEntity.password)

        if (!passwordValid) {
            throw InvalidCredentialException("User or password does not match")
        }

        return generateToken(userEntity)
    }

    override fun register(registerRequestDto: RegisterRequestDto): UserResponseDto {
        if(userRepository.existsByEmail(registerRequestDto.email)){
            throw UserExisteException("Email já existe")
        }

        val passwordBCrypt = passwordEncoder.encode(registerRequestDto.password)

        val userEntity = registerRequestDto.toEntity(passwordBCrypt!!)

        return userRepository.save(userEntity).toDTO()

    }

    override fun refreshToken(refreshTokenValidateDto: RefreshTokenValidateDto): TokenResponseDto {

        val refreshValid = refreshTokenService.validateRefreshToken(refreshTokenValidateDto.refreshToken) ?: throw InvalidCredentialException("Refresh token invalid")

        if(refreshValid.revoked || refreshValid.isExpired()){
            throw InvalidCredentialException("Refresh token expired")
        }

        refreshValid.revoked = true
        refreshTokenService.saveToken(refreshValid)

        return generateToken(refreshValid.user)
    }

    private fun generateToken(userEntity: UserEntity): TokenResponseDto {
        val token = jwtService.generateToken(userEntity)

        val refreshToken = jwtService.generateRefreshToken(userEntity)

        val refreshEntity = RefreshEntity(
            token = refreshToken,
            user = userEntity,
            expiryDate = Instant.now().plusMillis(expirationRefreshMs)
        )

        refreshTokenService.saveToken(refreshEntity)

        return  TokenResponseDto(token, refreshToken, expiresInMs = expirationMs)

    }
}