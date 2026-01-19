package com.undsf.yggdrasil.api.schemas

open class AccessTokenRequest(
    val accessToken: String,
    val clientToken: String? = null,
)

typealias ValidateRequest = AccessTokenRequest
typealias InvalidateRequest = AccessTokenRequest
