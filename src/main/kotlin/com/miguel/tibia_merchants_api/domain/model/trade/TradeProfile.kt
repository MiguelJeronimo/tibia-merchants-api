package com.miguel.tibia_merchants_api.domain.model.trade

data class TradeProfileParamDto(
    val id:Long? = null,
    val itemId: Long? = null,
    val itemTear: Int? = null,
    val currencyType: Int? = null,
    val type: Int? = null
)

//dtos Ad Response
data class AddDto(
    val info: InfoAdDto? = null,
    val marketPrice: MarketPriceDto? = null,
    val isClosed: Boolean = false,
    val isActive: Boolean = false,
    val hasFeedImage: Boolean = false,
    val hasStoryImage: Boolean = false,
    val hasFeedPtBrImage: Boolean = false,
    val hasStoryPtBrImage: Boolean = false,
    val screenshotCount: Int? = null
)

data class InfoAdDto(
    val id: Long? = null,
    val itemName: String? = null,
    val imageUrl: String? = null,
    val itemAmount: Int? = null,
    val itemId: Int? = null,
    val tibiaId: Int? = null,
    val houseId: Long? = null,
    val itemTier: Int? = null,
    val itemLook: String? = null,
    val username: String? = null,
    val userId: Long? = null,
    val price: Long? = null,
    val currencyType: Int? = null,
    val roomsImages: List<String>? = null,
    val type: Int? = null,
    val worldId: Int? = null,
    val worldName: String? = null,
    val worldPvpType: String? = null,
    val worldBattleyeColor: String? = null,
    val createdAt: String? = null,
    val isClosed: Int? = null,     // viene como 0/1 (Int), por eso sí es nullable
    val isRookgaard: Boolean,
    val isUserVerified: Boolean,
    val isHighlightPrepaid: Boolean,
    val viewCount: Int? = null,
    val autoRenew: Boolean,
    val autoHighlight: Boolean,
    val isGuildhall: Boolean,
    val town: String? = null,
    val size: Int? = null,
    val rooms: Int? = null,
    val beds: Int? = null,
    val floors: Int? = null,
    val rent: Long? = null,
    val windows: Int? = null,
    val furnitures: String? = null,
    val coordinates: String? = null,
    val convertedPrice: Long? = null,
    val avatar: String? = null,
    val tibiaBlackjackUsername: String? = null
)

data class MarketPriceDto(
    val referencePrice: Long? = null,
    val sampleSize: Int? = null,
    val source: String? = null
)

data class UserPublicProfileDto(
    val createdAt: String? = null,
    val lastLogin: String? = null,
    val avatar: String? = null,
    val isVerified: Boolean? = null,
    val concludedDealsCount: Int? = null,
    val tibiaBlackjackUsername: String? = null,
    val ads: List<ItemsDto> = emptyList(),
    val presets: List<Any> = emptyList()
)
