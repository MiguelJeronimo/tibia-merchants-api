package com.miguel.tibia_merchants_api.presentation.controller

import com.miguel.tibia_merchants_api.domain.usecase.UseCaseNPC
import org.springframework.web.bind.annotation.PathVariable
import com.miguel.tibia_merchants_api.presentation.error.orBadRequest
import com.miguel.tibia_merchants_api.presentation.model.Response
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1")
class ControllerNPCInfo(private val useCaseNPC: UseCaseNPC) {

    @GetMapping("/npc/{name}")
    suspend fun npcInfo(@PathVariable name: String): ResponseEntity<Response> {
        val npc = useCaseNPC.npcInfo(name = name).orBadRequest("NPC is not exits")
        return ResponseEntity.ok(Response(200, npc))
    }
}
