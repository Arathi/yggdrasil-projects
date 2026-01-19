package com.undsf.yggdrasil.api.schemas

import com.fasterxml.jackson.annotation.JsonInclude
import com.fasterxml.jackson.annotation.JsonProperty

class User(
    @get:JsonProperty
    @get:JsonInclude(JsonInclude.Include.NON_NULL)
    val username: String? = null,

    @get:JsonProperty
    @get:JsonInclude(JsonInclude.Include.NON_NULL)
    val properties: List<Property>? = null,

    @get:JsonProperty
    val id: String,
)