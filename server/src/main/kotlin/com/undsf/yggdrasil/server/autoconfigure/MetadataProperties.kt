package com.undsf.yggdrasil.server.autoconfigure

import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.stereotype.Component

@Component
@ConfigurationProperties(prefix = "yggdrasil.metadata")
class MetadataProperties(
    var homepage: String = DEFAULT_HOMEPAGE,
    var register: String = DEFAULT_REGISTER,
    var features: Map<String, Any> = emptyMap(),
    var skinDomains: List<String> = emptyList(),
) {
    companion object {
        private const val DEFAULT_HOMEPAGE = "https://yggdrasil.localtest.me"
        private const val DEFAULT_REGISTER = "$DEFAULT_HOMEPAGE/auth/register"
    }
}