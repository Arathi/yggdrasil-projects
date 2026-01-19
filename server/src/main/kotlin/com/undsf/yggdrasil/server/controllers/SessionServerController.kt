package com.undsf.yggdrasil.server.controllers

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/sessionserver")
class SessionServerController {
    data class JoinRequestBody(
        val accessToken: String,
        val selectedProfile: String,
        val serverId: String,
    )

    @Tag(name = "会话接口")
    @Operation(summary = "客户端进入服务器")
    @PostMapping("/session/minecraft/join")
    fun join(@RequestBody body: JoinRequestBody): ResponseEntity<*> {
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body<Any>(null)
    }

    @Tag(name = "会话接口")
    @Operation(summary = "服务端验证客户端")
    @GetMapping("/session/minecraft/hasJoined")
    fun hasJoined(
        @RequestParam("username") username: String,
        @RequestParam("serverId") serverId: String,
        @RequestParam("ip", required = false) ip: String? = null,
    ): ResponseEntity<*> {
        return ResponseEntity.ok().body(null)
    }

    @Tag(name = "角色接口")
    @Operation(summary = "查询角色属性")
    @GetMapping("/session/minecraft/profile/{uuid}")
    fun profile(
        @PathVariable("uuid") uuid: String,
        @RequestParam("unsigned", required = false) unsigned: Boolean = true,
    ): ResponseEntity<*> {
        return ResponseEntity.ok().body(null)
    }
}