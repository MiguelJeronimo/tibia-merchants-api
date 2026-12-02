package com.miguel.tibia_merchants_api.presentation.controller

import com.miguel.tibia_merchants_api.domain.model.trade.TradeItemsQuery
import com.miguel.tibia_merchants_api.domain.usecase.UseCaseTrade
import com.miguel.tibia_merchants_api.presentation.model.Response
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1")
class ControllerTrade(private val useCase: UseCaseTrade) {

    @GetMapping("/trade/items")
    suspend fun getItems(
        @RequestParam("sortType", defaultValue = "3") sortType: Int,
        @RequestParam("page", defaultValue = "1") page: Int,
        @RequestParam("productType", required = false) productType: String?
    ): ResponseEntity<Response> {
        val items = useCase.getItems(TradeItemsQuery(sortType = sortType, page = page, productType = productType))
        return ResponseEntity.ok(Response(200, items))
    }
}
