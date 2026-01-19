package com.undsf.yggdrasil.server.exceptions

import java.util.UUID

class UserNotFoundException(
    val id: UUID? = null,
    val username: String? = null,
): BasicException("找不到用户（id=${id}/username=${username}）")