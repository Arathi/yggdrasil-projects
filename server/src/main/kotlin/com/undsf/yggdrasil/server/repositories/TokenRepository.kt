package com.undsf.yggdrasil.server.repositories

import com.undsf.yggdrasil.server.domains.Token
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface TokenRepository: JpaRepository<Token, UUID> {
    /**
     * 根据 accessToken 获取
     */
    fun findByAccessToken(accessToken: String): Token?

    /**
     * 根据账户id获取
     */
    fun findByAccountId(accountId: UUID): List<Token>

    // fun deleteByAccountId(accountId: UUID): Int
}