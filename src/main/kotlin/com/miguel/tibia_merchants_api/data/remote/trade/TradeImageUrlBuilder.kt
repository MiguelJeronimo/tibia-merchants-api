package com.miguel.tibia_merchants_api.data.remote.trade

import org.springframework.stereotype.Component

/** Builds the public image URLs that Tibia Trade does not return directly. */
@Component
class TradeImageUrlBuilder(properties: TradeApiProperties) {
    private val itemImageUrl = properties.imageUrl.trim()
    private val houseImageUrl = properties.houseImageUrl.trim()
    private val houseScreenshotUrl = properties.houseScreenshotUrl.trim()

    /** Item image when [itemName] is known, otherwise the house image for [tibiaId]. */
    fun imageUrl(itemName: String?, tibiaId: Int?): String {
        if (itemName == null) return "$houseImageUrl$tibiaId"
        return "$itemImageUrl${itemName.replace(" ", "_")}.gif"
    }

    fun screenshotUrls(screenshotCount: Int, tibiaId: Int): List<String>? {
        if (screenshotCount <= 0) return null
        return (1..screenshotCount).map { "$houseScreenshotUrl$tibiaId/$it" }
    }
}
