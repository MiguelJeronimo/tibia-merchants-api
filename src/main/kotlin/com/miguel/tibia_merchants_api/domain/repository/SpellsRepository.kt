package com.miguel.tibia_merchants_api.domain.repository

import com.miguel.tibia_merchants_api.domain.model.spells.Spells

interface SpellsRepository {
    suspend fun spells(): Spells?
}
