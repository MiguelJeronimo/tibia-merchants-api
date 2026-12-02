package com.miguel.tibia_merchants_api.domain.repository

import com.miguel.tibia_merchants_api.domain.model.trade.AddDto
import com.miguel.tibia_merchants_api.domain.model.trade.MarketPriceDto
import com.miguel.tibia_merchants_api.domain.model.trade.TradeProfileParamDto
import com.miguel.tibia_merchants_api.domain.model.trade.UserPublicProfileDto

interface TradeProfilesRepository {
    suspend fun itemProfile(params: TradeProfileParamDto): AddDto
    suspend fun marketPrice(params: TradeProfileParamDto): MarketPriceDto

    /** @throws com.miguel.tibia_merchants_api.domain.exception.UserProfileNotFoundException when the user does not exist. */
    suspend fun userPublicProfile(
        username: String,
        sortType: Int = 3,
        page: Int = 1,
        productType: String? = null
    ): UserPublicProfileDto
}
