package com.pulsegrid.referral.repository

import com.pulsegrid.referral.domain.Referral
import com.pulsegrid.referral.domain.Priority
import com.pulsegrid.referral.domain.ReferralStatus
import org.springframework.stereotype.Repository
import java.time.Instant
import java.time.LocalDate
import java.util.concurrent.ConcurrentHashMap

@Repository
class InMemoryReferralRepository : ReferralRepository {
    private val storage = ConcurrentHashMap<String, Referral>()

    init {
        seed()
    }

    override fun save(referral: Referral): Referral {
        storage[referral.id] = referral
        return referral
    }

    override fun findAll(): List<Referral> = storage.values.sortedByDescending { it.createdAt }

    private fun seed() {
        val sampleReferrals = listOf(
            Referral(
                id = "ref_seed_001",
                patientName = "Emily Carter",
                dateOfBirth = LocalDate.of(1987, 5, 14),
                reason = "Orthopedic review for persistent knee pain.",
                priority = Priority.MEDIUM,
                status = ReferralStatus.CREATED,
                createdAt = Instant.parse("2026-04-21T08:30:00Z")
            ),
            Referral(
                id = "ref_seed_002",
                patientName = "John Smith",
                dateOfBirth = LocalDate.of(1979, 11, 3),
                reason = "Cardiology follow-up after elevated blood pressure screening.",
                priority = Priority.HIGH,
                status = ReferralStatus.CREATED,
                createdAt = Instant.parse("2026-04-20T14:10:00Z")
            )
        )

        sampleReferrals.forEach { storage[it.id] = it }
    }
}
