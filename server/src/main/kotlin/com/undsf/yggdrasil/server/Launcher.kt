package com.undsf.yggdrasil.server

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication(scanBasePackages = ["com.undsf.yggdrasil"])
class Launcher

fun main(args: Array<String>) {
    runApplication<Launcher>(*args)
}
