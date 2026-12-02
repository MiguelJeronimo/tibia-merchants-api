package com.miguel.tibia_merchants_api.domain.repository

import com.miguel.tibia_merchants_api.domain.model.Vocation
import com.miguel.tibia_merchants_api.domain.model.Vocations

interface VocationsRepository {
    suspend fun vocations(): List<Vocations>?
    suspend fun sorcerer(): Vocation?
    suspend fun druid(): Vocation?
    suspend fun knight(): Vocation?
    suspend fun paladin(): Vocation?
}
