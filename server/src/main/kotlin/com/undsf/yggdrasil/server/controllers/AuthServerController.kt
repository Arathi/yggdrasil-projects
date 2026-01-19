package com.undsf.yggdrasil.server.controllers

import com.undsf.yggdrasil.api.schemas.AccessTokenRequest
import com.undsf.yggdrasil.api.schemas.AuthenticateRequest
import com.undsf.yggdrasil.api.schemas.AuthenticateResponse
import com.undsf.yggdrasil.api.schemas.InvalidateRequest
import com.undsf.yggdrasil.api.schemas.RefreshRequest
import com.undsf.yggdrasil.api.schemas.RefreshResponse
import com.undsf.yggdrasil.api.schemas.SignoutRequest
import com.undsf.yggdrasil.api.schemas.User
import com.undsf.yggdrasil.api.schemas.UsernameRequest
import com.undsf.yggdrasil.api.schemas.ValidateRequest
import com.undsf.yggdrasil.server.annotations.AuthenticateByAccessToken
import com.undsf.yggdrasil.server.annotations.AuthenticateByUsername
import com.undsf.yggdrasil.server.annotations.WithAccount
import com.undsf.yggdrasil.server.domains.Account
import com.undsf.yggdrasil.server.services.AccountService
import com.undsf.yggdrasil.server.services.CharacterService
import com.undsf.yggdrasil.server.services.TokenService
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import com.undsf.yggdrasil.server.domains.Character
import com.undsf.yggdrasil.server.domains.Token
import com.undsf.yggdrasil.server.exceptions.TokenNotFoundException
import com.undsf.yggdrasil.server.exceptions.UserNotFoundException
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import io.swagger.v3.oas.annotations.tags.Tags
import org.springframework.web.bind.annotation.RestController

@Tag(name = "认证接口")
@RestController
@RequestMapping("/authserver")
class AuthServerController(
    @param:Autowired
    val tokenSvc: TokenService,

    @param:Autowired
    val accountSvc: AccountService,

    @param:Autowired
    val charSvc: CharacterService,
) {
    companion object {
        private val logger = LoggerFactory.getLogger(this::class.java)
    }

    private fun getAccount(body: UsernameRequest): Account {
        val account = accountSvc.getByEmail(body.username)
        if (account == null) {
            logger.error("找不到用户名 {}", body.username)
            throw UserNotFoundException(username = body.username)
        }
        return account
    }

    private fun getToken(body: AccessTokenRequest): Token {
        val token = tokenSvc.getByAccessToken(body.accessToken)
        if (token == null) {
            logger.error("找不到Token {}", body.accessToken)
            throw TokenNotFoundException(body.accessToken)
        }
        return token
    }

    private fun getAccount(token: Token): Account {
        val account = accountSvc.getById(token.accountId)
        if (account == null) {
            logger.error("找不到用户ID {}", token.accountId)
            throw UserNotFoundException(id = token.accountId)
        }
        return account
    }

    private fun getAccount(body: AccessTokenRequest): Account {
        val token = getToken(body)
        return getAccount(token)
    }

    @Operation(summary = "登录")
    @PostMapping("/authenticate")
    @AuthenticateByUsername
    fun authenticate(@RequestBody body: AuthenticateRequest): AuthenticateResponse {
        val account = getAccount(body)
        val passwordMatched = accountSvc.authenticate(account, body.password)
        if (!passwordMatched) {
            logger.error("密码错误")
            throw Error()
        }

        val characters = charSvc.getByAccountId(account.id)
        val character = characters.firstOrNull()
        if (character == null) {
            logger.error("角色不存在")
            throw Error()
        }

        val token = tokenSvc.generate(
            account,
            character,
            body.clientToken
        )

        val requireUser = body.requestUser ?: false
        val user: User? = if (requireUser) {
            accountSvc.convertToUser(account)
        } else {
            null
        }

        return AuthenticateResponse(
            user = user,
            clientToken = token.alias,
            accessToken = token.accessToken,
            availableProfiles = characters.map {
                charSvc.convertToProfile(it)
            },
            selectedProfile = charSvc.convertToProfile(character),
        )
    }

    @Operation(summary = "刷新")
    @PostMapping("/refresh")
    @AuthenticateByAccessToken
    fun refresh(@RequestBody body: RefreshRequest): RefreshResponse {
        val currentToken = getToken(body)
        val account = getAccount(currentToken)
        val characters = charSvc.getByAccountId(account.id)

        var selectedProfile = body.selectedProfile

        var character: Character? = null
        if (selectedProfile != null) {
            character = charSvc.getByName(selectedProfile.name)
        }
        if (character == null) {
            logger.error("角色不存在，使用默认角色")
            character = characters.firstOrNull()
        }
        if (character == null) {
            logger.error("账户下没有角色")
            throw Error()
        }
        selectedProfile = charSvc.convertToProfile(character)

        val newToken = tokenSvc.generate(account, character)
        tokenSvc.revoke(currentToken)

        val requireUser = body.requestUser ?: false
        val user: User? = if (requireUser) {
            accountSvc.convertToUser(account)
        } else {
            null
        }

        return RefreshResponse(
            accessToken = newToken.accessToken,
            clientToken = newToken.alias,
            selectedProfile = selectedProfile,
            user = user,
        )
    }

    @Operation(summary = "验证令牌")
    @PostMapping("/validate")
    @AuthenticateByAccessToken
    fun validate(@RequestBody body: ValidateRequest): ResponseEntity<Void> {
        val account = getAccount(body)
        logger.info("当前token有效：{}", body.accessToken)
        logger.info("关联用户：{} / {}", account.id, account.email)

        // 无效 403
        var status = HttpStatus.FORBIDDEN
        do {
            // TODO 各种条件判断
            // 有效 204
            status = HttpStatus.NO_CONTENT
        } while (false)
        return ResponseEntity(status)
    }

    @Operation(summary = "登出")
    @PostMapping("/signout")
    @AuthenticateByUsername
    fun signout(@RequestBody body: SignoutRequest): ResponseEntity<Void> {
        val account = getAccount(body)
        val revoked = tokenSvc.revokeByAccountId(account.id)
        logger.info("撤销用户 {} 的 Token {} 个", body.username, revoked)
        val status = HttpStatus.NO_CONTENT
        return ResponseEntity(status)
    }

    @Operation(summary = "吊销令牌")
    @PostMapping("/invalidate")
    @AuthenticateByAccessToken
    fun invalidate(@RequestBody body: InvalidateRequest): ResponseEntity<Void> {
        val token = getToken(body)
        val account = getAccount(body)
        val revoked = tokenSvc.revoke(token)
        logger.info(
            "撤销用户 {} 的 Token {} {}",
            account.username,
            token.id,
            if (revoked) "成功" else "失败"
        )
        val status = HttpStatus.NO_CONTENT
        return ResponseEntity(status)
    }
}