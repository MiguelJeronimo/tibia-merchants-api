package com.miguel.tibia_merchants_api.presentation.controller

import com.miguel.tibia_merchants_api.domain.model.trade.TradeProfileParamDto
import com.miguel.tibia_merchants_api.domain.usecase.UseCaseTradeProfiles
import com.miguel.tibia_merchants_api.presentation.model.Response
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1")
class ControllerTradeProfiles(private val useCase: UseCaseTradeProfiles) {

    @GetMapping("/trade/item-profiles")
    suspend fun getTradeProfiles(
        @RequestParam("id") id: Long?,
        @RequestParam("itemId") itemId: Long?,
        @RequestParam("itemTear") itemTear: Int?,
        @RequestParam("currencyType") currencyType: Int?,
        @RequestParam("type") type: Int?
    ): ResponseEntity<Response> {
        val params = TradeProfileParamDto(
            id = id,
            itemId = itemId,
            itemTear = itemTear,
            currencyType = currencyType,
            type = type
        )
        return ResponseEntity.ok(Response(200, useCase.itemProfile(params)))
    }

    @GetMapping("/trade/user-profile")
    suspend fun getUserProfile(
        @RequestParam("username") username: String,
        @RequestParam("productType", required = false) productType: String?,
        @RequestParam("sortType", defaultValue = "3") sortType: Int,
        @RequestParam("page", defaultValue = "1") page: Int
    ): ResponseEntity<Response> {
        val profile = useCase.userProfile(
            username = username,
            productType = productType,
            sortType = sortType,
            page = page
        )
        return ResponseEntity.ok(Response(200, profile))
    }
}
