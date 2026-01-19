package com.undsf.yggdrasil.api.schemas

import com.fasterxml.jackson.annotation.JsonInclude
import com.fasterxml.jackson.annotation.JsonProperty

class AuthenticateResponse(
    @get:JsonProperty
    @get:JsonInclude(JsonInclude.Include.NON_NULL)
    val user: User? = null,

    @get:JsonProperty
    val clientToken: String,

    @get:JsonProperty
    val accessToken: String,

    @get:JsonProperty
    val availableProfiles: List<Profile>,

    @get:JsonProperty
    val selectedProfile: Profile?
)