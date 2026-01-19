package com.undsf.yggdrasil.server.utils

import org.junit.jupiter.api.Test
import java.util.UUID

class UUIDTests {
    @Test
    fun testHexadecimal() {
        for (i in 0 until 100) {
            val uuid = UUID.randomUUID()
            println(uuid.hexadecimal)
        }
    }

    @Test
    fun testToUUID() {

    }
}