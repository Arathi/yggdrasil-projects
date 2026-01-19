package com.undsf.yggdrasil.api.schemas

open class UsernameRequest(
    val username: String,
    val password: String,
)

typealias SignoutRequest = UsernameRequest
