package com.miguel.tibia_merchants_api.presentation.controller

import com.miguel.tibia_merchants_api.domain.usecase.UseCaseBlessings
import com.miguel.tibia_merchants_api.presentation.error.orBadRequest
import com.miguel.tibia_merchants_api.presentation.model.Response
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1")
class ControllerBlessings(private val useCaseBlessings: UseCaseBlessings) {

    @GetMapping("/blessings")
    suspend fun blessings(): ResponseEntity<Response> {
        val blessings = useCaseBlessings.blessings().orBadRequest("Error getting vocation")
        return ResponseEntity.ok(Response(200, blessings))
    }
}
