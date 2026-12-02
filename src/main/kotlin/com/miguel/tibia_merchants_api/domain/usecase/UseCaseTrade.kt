package com.miguel.tibia_merchants_api.domain.usecase

import com.miguel.tibia_merchants_api.domain.model.trade.AllItems
import com.miguel.tibia_merchants_api.domain.model.trade.TcPriceDto
import com.miguel.tibia_merchants_api.domain.model.trade.TradeItemsQuery
import com.miguel.tibia_merchants_api.domain.repository.TradeRepository

class UseCaseTrade(private val repository: TradeRepository) {
    suspend fun getItems(query: TradeItemsQuery): AllItems = repository.getItems(query)

    suspend fun getTibiaCoinPrices(): List<TcPriceDto> = repository.getTibiaCoinPrices()
}
