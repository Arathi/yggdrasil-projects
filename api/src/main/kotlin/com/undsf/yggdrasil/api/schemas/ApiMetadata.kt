package com.undsf.yggdrasil.api.schemas

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonProperty

class ApiMetadata(
    @get:JsonProperty
    val meta: Meta,

    @get:JsonProperty
    val skinDomains: List<String>,

    @get:JsonProperty("signaturePublickey")
    val signaturePublicKey: String,
) {
    class Meta(
        @get:JsonProperty
        val serverName: String,

        @get:JsonProperty
        val implementationName: String,

        @get:JsonProperty
        val implementationVersion: String,

        @get:JsonProperty
        val links: Links,

        @JsonAnyGetter
        val features: Map<String, Any>,
    )

    class Links(
        val homepage: String,
        val register: String,
    )
}