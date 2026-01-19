package com.undsf.yggdrasil.server.exceptions

class TokenNotFoundException(
    val accessToken: String
): BasicException("找不到Token（$accessToken）")