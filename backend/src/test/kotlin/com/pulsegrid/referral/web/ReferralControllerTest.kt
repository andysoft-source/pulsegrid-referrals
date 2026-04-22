package com.pulsegrid.referral.web

import com.fasterxml.jackson.databind.ObjectMapper
import com.pulsegrid.referral.domain.Priority
import com.pulsegrid.referral.domain.ReferralStatus
import com.pulsegrid.referral.dto.ReferralResponse
import com.pulsegrid.referral.service.ReferralService
import org.junit.jupiter.api.Test
import org.mockito.kotlin.any
import org.mockito.kotlin.whenever
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.boot.test.mock.mockito.MockBean
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.get
import org.springframework.test.web.servlet.post
import java.time.Instant
import java.time.LocalDate

@WebMvcTest(ReferralController::class)
class ReferralControllerTest {
    @Autowired
    private lateinit var mockMvc: MockMvc

    @Autowired
    private lateinit var objectMapper: ObjectMapper

    @MockBean
    private lateinit var referralService: ReferralService

    @Test
    fun `createReferral returns created response`() {
        whenever(referralService.createReferral(any())).thenReturn(
            ReferralResponse(
                id = "ref_123",
                patientName = "John Smith",
                dateOfBirth = LocalDate.of(1990, 4, 15),
                reason = "Routine specialist referral",
                priority = Priority.MEDIUM,
                status = ReferralStatus.CREATED,
                createdAt = Instant.parse("2026-04-22T00:00:00Z")
            )
        )

        val payload = mapOf(
            "patientName" to "John Smith",
            "dateOfBirth" to "1990-04-15",
            "reason" to "Routine specialist referral",
            "priority" to "MEDIUM"
        )

        mockMvc.post("/referrals") {
            contentType = MediaType.APPLICATION_JSON
            content = objectMapper.writeValueAsString(payload)
        }.andExpect {
            status { isCreated() }
            jsonPath("$.message") { value("Referral created successfully") }
            jsonPath("$.referral.id") { value("ref_123") }
            jsonPath("$.referral.patientName") { value("John Smith") }
        }
    }

    @Test
    fun `createReferral rejects invalid payload`() {
        val payload = mapOf(
            "patientName" to "",
            "dateOfBirth" to "1990-04-15",
            "reason" to "short",
            "priority" to "LOW"
        )

        mockMvc.post("/referrals") {
            contentType = MediaType.APPLICATION_JSON
            content = objectMapper.writeValueAsString(payload)
        }.andExpect {
            status { isBadRequest() }
            jsonPath("$.message") { value("Validation failed") }
        }
    }

    @Test
    fun `createReferral rejects malformed json`() {
        mockMvc.post("/referrals") {
            contentType = MediaType.APPLICATION_JSON
            content = """{"patientName": "John Smith", """
        }.andExpect {
            status { isBadRequest() }
            jsonPath("$.message") { value("Malformed request body") }
        }
    }

    @Test
    fun `listReferrals returns referrals`() {
        whenever(referralService.listReferrals()).thenReturn(
            listOf(
                ReferralResponse(
                    id = "ref_123",
                    patientName = "John Smith",
                    dateOfBirth = LocalDate.of(1990, 4, 15),
                    reason = "Routine specialist referral",
                    priority = Priority.MEDIUM,
                    status = ReferralStatus.CREATED,
                    createdAt = Instant.parse("2026-04-22T00:00:00Z")
                )
            )
        )

        mockMvc.get("/referrals").andExpect {
            status { isOk() }
            jsonPath("$[0].id") { value("ref_123") }
            jsonPath("$[0].patientName") { value("John Smith") }
        }
    }
}
