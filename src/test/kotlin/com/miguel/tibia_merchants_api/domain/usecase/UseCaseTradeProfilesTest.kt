package com.miguel.tibia_merchants_api.domain.usecase

import com.miguel.tibia_merchants_api.domain.model.trade.MarketPriceDto
import com.miguel.tibia_merchants_api.domain.model.trade.TradeProfileParamDto
import com.miguel.tibia_merchants_api.support.FakeTradeProfilesRepository
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class UseCaseTradeProfilesTest {

    @Test
    fun `item profile is merged with its market price`() = runTest {
        val market = MarketPriceDto(referencePrice = 42, sampleSize = 1, source = "unit")
        val useCase = UseCaseTradeProfiles(FakeTradeProfilesRepository(market = market))

        val result = useCase.itemProfile(TradeProfileParamDto(id = 1))

        assertTrue(result.isActive)
        assertEquals(market, result.marketPrice)
    }
}
