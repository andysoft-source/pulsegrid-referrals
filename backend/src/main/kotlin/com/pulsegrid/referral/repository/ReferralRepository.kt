package com.pulsegrid.referral.repository

import com.pulsegrid.referral.domain.Referral

interface ReferralRepository {
    fun save(referral: Referral): Referral
    fun findAll(): List<Referral>
}
