package com.miguel.tibia_merchants_api.domain.repository

import com.miguel.tibia_merchants_api.domain.model.ItemEquipment
import com.miguel.tibia_merchants_api.domain.model.ItemsCatalog
import com.miguel.tibia_merchants_api.domain.model.Profile
import com.miguel.tibia_merchants_api.domain.model.Weapons

interface ItemsRepository {
    suspend fun items(): ItemsCatalog?
    suspend fun item(name: String): Profile?
    suspend fun bodyEquipments(name: String): List<ItemEquipment>?
    suspend fun weapons(name: String): Any?
    suspend fun weapons(): Weapons?
    suspend fun household(name: String): Any?
    suspend fun others(name: String): Any?
    suspend fun othersEquipments(name: String): Any?
    suspend fun otherItems(name: String): Any?
}
