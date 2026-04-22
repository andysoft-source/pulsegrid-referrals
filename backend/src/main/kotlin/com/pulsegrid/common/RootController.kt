package com.pulsegrid.common

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

data class RootResponse(
    val message: String,
    val service: String,
    val frontend: String,
    val health: String
)

@RestController
class RootController {
    @GetMapping("/")
    fun root(): RootResponse = RootResponse(
        message = "PulseGrid backend is running",
        service = "pulsegrid-backend",
        frontend = "http://localhost:3000",
        health = "http://localhost:8080/health"
    )
}
