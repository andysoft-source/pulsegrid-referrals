package com.pulsegrid.referral.domain

import java.time.Instant
import java.time.LocalDate

data class Referral(
    val id: String,
    val patientName: String,
    val dateOfBirth: LocalDate,
    val reason: String,
    val priority: Priority,
    val status: ReferralStatus,
    val createdAt: Instant
)
