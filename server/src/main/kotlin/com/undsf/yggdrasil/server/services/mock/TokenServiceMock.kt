package com.undsf.yggdrasil.server.services.mock

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import com.undsf.yggdrasil.server.domains.Account
import com.undsf.yggdrasil.server.domains.Character
import com.undsf.yggdrasil.server.domains.Token
import com.undsf.yggdrasil.server.services.TokenService
import com.undsf.yggdrasil.server.utils.hexadecimal
import com.undsf.yggdrasil.server.utils.toDate
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean
import org.springframework.context.annotation.Profile
import org.springframework.stereotype.Service
import java.security.interfaces.RSAPublicKey
import java.time.Instant
import java.time.temporal.ChronoUnit
import java.util.Date
import java.util.UUID

@Service("token-svc-mock")
// @ConditionalOnMissingBean(TokenService::class)
@Profile("mock")
class TokenServiceMock(
    @Value($$"${yggdrasil.auth-server.jwt.algorithm}")
    val algorithmName: String,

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

    private val dict = mutableMapOf<UUID, Token>()

    override fun getById(id: UUID): Token? {
        return dict[id]
    }

    override fun getByAccessToken(accessToken: String): Token? {
        return dict.values.find { it.accessToken == accessToken }
    }

    override fun getByAccountId(accountId: UUID): List<Token> {
        return dict.values.filter { it.accountId == accountId }.toList()
    }

    override fun generate(
        account: Account,
        character: Character,
        alias: String?,
    ): Token {
        val jwtId = UUID.randomUUID()
        val alias = alias ?: UUID.randomUUID().toString()
        val createdAt = Instant.now()
        val expiredAt = createdAt.plusSeconds(expiresIn)
        val accessToken = generateAccessToken(
            jwtId,
            account.id.toString(),
            createdAt.toDate(),
            expiredAt.toDate(),
            character.id.hexadecimal,
        )
        val token = Token(
            id = jwtId,
            accountId = account.id,
            characterId = character.id,
            createdAt = createdAt,
            expiredAt = expiredAt,
            alias = alias,
            accessToken = accessToken,
        )

        dict[token.id] = token
        return token
    }

    private fun generateAccessToken(
        jwtId: UUID,
        accountId: String,
        createdAt: Date,
        expiresAt: Date,
        profileId: String,
    ): String {
        val builder = JWT.create()
        val scopes = listOf(
            "Yggdrasil.PlayerProfiles.Select",
            "Yggdrasil.Server.Join"
        )

        val algorithm = when (algorithmName) {
            "HS256" -> {
                Algorithm.HMAC256(secret)
            }
            // "RS256" -> {
            //     val publicKey = RSAPublicKey
            //     val privateKey = ""
            //     Algorithm.RSA256(publicKey, privateKey)
            // }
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
            .withClaim("selectedProfile", profileId)
            .withIssuedAt(createdAt)
            .withIssuer(issuer)

        return builder.sign(algorithm)
    }

    override fun revoke(token: Token): Boolean {
        val exists = dict.containsKey(token.id)
        if (exists) {
            dict.remove(token.id)
            return true
        }
        return false
    }

    override fun revokeByAccountId(accountId: UUID): Int {
        val tokens = getByAccountId(accountId)
        var counter = 0
        for (token in tokens) {
            val success = revoke(token)
            if (success) {
                counter++
            }
        }
        return counter
    }
}