package com.miguel.tibia_merchants_api.domain.usecase

import com.miguel.tibia_merchants_api.domain.model.npc.NPCInfo
import com.miguel.tibia_merchants_api.domain.repository.NPCRepository

class UseCaseNPC(private val repository: NPCRepository) {
    suspend fun npc(name: String): Any? = repository.npc(name)

    suspend fun npcInfo(name: String): NPCInfo? = repository.npcInfo(name)
}
