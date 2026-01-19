package com.undsf.yggdrasil.api.schemas

class ErrorResponse(
    val error: String,
    val cause: String? = null,
    val errorMessage: String,
)