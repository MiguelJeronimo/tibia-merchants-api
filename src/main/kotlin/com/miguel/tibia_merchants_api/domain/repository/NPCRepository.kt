package com.miguel.tibia_merchants_api.domain.repository

import com.miguel.tibia_merchants_api.domain.model.npc.NPCInfo

interface NPCRepository {
    suspend fun npc(name: String): Any?
    suspend fun npcInfo(name: String): NPCInfo?
}
