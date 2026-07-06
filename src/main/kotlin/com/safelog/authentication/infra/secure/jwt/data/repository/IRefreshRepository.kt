package com.safelog.authentication.infra.secure.jwt.data.repository

import com.safelog.authentication.infra.secure.jwt.domain.entity.RefreshEntity
import org.springframework.data.jpa.repository.JpaRepository

interface IRefreshRepository: JpaRepository<RefreshEntity, Long> {

    fun findByToken(token: String): RefreshEntity
}