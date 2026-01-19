package com.undsf.yggdrasil.server.domains

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import java.util.UUID

/**
 * 账户
 */
@Entity
class Account(
    /**
     * 账户ID
     */
    @Id
    val id: UUID,

    /**
     * 电子邮箱
     */
    @Column
    val email: String,

    /**
     * 用户名
     */
    @Column
    val username: String,

    /**
     * 密码
     */
    @Column
    val password: String,
) {
    override fun toString() = "$id | $email | $username"
}