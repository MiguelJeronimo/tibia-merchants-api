package com.miguel.tibia_merchants_api.domain.repository

import com.miguel.tibia_merchants_api.domain.model.Imbuements

interface EmbuimentsRepository {
    suspend fun getEmbuiments(): Imbuements?
}
