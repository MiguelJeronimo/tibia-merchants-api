package com.miguel.tibia_merchants_api.domain.usecase

import com.miguel.tibia_merchants_api.domain.model.Vocation
import com.miguel.tibia_merchants_api.domain.model.Vocations
import com.miguel.tibia_merchants_api.domain.repository.VocationsRepository

class UseCaseVocations(private val repository: VocationsRepository) {
    suspend fun vocations(): List<Vocations>? = repository.vocations()

    suspend fun vocation(name: String): Vocation? = when (name.lowercase()) {
        "sorcerer" -> repository.sorcerer()
        "druid" -> repository.druid()
        "knight" -> repository.knight()
        "paladin" -> repository.paladin()
        else -> null
    }
}
