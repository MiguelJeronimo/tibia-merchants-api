package com.miguel.tibia_merchants_api.domain.repository

import com.miguel.tibia_merchants_api.domain.model.trade.AllItems
import com.miguel.tibia_merchants_api.domain.model.trade.TcPriceDto
import com.miguel.tibia_merchants_api.domain.model.trade.TradeItemsQuery

interface TradeRepository {
    /** @throws com.miguel.tibia_merchants_api.domain.exception.ResourceNotFoundException when Tibia Trade cannot serve the listing. */
    suspend fun getItems(query: TradeItemsQuery): AllItems

    /** @throws com.miguel.tibia_merchants_api.domain.exception.ResourceNotFoundException when Tibia Trade cannot serve the prices. */
    suspend fun getTibiaCoinPrices(): List<TcPriceDto>
}
