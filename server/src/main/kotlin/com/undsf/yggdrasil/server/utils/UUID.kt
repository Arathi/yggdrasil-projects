package com.undsf.yggdrasil.server.utils

import java.util.UUID

val UUID.hexadecimal: String get() = this.toString().replace("-", "")

fun String.toUUID(): UUID = UUID.fromString(this)
