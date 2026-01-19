package com.undsf.yggdrasil.api.schemas

class TokenPayload(
    val id: String,

    /**
     * 用户ID
     */
    val sub: String,

    val aud: String,

    val nbf: Long,

    val exp: Long,

    val scopes: List<String>,

    val selectedProfile: String,

    val iat: Long,

    /**
     * LittleSkin: Yggdrasil Connect
     */
    val iss: String,
) {
}