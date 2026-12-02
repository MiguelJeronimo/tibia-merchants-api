package com.miguel.tibia_merchants_api.presentation.controller

import com.miguel.tibia_merchants_api.domain.usecase.UseCaseVocations
import org.springframework.web.bind.annotation.PathVariable
import com.miguel.tibia_merchants_api.presentation.error.orBadRequest
import com.miguel.tibia_merchants_api.presentation.model.Response
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1")
class ControllerVocations(private val useCaseVocations: UseCaseVocations) {

    @GetMapping("/vocations")
    suspend fun vocations(): ResponseEntity<Response> {
        val vocations = useCaseVocations.vocations().orBadRequest("Error getting vocation list")
        return ResponseEntity.ok(Response(200, vocations))
    }

    @GetMapping("/vocation/{vocation}")
    suspend fun vocation(@PathVariable vocation: String): ResponseEntity<Response> {
        val result = useCaseVocations.vocation(vocation).orBadRequest("Error getting vocation")
        return ResponseEntity.ok(Response(200, result))
    }
}
