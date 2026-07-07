package com.safelog.authentication.infra.secure.jwt.domain.service

import com.safelog.authentication.user.domain.entity.UserEntity
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.SignatureAlgorithm
import io.jsonwebtoken.security.Keys
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import java.util.Date
import javax.crypto.SecretKey

@Service
class JwtService(
    @Value("\${jwt.secret}")
    private val secret: String,

    @Value("\${jwt.expiration-ms}")
    private val expirationIn: Long,

    @Value("\${jwt.expiration-refresh-ms}")
    private val expirationRefresh: Long,

    @Value("\${jwt.issuer}")
    private val issuer: String,

) {

    val secretKey: SecretKey = Keys.hmacShaKeyFor( secret.toByteArray())

    fun generateToken(user: UserEntity): String {
        return Jwts.builder()
            .expiration(Date(System.currentTimeMillis() + expirationIn))
            .issuedAt(Date())
            .subject(user.email)
            .claim("role", user.role.toString())
            .issuer(issuer)
            .signWith(SignatureAlgorithm.HS256, secretKey)
            .compact()

    }

    fun generateRefreshToken(userEntity: UserEntity): String {
        val token = Jwts.builder()
            .subject(userEntity.email)
            .expiration(Date(System.currentTimeMillis() + expirationRefresh))
            .signWith(SignatureAlgorithm.HS256, secretKey)
            .compact()

        return token
    }

    private fun extractClaims(token: String) =
        Jwts.parser()
            .verifyWith(secretKey)
            .build()
            .parseSignedClaims(token)
            .payload

    fun extractUsername(token: String): String {
        return extractClaims(token).subject
    }

    fun extractRole(token: String): String {
        return extractClaims(token)["role"] as String
    }

    fun extractExpiration(token: String): Date {
        return extractClaims(token).expiration
    }

    fun isTokenExpired(token: String): Boolean {
        return extractExpiration(token).before(Date())
    }

    fun isTokenValid(token: String): Boolean {
        return try {
            !isTokenExpired(token)
        } catch (e: Exception) {
            false
        }
    }


}