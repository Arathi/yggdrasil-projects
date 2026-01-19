package com.undsf.yggdrasil.server.services.jpa

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import com.undsf.yggdrasil.server.domains.Account
import com.undsf.yggdrasil.server.domains.Character
import com.undsf.yggdrasil.server.domains.Token
import com.undsf.yggdrasil.server.repositories.TokenRepository
import com.undsf.yggdrasil.server.services.TokenService
import com.undsf.yggdrasil.server.utils.toDate
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Profile
import org.springframework.stereotype.Service
import java.time.Instant
import java.util.Date
import java.util.UUID

@Service("token-svc-jpa")
@Profile("jpa")
class TokenServiceJPA(
    @Autowired
    val repository: TokenRepository,

    @Value($$"${yggdrasil.auth-server.jwt.algorithm}")
    val algorithm: String,

    @Value($$"${yggdrasil.auth-server.jwt.secret}")
    val secret: String,

    @Value($$"${yggdrasil.auth-server.jwt.audience}")
    val audience: String,

    @Value($$"${yggdrasil.auth-server.jwt.issuer}")
    val issuer: String,

    @Value($$"${yggdrasil.auth-server.jwt.expires-in}")
    val expiresIn: Long,
): TokenService {
    companion object {
        private val logger = LoggerFactory.getLogger(this::class.java)
    }

    override fun getById(id: UUID): Token? {
        return repository.findById(id).orElse(null)
    }

    override fun getByAccessToken(accessToken: String): Token? {
        return repository.findByAccessToken(accessToken)
    }

    override fun getByAccountId(accountId: UUID): List<Token> {
        return repository.findByAccountId(accountId)
    }

    private fun generateAccessToken(
        jwtId: UUID,
        accountId: String,
        characterId: String,
        createdAt: Date,
        expiresAt: Date,
    ): String {
        val builder = JWT.create()
        val scopes = listOf(
            "Yggdrasil.PlayerProfiles.Select",
            "Yggdrasil.Server.Join"
        )

        val algorithm = when (this.algorithm) {
            "HS256" -> {
                Algorithm.HMAC256(secret)
            }
            else -> {
                logger.error("JWT签名失败！")
                throw Error("JWT签名失败！")
            }
        }

        builder.withJWTId(jwtId.toString())
            .withSubject(accountId)
            .withAudience(audience)
            .withNotBefore(createdAt)
            .withExpiresAt(expiresAt)
            .withArrayClaim("scopes", scopes.toTypedArray())
            .withClaim("selectedProfile", characterId)
            .withIssuedAt(createdAt)
            .withIssuer(issuer)

        return builder.sign(algorithm)
    }

    override fun generate(
        account: Account,
        character: Character,
        alias: String?
    ): Token {
        val createdAt = Instant.now()
        val expiredAt = createdAt.plusSeconds(expiresIn)
        val jwtId = UUID.randomUUID()
        val accessToken = generateAccessToken(
            jwtId,
            account.id.toString(),
            character.id.toString(),
            createdAt.toDate(),
            expiredAt.toDate(),
        )

        val token = Token(
            id = jwtId,
            accountId = account.id,
            characterId = character.id,
            createdAt = createdAt,
            expiredAt = expiredAt,
            alias = alias ?: UUID.randomUUID().toString(),
            accessToken,
        )

        return repository.save(token)
    }

    override fun revoke(token: Token): Boolean {
        repository.deleteById(token.id)
        return true
    }

    override fun revokeByAccountId(accountId: UUID): Int {
        val tokens = getByAccountId(accountId)
        repository.deleteAll(tokens)
        return tokens.size
    }
}