package com.phloots.dex.apiserver.server

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class ApiServer

fun main(args: Array<String>) {
    runApplication<ApiServer>(*args)
}
