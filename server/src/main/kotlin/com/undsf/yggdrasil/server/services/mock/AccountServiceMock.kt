package com.undsf.yggdrasil.server.services.mock

import com.undsf.yggdrasil.api.schemas.User
import com.undsf.yggdrasil.server.domains.Account
import com.undsf.yggdrasil.server.services.AccountService
import com.undsf.yggdrasil.server.services.CharacterService
import com.undsf.yggdrasil.server.services.TokenService
import com.undsf.yggdrasil.server.utils.hexadecimal
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean
import org.springframework.context.annotation.Profile
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.stereotype.Service
import java.util.UUID

@Service("account-svc-mock")
// @ConditionalOnMissingBean(AccountService::class)
@Profile("mock")
class AccountServiceMock(
    @Autowired
    val charSvc: CharacterService,

    @Value($$"${bcrypt.strength:4}")
    val bcryptStrength: Int,
): AccountService {
    companion object {
        private val logger = LoggerFactory.getLogger(this::class.java)
    }

    private val passwordEncoder = BCryptPasswordEncoder(bcryptStrength)
    val dict = mutableMapOf<UUID, Account>()

    override fun create(
        email: String,
        password: String,
        name: String?
    ): Account {
        val username = email.substringBefore("@")

        val encodedPassword = passwordEncoder.encode(password)
        if (encodedPassword == null) {
            logger.error("密码加密失败！")
            throw Error("用户创建失败：密码加密失败")
        }

        val account = Account(
            UUID.randomUUID(),
            email,
            name ?: username,
            encodedPassword
        )
        logger.info("创建账户 {} / {}", account.id, account.email)
        val saved = save(account)

        val initial = username[0].uppercase()
        val defaultName = initial + username.substring(1)
        val characterName = name ?: defaultName
        charSvc.create(saved, characterName)

        return account
    }

    override fun save(account: Account): Account {
        dict[account.id] = account
        return account
    }

    override fun getById(accountId: UUID): Account? {
        return dict[accountId]
    }

    override fun getByEmail(email: String): Account? {
        return dict.values.find { it.email == email }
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