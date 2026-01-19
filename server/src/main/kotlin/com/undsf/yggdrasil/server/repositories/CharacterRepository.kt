package com.undsf.yggdrasil.server.repositories

import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID
import com.undsf.yggdrasil.server.domains.Character
import org.springframework.stereotype.Repository

@Repository
interface CharacterRepository: JpaRepository<Character, UUID> {
    fun findByName(name: String): Character?
    fun findByAccountId(accountId: UUID): List<Character>
}