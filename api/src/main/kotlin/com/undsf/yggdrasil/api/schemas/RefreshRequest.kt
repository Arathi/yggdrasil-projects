package com.undsf.yggdrasil.api.schemas

class RefreshRequest(
    accessToken: String,
    clientToken: String? = null,
    val selectedProfile: Profile? = null,
    val requestUser: Boolean? = null,
): AccessTokenRequest(accessToken, clientToken)