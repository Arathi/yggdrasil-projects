package com.undsf.yggdrasil.server.services.jpa

import com.undsf.yggdrasil.api.schemas.User
import com.undsf.yggdrasil.server.domains.Account
import com.undsf.yggdrasil.server.domains.Character
import com.undsf.yggdrasil.server.repositories.AccountRepository
import com.undsf.yggdrasil.server.repositories.CharacterRepository
import com.undsf.yggdrasil.server.services.AccountService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Profile
import org.springframework.data.repository.findByIdOrNull
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.stereotype.Service
import java.util.UUID

@Service("account-svc-jpa")
@Profile("jpa")
class AccountServiceJPA(
    @Autowired
    val repository: AccountRepository,

    @Autowired
    val charRepository: CharacterRepository,

    @Value($$"${bcrypt.strength:4}")
    val bcryptStrength: Int,
): AccountService {
    private val passwordEncoder = BCryptPasswordEncoder(bcryptStrength)

    override fun create(
        email: String,
        password: String,
        name: String?
    ): Account {
        val username = name ?: email.substringBefore("@")
        val encodedPassword = passwordEncoder.encode(password)
        val account = Account(
            id = UUID.randomUUID(),
            email = email,
            username = username,
            password = encodedPassword!!,
        )
        val savedAccount = save(account)

        val character = Character(
            id = UUID.randomUUID(),
            name = username,
            accountId = savedAccount.id,
        )
        charRepository.save(character)

        return savedAccount
    }

    override fun save(account: Account): Account {
        val saved = repository.save(account)
        return saved
    }

    override fun getById(accountId: UUID): Account? {
        return repository.findByIdOrNull(accountId)
    }

    override fun getByEmail(email: String): Account? {
        return repository.findByEmail(email)
    }

    override fun authenticate(
        account: Account,
        password: String
    ): Boolean {
        return passwordEncoder.matches(
            password,
            account.password
        )
    }
}