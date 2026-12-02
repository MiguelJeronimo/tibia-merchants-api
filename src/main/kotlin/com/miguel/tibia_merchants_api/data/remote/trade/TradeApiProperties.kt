package com.miguel.tibia_merchants_api.data.remote.trade

import jakarta.validation.constraints.NotBlank
import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.validation.annotation.Validated

/**
 * Tibia Trade endpoints. Bound from application.properties, which reads the env vars
 * url_trade, url_trade_img, url_trade_house_img and url_trade_house_screens.
 *
 * Validated at startup: a missing variable fails fast with a clear message instead of
 * WebClient silently calling 127.0.0.1:80 at request time.
 */
@Validated
@ConfigurationProperties(prefix = "tibia.trade")
data class TradeApiProperties(
    @field:NotBlank(message = "set the env var url_trade (Tibia Trade API base URL)")
    val baseUrl: String = "",
    @field:NotBlank(message = "set the env var url_trade_img (item image URL prefix)")
    val imageUrl: String = "",
    @field:NotBlank(message = "set the env var url_trade_house_img (house image URL prefix)")
    val houseImageUrl: String = "",
    @field:NotBlank(message = "set the env var url_trade_house_screens (house screenshot URL prefix)")
    val houseScreenshotUrl: String = ""
)
