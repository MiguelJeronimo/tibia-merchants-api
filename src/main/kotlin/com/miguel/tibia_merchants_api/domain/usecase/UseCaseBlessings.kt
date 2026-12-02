package com.miguel.tibia_merchants_api.domain.usecase

import com.miguel.tibia_merchants_api.domain.model.Blessing
import com.miguel.tibia_merchants_api.domain.repository.BlessingsRepository

class UseCaseBlessings(private val repository: BlessingsRepository) {
    suspend fun blessings(): Blessing? = repository.blessings()
}
