package com.undsf.yggdrasil.server.services

import com.undsf.yggdrasil.server.domains.Account
import com.undsf.yggdrasil.server.domains.Character
import com.undsf.yggdrasil.server.domains.Token
import java.util.UUID

interface TokenService {
    /**
     * 根据ID获取
     */
    fun getById(id: UUID): Token?

    /**
     * 根据AccessToken获取（可以是JWT）
     */
    fun getByAccessToken(accessToken: String): Token?

    /**
     * 根据用户ID获取
     */
    fun getByAccountId(accountId: UUID): List<Token>

    /**
     * 生成 Token
     */
    fun generate(
        account: Account,
        character: Character,
        alias: String? = null
    ): Token

    /**
     * 使 Token 失效
     */
    fun revoke(token: Token): Boolean

    /**
     * 使用户的所有 Token 失效
     */
    fun revokeByAccountId(accountId: UUID): Int
}