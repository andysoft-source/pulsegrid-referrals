package com.pulsegrid.referral.web

import com.pulsegrid.referral.dto.CreateReferralRequest
import com.pulsegrid.referral.dto.ReferralResponse
import com.pulsegrid.referral.service.ReferralService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

data class CreateReferralCreatedResponse(
    val referral: ReferralResponse,
    val message: String = "Referral created successfully"
)

@RestController
@RequestMapping("/referrals")
class ReferralController(
    private val referralService: ReferralService
) {
    @PostMapping
    fun createReferral(@Valid @RequestBody request: CreateReferralRequest): ResponseEntity<CreateReferralCreatedResponse> {
        val created = referralService.createReferral(request)
        return ResponseEntity.status(HttpStatus.CREATED).body(CreateReferralCreatedResponse(created))
    }

    @GetMapping
    fun listReferrals(): List<ReferralResponse> = referralService.listReferrals()
}
