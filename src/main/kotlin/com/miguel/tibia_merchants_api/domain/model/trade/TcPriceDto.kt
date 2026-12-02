package com.miguel.tibia_merchants_api.domain.model.trade

data class TcPriceDto(
    val worldName: String? = null,
    val buyAveragePrice: Number? = null,
    val buyHighestPrice: Number? = null,
    val sellLowestPrice: Number? = null,
    val sellAveragePrice: Number? = null,
    val createdAt: String? = null
)
