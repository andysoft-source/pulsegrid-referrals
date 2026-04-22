package com.pulsegrid.referral.dto

import com.pulsegrid.referral.domain.Priority
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.PastOrPresent
import jakarta.validation.constraints.Size
import java.time.LocalDate

data class CreateReferralRequest(
    @field:NotBlank
    @field:Size(min = 2, max = 120)
    val patientName: String,

    @field:NotNull
    @field:PastOrPresent
    val dateOfBirth: LocalDate,

    @field:NotBlank
    @field:Size(min = 10, max = 500)
    val reason: String,

    @field:NotNull
    val priority: Priority
)
