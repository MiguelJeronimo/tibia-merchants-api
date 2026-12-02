package com.miguel.tibia_merchants_api.domain.model.trade

/** Filters for the Tibia Trade ad listing. */
data class TradeItemsQuery(
    val sortType: Int = 3,
    val page: Int = 1,
    val productType: String? = null
)

data class AllItems(
    val items: List<ItemsDto>,
    val highlighted: List<ItemsDto>,
    val count: Int
)

data class ItemsDto(
    val id: Long? = null,
    val itemAmount: Int? = null,
    val itemId: Int? = null,
    val itemTier: Int? = null,
    val houseId: Long? = null,
    val highlightedUntil: String? = null,
    val userId: Long? = null,
    val price: String? = null,
    val currencyType: Int? = null,
    val type: Int? = null,
    val worldId: Int? = null,
    val createdAt: String? = null,
    val isClosed: Int? = null,
    val isRookgaard: Boolean? = null,
    val itemName: String? = null,
    val itemLook: String? = null,
    val worldName: String? = null,
    val worldPvpType: String? = null,
    val worldBattleyeColor: String? = null,
    val username: String? = null,
    val imageUrl: String? = null,
    val avatar: String? = null,
    val isWhatsappVerified: Int? = null,
    val isVerified: Int? = null,
    val houseName: String? = null,
    val town: String? = null,
    val tibiaId: Int? = null,
    val size: String? = null,
    val rent: String? = null,
    val beds: String? = null,
    val floors: String? = null,
    val rooms: String? = null,
    val windows: String? = null,
    val coordinates: String? = null,
    val furnitures: String? = null,
    val isGuildhall: Boolean? = null,
    val tibiaBlackjackUsername: String? = null,
    val isUserVerified: Boolean? = null,
    val viewCount: Int? = null,
    val isHighlightPrepaid: Boolean? = null,
    val autoRenew: Boolean? = null,
    val autoHighlight: Boolean? = null,
    val tibiaBlackjackUsernameAlt: String? = null,
    val convertedPrice: String? = null
)
