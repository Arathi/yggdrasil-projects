package com.undsf.yggdrasil.api.schemas

class AuthenticateRequest (
    val agent: Agent,
    username: String,
    password: String,
    val clientToken: String? = null,
    val requestUser: Boolean? = null,
): UsernameRequest(username, password)