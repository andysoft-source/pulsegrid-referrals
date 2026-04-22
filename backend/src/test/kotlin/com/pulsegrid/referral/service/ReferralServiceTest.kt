package com.pulsegrid.referral.service

import com.pulsegrid.referral.domain.Priority
import com.pulsegrid.referral.dto.CreateReferralRequest
import com.pulsegrid.referral.repository.InMemoryReferralRepository
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Test
import java.time.LocalDate

class ReferralServiceTest {
    private val repository = InMemoryReferralRepository()
    private val service = ReferralService(repository)

    @Test
    fun `createReferral stores a normalized referral`() {
        val response = service.createReferral(
            CreateReferralRequest(
                patientName = "  Emily Carter  ",
                dateOfBirth = LocalDate.of(1987, 5, 14),
                reason = "  Specialist review for knee pain.  ",
                priority = Priority.HIGH
            )
        )

        assertNotNull(response.id)
        assertEquals("Emily Carter", response.patientName)
        assertEquals("Specialist review for knee pain.", response.reason)
        assertEquals(Priority.HIGH, response.priority)
    }
}
