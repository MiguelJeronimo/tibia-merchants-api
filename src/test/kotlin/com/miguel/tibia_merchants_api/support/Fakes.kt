package com.miguel.tibia_merchants_api.support

import com.miguel.tibia_merchants_api.domain.model.Vocation
import com.miguel.tibia_merchants_api.domain.model.Vocations
import com.miguel.tibia_merchants_api.domain.model.trade.AddDto
import com.miguel.tibia_merchants_api.domain.model.trade.MarketPriceDto
import com.miguel.tibia_merchants_api.domain.model.trade.TradeProfileParamDto
import com.miguel.tibia_merchants_api.domain.model.trade.UserPublicProfileDto
import com.miguel.tibia_merchants_api.domain.repository.TradeProfilesRepository
import com.miguel.tibia_merchants_api.domain.repository.VocationsRepository

class FakeVocationsRepository(
    var list: List<Vocations>? = listOf(Vocations(name = "Knight", description = "Melee")),
    var failWith: Exception? = null
) : VocationsRepository {
    val calls = mutableListOf<String>()

    private fun vocation(name: String): Vocation? {
        calls += name
        failWith?.let { throw it }
        return Vocation(description = name)
    }

    override suspend fun vocations(): List<Vocations>? {
        failWith?.let { throw it }
        return list
    }
    override suspend fun sorcerer() = vocation("sorcerer")
    override suspend fun druid() = vocation("druid")
    override suspend fun knight() = vocation("knight")
    override suspend fun paladin() = vocation("paladin")
}

class FakeTradeProfilesRepository(
    private val ad: AddDto = AddDto(isActive = true),
    private val market: MarketPriceDto = MarketPriceDto(referencePrice = 100, sampleSize = 3, source = "test"),
    private val profileError: Exception? = null
) : TradeProfilesRepository {
    override suspend fun itemProfile(params: TradeProfileParamDto) = ad
    override suspend fun marketPrice(params: TradeProfileParamDto) = market
    override suspend fun userPublicProfile(username: String, sortType: Int, page: Int, productType: String?): UserPublicProfileDto {
        profileError?.let { throw it }
        return UserPublicProfileDto(avatar = username)
    }
}
