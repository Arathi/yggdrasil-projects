package com.undsf.yggdrasil.server.utils

import java.time.Instant
import java.util.Date

fun Instant.toDate() = Date.from(this)
