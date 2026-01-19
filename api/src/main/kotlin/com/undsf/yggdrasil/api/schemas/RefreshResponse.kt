package com.undsf.yggdrasil.api.schemas

import com.fasterxml.jackson.annotation.JsonInclude
import com.fasterxml.jackson.annotation.JsonProperty

class RefreshResponse(
    @get:JsonProperty
    val accessToken: String,

    @get:JsonProperty
    val clientToken: String,

    @get:JsonProperty
    val selectedProfile: Profile,

    @get:JsonProperty
    @get:JsonInclude(JsonInclude.Include.NON_NULL)
    val user: User? = null,
)