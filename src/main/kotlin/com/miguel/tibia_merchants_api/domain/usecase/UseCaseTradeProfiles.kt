package com.miguel.tibia_merchants_api.domain.usecase

import com.miguel.tibia_merchants_api.domain.model.trade.AddDto
import com.miguel.tibia_merchants_api.domain.model.trade.TradeProfileParamDto
import com.miguel.tibia_merchants_api.domain.model.trade.UserPublicProfileDto
import com.miguel.tibia_merchants_api.domain.repository.TradeProfilesRepository
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope

class UseCaseTradeProfiles(private val repository: TradeProfilesRepository) {

    /**
     * The ad and its market price are independent upstream calls, so they run
     * concurrently. Structured concurrency cancels the sibling if one fails.
     */
    suspend fun itemProfile(params: TradeProfileParamDto): AddDto = coroutineScope {
        val ad = async { repository.itemProfile(params) }
        val marketPrice = async { repository.marketPrice(params) }
        ad.await().copy(marketPrice = marketPrice.await())
    }

    suspend fun userProfile(
        username: String,
        productType: String? = null,
        sortType: Int = 3,
        page: Int = 1
    ): UserPublicProfileDto = repository.userPublicProfile(
        username = username,
        sortType = sortType,
        page = page,
        productType = productType
    )
}
