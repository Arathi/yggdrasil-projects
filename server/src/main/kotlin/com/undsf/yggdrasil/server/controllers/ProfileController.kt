package com.undsf.yggdrasil.server.controllers

import com.undsf.yggdrasil.api.schemas.Profile
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@Tag(name = "角色接口")
@RestController
@RequestMapping("/api/profiles")
class ProfileController {
    @Operation(summary = "按名称批量查询角色")
    @PostMapping("/minecraft")
    fun minecraft(@RequestBody names: List<String>): ResponseEntity<*> {
        val profiles = mutableListOf<Profile>()
        return ResponseEntity.status(HttpStatus.OK).body(profiles)
    }
}