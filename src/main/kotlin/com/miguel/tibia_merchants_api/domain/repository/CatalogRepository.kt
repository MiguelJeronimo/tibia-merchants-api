package com.miguel.tibia_merchants_api.domain.repository

import com.miguel.tibia_merchants_api.domain.model.Catalog

interface CatalogRepository {
    suspend fun catalog(): List<Catalog>?
}
