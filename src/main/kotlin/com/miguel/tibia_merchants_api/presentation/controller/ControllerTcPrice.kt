package com.miguel.tibia_merchants_api.presentation.controller

import com.miguel.tibia_merchants_api.domain.usecase.UseCaseTrade
import com.miguel.tibia_merchants_api.presentation.model.Response
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1")
class ControllerTcPrice(private val useCase: UseCaseTrade) {

    @GetMapping("/tibiaCoin/price")
    suspend fun tibiaCoinsPrice(): ResponseEntity<Response> =
        ResponseEntity.ok(Response(200, useCase.getTibiaCoinPrices()))
}
