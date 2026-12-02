package com.miguel.tibia_merchants_api.domain.usecase

import com.miguel.tibia_merchants_api.domain.model.Catalog
import com.miguel.tibia_merchants_api.domain.repository.CatalogRepository

class UseCaseCatalog(private val repository: CatalogRepository) {
    suspend fun catalog(): List<Catalog>? = repository.catalog()
}
