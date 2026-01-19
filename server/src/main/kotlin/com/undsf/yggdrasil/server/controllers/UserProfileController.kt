package com.undsf.yggdrasil.server.controllers

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@Tag(name = "材质接口")
@RestController
@RequestMapping("/api/user/profile")
class UserProfileController {
    @Operation(summary = "上传材质")
    @PutMapping("/{uuid}/{textureType}")
    fun uploadTexture(
        @PathVariable uuid: String,
        @PathVariable textureType: String,
        @RequestParam("model") model: String,
        @RequestParam("file") file: ByteArray,
    ): ResponseEntity<*> {
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null)
    }

    @Operation(summary = "删除材质")
    @DeleteMapping("/{uuid}/{textureType}")
    fun deleteTexture(
        @PathVariable uuid: String,
        @PathVariable textureType: String
    ): ResponseEntity<*> {
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null)
    }
}