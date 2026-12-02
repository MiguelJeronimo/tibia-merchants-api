package com.miguel.tibia_merchants_api.domain.usecase

import com.miguel.tibia_merchants_api.domain.model.Imbuements
import com.miguel.tibia_merchants_api.domain.repository.EmbuimentsRepository

class UseCaseEmbuiments(private val repository: EmbuimentsRepository) {
    suspend fun embuiment(): Imbuements? = repository.getEmbuiments()
}
