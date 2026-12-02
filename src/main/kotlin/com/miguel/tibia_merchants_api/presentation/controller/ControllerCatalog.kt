package com.miguel.tibia_merchants_api.presentation.controller

import com.miguel.tibia_merchants_api.domain.usecase.UseCaseCatalog
import com.miguel.tibia_merchants_api.presentation.error.orBadRequest
import com.miguel.tibia_merchants_api.presentation.model.Response
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1")
class ControllerCatalog(private val useCaseCatalog: UseCaseCatalog) {

    @GetMapping("/catalog")
    suspend fun catalog(): ResponseEntity<Response> {
        val catalog = useCaseCatalog.catalog().orBadRequest("Error getting catalog list")
        return ResponseEntity.ok(Response(200, catalog))
    }
}
