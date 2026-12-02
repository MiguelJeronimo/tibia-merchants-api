package com.miguel.tibia_merchants_api.domain.usecase

import com.miguel.tibia_merchants_api.domain.model.spells.Spells
import com.miguel.tibia_merchants_api.domain.repository.SpellsRepository

class UseCaseSpells(private val repository: SpellsRepository) {
    suspend fun spells(): Spells? = repository.spells()
}
