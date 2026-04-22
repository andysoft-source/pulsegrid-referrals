package com.pulsegrid.referral.dto

import com.pulsegrid.referral.domain.Priority
import com.pulsegrid.referral.domain.ReferralStatus
import java.time.Instant
import java.time.LocalDate

data class ReferralResponse(
    val id: String,
    val patientName: String,
    val dateOfBirth: LocalDate,
    val reason: String,
    val priority: Priority,
    val status: ReferralStatus,
    val createdAt: Instant
)
