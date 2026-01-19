package com.undsf.yggdrasil.server.services.jpa

import com.undsf.yggdrasil.server.domains.Account
import com.undsf.yggdrasil.server.domains.Character
import com.undsf.yggdrasil.server.repositories.CharacterRepository
import com.undsf.yggdrasil.server.services.CharacterService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.context.annotation.Profile
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import java.util.UUID

@Service("char-svc-jpa")
@Profile("jpa")
class CharacterServiceJPA(
    @Autowired
    val repository: CharacterRepository,
): CharacterService {
    override fun create(
        account: Account,
        name: String
    ): Character {
        val character = Character(
            id = UUID.randomUUID(),
            name = name,
            accountId = account.id,
        )
        return save(character)
    }

    override fun save(character: Character): Character {
        return repository.save(character)
    }

    override fun getById(id: UUID): Character? {
        return repository.findByIdOrNull(id)
    }

    override fun getByName(name: String): Character? {
        return repository.findByName(name)
    }

    override fun getByAccountId(accountId: UUID): List<Character> {
        return repository.findByAccountId(accountId)
    }
}