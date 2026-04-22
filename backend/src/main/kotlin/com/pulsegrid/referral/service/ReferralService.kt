package com.pulsegrid.referral.service

import com.pulsegrid.referral.domain.Referral
import com.pulsegrid.referral.domain.ReferralStatus
import com.pulsegrid.referral.dto.CreateReferralRequest
import com.pulsegrid.referral.dto.ReferralResponse
import com.pulsegrid.referral.repository.ReferralRepository
import org.springframework.stereotype.Service
import java.time.Clock
import java.time.Instant
import java.util.UUID

@Service
class ReferralService(
    private val repository: ReferralRepository
) {
    private val clock: Clock = Clock.systemUTC()

    fun createReferral(request: CreateReferralRequest): ReferralResponse {
        val referral = Referral(
            id = "ref_${UUID.randomUUID()}",
            patientName = request.patientName.trim(),
            dateOfBirth = request.dateOfBirth,
            reason = request.reason.trim(),
            priority = request.priority,
            status = ReferralStatus.CREATED,
            createdAt = Instant.now(clock)
        )

        return repository.save(referral).toResponse()
    }

    fun listReferrals(): List<ReferralResponse> = repository.findAll().map { it.toResponse() }

    private fun Referral.toResponse(): ReferralResponse = ReferralResponse(
        id = id,
        patientName = patientName,
        dateOfBirth = dateOfBirth,
        reason = reason,
        priority = priority,
        status = status,
        createdAt = createdAt
    )
}
