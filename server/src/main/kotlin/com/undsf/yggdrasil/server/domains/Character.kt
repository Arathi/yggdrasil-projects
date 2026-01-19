package com.undsf.yggdrasil.server.domains

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import java.util.UUID

/**
 * 角色
 */
@Entity
class Character(
    /**
     * ID
     */
    @Id
    val id: UUID,

    /**
     * 名称
     */
    @Column
    val name: String,

    /**
     * 关联账户
     */
    @Column
    val accountId: UUID,
) {
    override fun toString() = "$id | $name"
}