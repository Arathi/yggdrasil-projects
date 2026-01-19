package com.undsf.yggdrasil.server.controllers

import com.undsf.yggdrasil.api.schemas.UsernameRequest
import com.undsf.yggdrasil.server.services.AccountService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@Tag(name = "扩展接口")
@RestController
@RequestMapping("/api/auth")
class AuthController(
    @param:Autowired
    val accountSvc: AccountService
) {
    companion object {
        private val logger = LoggerFactory.getLogger(this::class.java)
    }

    data class SignupRequestBody(
        val email: String,
        val password: String,
        val name: String? = null,
    )

    @Operation(summary = "注册")
    @PostMapping("signup")
    fun signup(@RequestBody body: SignupRequestBody): ResponseEntity<*> {
        val (email, password, name) = body
        val account = accountSvc.create(email, password, name)
        return ResponseEntity.ok(account)
    }

    @Operation(summary = "登录")
    @PostMapping("token")
    fun login(@RequestBody body: UsernameRequest): ResponseEntity<*> {
        // val account = accountSvc.getByEmail(body.username)
        // val accessToken = ""
        // return ResponseEntity.ok(mapOf(
        //     "accessToken" to accessToken,
        // ))
        return ResponseEntity.status(400).body(null)
    }
}