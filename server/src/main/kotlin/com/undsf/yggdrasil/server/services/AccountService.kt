package com.undsf.yggdrasil.server.services

import com.undsf.yggdrasil.api.schemas.User
import com.undsf.yggdrasil.server.domains.Account
import com.undsf.yggdrasil.server.utils.hexadecimal
import java.util.UUID

interface AccountService {
    /**
     * 创建账户（以及角色）
     */
    fun create(email: String, password: String, name: String? = null): Account

    /**
     * 保存账户
     */
    fun save(account: Account): Account

    /**
     * 根据ID获取账户
     */
    fun getById(accountId: UUID): Account?

    /**
     * 根据邮箱获取账户
     */
    fun getByEmail(email: String): Account?

    /**
     * 检查密码
     */
    fun authenticate(account: Account, password: String): Boolean

    /**
     * 转换 User
     */
    fun convertToUser(account: Account): User {
        return User(
            id = account.id.hexadecimal,
        )
    }
}