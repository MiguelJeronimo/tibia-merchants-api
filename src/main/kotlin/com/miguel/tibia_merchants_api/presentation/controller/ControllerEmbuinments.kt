package com.miguel.tibia_merchants_api.presentation.controller

import com.miguel.tibia_merchants_api.domain.usecase.UseCaseEmbuiments
import com.miguel.tibia_merchants_api.presentation.error.orBadRequest
import com.miguel.tibia_merchants_api.presentation.model.Response
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1")
class ControllerEmbuinments(private val useCase: UseCaseEmbuiments) {

    @GetMapping("/embuinments")
    suspend fun embuiments(): ResponseEntity<Response> {
        val imbuements = useCase.embuiment().orBadRequest("Error getting embuinments")
        return ResponseEntity.ok(Response(200, imbuements))
    }
}
