package com.undsf.yggdrasil.server.controllers

import com.undsf.yggdrasil.api.schemas.ApiMetadata
import com.undsf.yggdrasil.server.autoconfigure.MetadataProperties
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.info.BuildProperties
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@Tag(name = "扩展接口")
@RestController
class MetadataController(
    @Autowired
    val metadataProps: MetadataProperties,

    @Autowired
    val buildProps: BuildProperties,

    @Value($$"${spring.application.name:$$APPLICATION_NAME}")
    val serverName: String,

    @Value($$"${yggdrasil.crypto.public-key:}")
    val publicKeyPath: String,
) {
    companion object {
        private const val IMPLEMENTATION_NAME = "Avalon Yggdrasil Server"
        private const val APPLICATION_NAME = "Avalon Minecraft Server"
    }

    @Operation(summary = "API 元数据获取")
    @GetMapping("/")
    fun metadata(): ResponseEntity<ApiMetadata> {
        val links = ApiMetadata.Links(
            homepage = metadataProps.homepage,
            register = metadataProps.register,
        )
        val features = mutableMapOf<String, Any>()
        for (feature in metadataProps.features) {
            val (key, value) = feature
            features["feature.$key"] = value
        }
        val meta = ApiMetadata.Meta(
            serverName = serverName,
            implementationName = IMPLEMENTATION_NAME,
            implementationVersion = buildProps.version ?: "0.0.0-SNAPSHOT",
            links = links,
            features = features,
        )

        val signaturePublicKey = ""

        return ResponseEntity.ok(ApiMetadata(
            meta = meta,
            skinDomains = metadataProps.skinDomains,
            signaturePublicKey = signaturePublicKey,
        ))
    }
}