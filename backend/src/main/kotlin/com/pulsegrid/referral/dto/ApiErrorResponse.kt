package com.pulsegrid.referral.dto

import java.time.Instant

data class ApiErrorResponse(
    val message: String,
    val details: List<String>,
    val timestamp: Instant = Instant.now()
)
