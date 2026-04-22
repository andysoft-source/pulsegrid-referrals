package com.pulsegrid

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
open class PulseGridApplication

fun main(args: Array<String>) {
    runApplication<PulseGridApplication>(*args)
}
