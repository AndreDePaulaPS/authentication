package com.safelog.authentication.infra.secure.jwt.domain.contract

import com.safelog.authentication.infra.secure.jwt.domain.entity.RefreshEntity

interface IRefreshService {

    fun saveToken(refreshEntity: RefreshEntity): RefreshEntity

    fun validateRefreshToken(token: String): RefreshEntity
}