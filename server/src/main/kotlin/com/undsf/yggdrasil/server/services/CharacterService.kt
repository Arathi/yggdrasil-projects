package com.undsf.yggdrasil.server.services

import com.undsf.yggdrasil.api.schemas.Profile
import com.undsf.yggdrasil.server.domains.Account
import com.undsf.yggdrasil.server.domains.Character
import com.undsf.yggdrasil.server.utils.hexadecimal
import java.util.UUID

interface CharacterService {
    /**
     * 创建角色
     */
    fun create(account: Account, name: String): Character

    /**
     * 保存角色
     */
    fun save(character: Character): Character

    /**
     * 根据 ID 获取角色
     */
    fun getById(id: UUID): Character?

    /**
     * 根据名称获取角色
     */
    fun getByName(name: String): Character?

    /**
     * 根据账户 ID 获取角色
     */
    fun getByAccountId(accountId: UUID): List<Character>

    /**
     * 转换为 Profile
     */
    fun convertToProfile(character: Character): Profile {
        return Profile(
            name = character.name,
            id = character.id.hexadecimal,
        )
    }
}