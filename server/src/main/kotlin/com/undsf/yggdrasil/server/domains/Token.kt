package com.undsf.yggdrasil.server.domains

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import java.time.Instant
import java.util.UUID

@Entity
class Token(
    /**
     * jti
     */
    @Id
    val id: UUID,

    /**
     * sub
     */
    @Column
    val accountId: UUID,

    /**
     * selectedProfile
     */
    @Column
    val characterId: UUID,

    /**
     * 创建时间
     *
     * nbf, iat
     */
    @Column
    val createdAt: Instant,

    /**
     * 过期时间
     *
     * exp
     */
    @Column
    val expiredAt: Instant,

    /**
     * 别名
     *
     * clientToken
     */
    @Column
    val alias: String,

    /**
     * JWT
     */
    @Column(length = 4096)
    val accessToken: String,
) {
    override fun toString() = "$id | $alias"
}