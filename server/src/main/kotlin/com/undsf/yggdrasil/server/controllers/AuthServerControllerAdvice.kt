package com.undsf.yggdrasil.server.controllers

import com.undsf.yggdrasil.api.schemas.ErrorResponse
import com.undsf.yggdrasil.server.annotations.AuthenticateByAccessToken
import com.undsf.yggdrasil.server.annotations.AuthenticateByUsername
import com.undsf.yggdrasil.server.domains.Account
import com.undsf.yggdrasil.server.exceptions.TokenNotFoundException
import com.undsf.yggdrasil.server.exceptions.UserNotFoundException
import com.undsf.yggdrasil.server.services.AccountService
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.ModelAttribute
import org.springframework.web.bind.annotation.RestControllerAdvice
import org.springframework.web.method.HandlerMethod

@RestControllerAdvice(assignableTypes = [AuthServerController::class])
class AuthServerControllerAdvice {
    companion object {
        private val logger = LoggerFactory.getLogger(this::class.java)
    }

    @ExceptionHandler(UserNotFoundException::class)
    fun handleUserNotFound(
        exception: UserNotFoundException,
        response: HttpServletResponse
    ): ErrorResponse {
        logger.error("找不到用户 {}", exception.id ?: exception.message ?: "")
        response.status = 403
        return ErrorResponse(
            "ForbiddenOperationException",
            null,
            "Invalid credentials. Invalid username or password."
        )
    }

    @ExceptionHandler(TokenNotFoundException::class)
    fun handleTokenNotFound(
        exception: TokenNotFoundException,
        response: HttpServletResponse
    ): ErrorResponse {
        logger.error("找不到Token {}", exception.accessToken)
        response.status = 403
        return ErrorResponse(
            "TooManyRequestsException",
            null,
            "Token does not exist"
        )
    }
}