package com.miguel.tibia_merchants_api.domain.repository

import com.miguel.tibia_merchants_api.domain.model.Blessing

interface BlessingsRepository {
    suspend fun blessings(): Blessing?
}
