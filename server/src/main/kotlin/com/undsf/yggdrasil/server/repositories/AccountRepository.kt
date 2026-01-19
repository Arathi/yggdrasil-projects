package com.undsf.yggdrasil.server.repositories

import com.undsf.yggdrasil.server.domains.Account
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface AccountRepository: JpaRepository<Account, UUID> {
    fun findByEmail(username: String): Account?
}