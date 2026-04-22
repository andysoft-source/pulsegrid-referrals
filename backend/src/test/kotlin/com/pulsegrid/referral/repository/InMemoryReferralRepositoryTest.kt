package com.pulsegrid.referral.repository

import com.pulsegrid.referral.domain.Priority
import com.pulsegrid.referral.domain.Referral
import com.pulsegrid.referral.domain.ReferralStatus
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import java.time.Instant
import java.time.LocalDate

class InMemoryReferralRepositoryTest {
    private val repository = InMemoryReferralRepository()

    @Test
    fun `repository starts with seed referrals`() {
        val referrals = repository.findAll()

        assertTrue(referrals.size >= 2)
        assertTrue(referrals.any { it.patientName == "Emily Carter" })
        assertTrue(referrals.any { it.patientName == "John Smith" })
    }

    @Test
    fun `save adds new referral to the front of the list`() {
        val created = repository.save(
            Referral(
                id = "ref_custom_001",
                patientName = "Sarah Johnson",
                dateOfBirth = LocalDate.of(1991, 2, 10),
                reason = "Dermatology review for a persistent rash.",
                priority = Priority.LOW,
                status = ReferralStatus.CREATED,
                createdAt = Instant.parse("2026-04-22T10:15:00Z")
            )
        )

        assertEquals("ref_custom_001", created.id)
        assertEquals("Sarah Johnson", repository.findAll().first().patientName)
    }
}
