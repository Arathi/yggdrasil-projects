package com.undsf.yggdrasil.server.services.mock

import com.undsf.yggdrasil.server.domains.Account
import com.undsf.yggdrasil.server.domains.Character
import com.undsf.yggdrasil.server.services.CharacterService
import org.slf4j.LoggerFactory
import org.springframework.context.annotation.Profile
import org.springframework.stereotype.Service
import java.util.UUID

@Service("char-svc-mock")
// @ConditionalOnMissingBean(CharacterService::class)
@Profile("mock")
class CharacterServiceMock: CharacterService {
    companion object {
        private val logger = LoggerFactory.getLogger(this::class.java)
    }

    val dict = mutableMapOf<UUID, Character>()

    override fun getById(id: UUID): Character? {
        return dict[id]
    }

    override fun getByAccountId(accountId: UUID): List<Character> {
        return dict.values.filter {
            it.accountId == accountId
        }.toList()
    }

    override fun getByName(name: String): Character? {
        return dict.values.find {
            it.name == name
        }
    }

    override fun save(character: Character): Character {
        dict[character.id] = character
        return character
    }

    override fun create(
        account: Account,
        name: String
    ): Character {
        val character = Character(
            id = UUID.randomUUID(),
            name = name,
            accountId = account.id,
        )
        logger.info("创建角色 {} / {}", character.id, name)
        return save(character)
    }
}