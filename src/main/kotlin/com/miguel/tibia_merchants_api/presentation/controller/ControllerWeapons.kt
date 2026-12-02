package com.miguel.tibia_merchants_api.presentation.controller

import com.miguel.tibia_merchants_api.domain.usecase.UseCaseItems
import com.miguel.tibia_merchants_api.presentation.error.orBadRequest
import com.miguel.tibia_merchants_api.presentation.model.Response
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1")
class ControllerWeapons(private val useCase: UseCaseItems) {

    @GetMapping("/weapons")
    suspend fun weapons(): ResponseEntity<Response> {
        val weapons = useCase.weapons().orBadRequest("Error getting weapon list")
        return ResponseEntity.ok(Response(200, weapons))
    }
}
