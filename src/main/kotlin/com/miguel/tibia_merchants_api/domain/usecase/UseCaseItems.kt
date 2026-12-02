package com.miguel.tibia_merchants_api.domain.usecase

import com.miguel.tibia_merchants_api.domain.model.ItemEquipment
import com.miguel.tibia_merchants_api.domain.model.ItemsCatalog
import com.miguel.tibia_merchants_api.domain.model.Profile
import com.miguel.tibia_merchants_api.domain.model.Weapons
import com.miguel.tibia_merchants_api.domain.repository.ItemsRepository

class UseCaseItems(private val repository: ItemsRepository) {
    suspend fun items(): ItemsCatalog? = repository.items()

    suspend fun item(name: String): Profile? = repository.item(name)

    /**
     * Resolves a category listing. [title] is the wiki section (e.g. "Weapons")
     * and [name] the concrete category inside it (e.g. "Axe Weapons").
     */
    suspend fun type(title: String, name: String): Any? = when (title.lowercase()) {
        "body equipment" -> repository.bodyEquipments(name)
        "weapons" -> repository.weapons(name)
        "household items" -> repository.household(name)
        "plants, animal products, food and drink" -> repository.others(name)
        "tools and other equipment" -> repository.othersEquipments(name)
        "other items" -> repository.otherItems(name)
        else -> null
    }

    suspend fun equipments(name: String): List<ItemEquipment>? = repository.bodyEquipments(name)

    suspend fun weapons(): Weapons? = repository.weapons()
}
