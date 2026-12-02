package com.miguel.tibia_merchants_api.data.remote.trade

import org.springframework.boot.context.properties.ConfigurationProperties

/**
 * Tibia Trade endpoints. Bound from application.properties, which in turn reads the
 * env vars url_trade, url_trade_img, url_trade_house_img and url_trade_house_screens.
 */
@ConfigurationProperties(prefix = "tibia.trade")
data class TradeApiProperties(
    val baseUrl: String = "",
    val imageUrl: String = "",
    val houseImageUrl: String = "",
    val houseScreenshotUrl: String = ""
)
