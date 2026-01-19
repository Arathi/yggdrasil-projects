package com.undsf.yggdrasil.server.controllers

import jakarta.servlet.ReadListener
import jakarta.servlet.ServletInputStream
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletRequestWrapper
import org.springframework.util.StreamUtils
import java.io.ByteArrayInputStream

class PreprocessRequestWrapper(
    request: HttpServletRequest
): HttpServletRequestWrapper(request) {
    private val bytes: ByteArray = StreamUtils.copyToByteArray(
        request.inputStream
    )

    override fun getInputStream(): ServletInputStream? {
        return PreprocessInputStream(bytes)
    }
}

class PreprocessInputStream(bytes: ByteArray): ServletInputStream() {
    private val inputStream: ByteArrayInputStream = ByteArrayInputStream(bytes)

    override fun read(): Int {
        return inputStream.read()
    }

    override fun isFinished(): Boolean {
        return inputStream.available() > 0
    }

    override fun isReady(): Boolean {
        return inputStream.available() > 0
    }

    override fun setReadListener(listener: ReadListener) {
        return setReadListener(listener)
    }
}
