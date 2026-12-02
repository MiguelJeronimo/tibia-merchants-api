package com.miguel.tibia_merchants_api.data.mapper

import com.miguel.tibia_merchants_api.data.remote.trade.TradeImageUrlBuilder
import com.miguel.tibia_merchants_api.data.remote.trade.dto.Ad
import com.miguel.tibia_merchants_api.data.remote.trade.dto.ItemProfileParams
import com.miguel.tibia_merchants_api.data.remote.trade.dto.MarketPrice
import com.miguel.tibia_merchants_api.data.remote.trade.dto.TibiaTradeResponse
import com.miguel.tibia_merchants_api.data.remote.trade.dto.TradeAd
import com.miguel.tibia_merchants_api.data.remote.trade.dto.TradeAdListParams
import com.miguel.tibia_merchants_api.data.remote.trade.dto.TradeCatalogResponse
import com.miguel.tibia_merchants_api.data.remote.trade.dto.TradePublicProfileData
import com.miguel.tibia_merchants_api.data.remote.trade.dto.TradeTibiaCoinPrice
import com.miguel.tibia_merchants_api.domain.model.trade.AddDto
import com.miguel.tibia_merchants_api.domain.model.trade.AllItems
import com.miguel.tibia_merchants_api.domain.model.trade.InfoAdDto
import com.miguel.tibia_merchants_api.domain.model.trade.ItemsDto
import com.miguel.tibia_merchants_api.domain.model.trade.MarketPriceDto
import com.miguel.tibia_merchants_api.domain.model.trade.TcPriceDto
import com.miguel.tibia_merchants_api.domain.model.trade.TradeItemsQuery
import com.miguel.tibia_merchants_api.domain.model.trade.TradeProfileParamDto
import com.miguel.tibia_merchants_api.domain.model.trade.UserPublicProfileDto

// region Domain -> request params

fun TradeItemsQuery.toTradeAdListParams(): TradeAdListParams = TradeAdListParams(
    sortType = sortType.toString(),
    page = page.toString(),
    productType = productType
)

fun TradeProfileParamDto.toParams(): ItemProfileParams = ItemProfileParams(
    id = id,
    itemId = itemId,
    itemTear = itemTear,
    currencyType = currencyType,
    type = type
)

// endregion

// region DTO -> domain

fun List<TradeTibiaCoinPrice>.toDomain(): List<TcPriceDto> = map {
    TcPriceDto(
        worldName = it.worldName,
        buyAveragePrice = it.buyAveragePrice,
        buyHighestPrice = it.buyHighestPrice,
        sellLowestPrice = it.sellLowestPrice,
        sellAveragePrice = it.sellAveragePrice,
        createdAt = it.createdAt
    )
}

/** Only the regular ads get an image URL; highlighted ones keep the original contract (null). */
fun TradeCatalogResponse.toAllItems(imageUrls: TradeImageUrlBuilder): AllItems = AllItems(
    items = ads.map { it.toItemsDto(imageUrl = imageUrls.imageUrl(it.itemName, it.tibiaId)) },
    highlighted = highlightedAds.map { it.toItemsDto() },
    count = count ?: 0
)

fun List<TibiaTradeResponse<TradePublicProfileData>>.toUserProfileDto(): UserPublicProfileDto {
    val profile = firstOrNull()?.result?.data ?: return UserPublicProfileDto()
    return UserPublicProfileDto(
        createdAt = profile.createdAt,
        lastLogin = profile.lastLogin,
        avatar = profile.avatar,
        isVerified = profile.isVerified,
        concludedDealsCount = profile.concludedDealsCount,
        tibiaBlackjackUsername = profile.tibiaBlackjackUsername,
        ads = profile.ads?.map { it.toItemsDto() } ?: emptyList(),
        presets = profile.presets ?: emptyList()
    )
}

/** @throws NoSuchElementException when Tibia Trade answers an empty batch. */
fun List<TibiaTradeResponse<Ad>>.toDomain(imageUrls: TradeImageUrlBuilder): AddDto {
    val data = first().result?.data
    val ad = data?.info
    val tibiaId = ad?.tibiaId
    val info = InfoAdDto(
        id = ad?.id,
        itemName = ad?.itemName,
        imageUrl = imageUrls.imageUrl(itemName = ad?.itemName, tibiaId = tibiaId),
        itemAmount = ad?.itemAmount,
        itemId = ad?.itemId,
        tibiaId = tibiaId,
        houseId = ad?.houseId,
        itemTier = ad?.itemTier,
        itemLook = ad?.itemLook,
        username = ad?.username,
        userId = ad?.userId,
        price = ad?.price,
        currencyType = ad?.currencyType,
        type = ad?.type,
        worldId = ad?.worldId,
        worldName = ad?.worldName,
        roomsImages = imageUrls.screenshotUrls(screenshotCount = data?.screenshotCount ?: 0, tibiaId = tibiaId ?: 0),
        worldPvpType = ad?.worldPvpType,
        worldBattleyeColor = ad?.worldBattleyeColor,
        createdAt = ad?.createdAt,
        isClosed = ad?.isClosed,
        isRookgaard = ad?.isRookgaard ?: false,
        isUserVerified = ad?.isUserVerified ?: false,
        isHighlightPrepaid = ad?.isHighlightPrepaid ?: false,
        viewCount = ad?.viewCount,
        autoRenew = ad?.autoRenew ?: false,
        autoHighlight = ad?.autoHighlight ?: false,
        isGuildhall = ad?.isGuildhall ?: false,
        town = ad?.town,
        size = ad?.size,
        rooms = ad?.rooms,
        beds = ad?.beds,
        floors = ad?.floors,
        rent = ad?.rent,
        windows = ad?.windows,
        furnitures = ad?.furnitures,
        coordinates = ad?.coordinates,
        convertedPrice = ad?.convertedPrice,
        avatar = ad?.avatar,
        tibiaBlackjackUsername = ad?.tibiaBlackjackUsername
    )
    return AddDto(
        info = info,
        isClosed = ad?.isClosed == 1,
        isActive = ad?.isClosed == 0,
        hasFeedImage = data?.hasFeedImage ?: false,
        screenshotCount = data?.screenshotCount,
        hasStoryImage = data?.hasStoryImage ?: false,
        hasFeedPtBrImage = data?.hasFeedPtBrImage ?: false,
        hasStoryPtBrImage = data?.hasStoryPtBrImage ?: false
    )
}

fun List<TibiaTradeResponse<MarketPrice>>.toMarketPrice(): MarketPriceDto {
    val market = first().result?.data ?: return MarketPriceDto()
    return MarketPriceDto(
        referencePrice = market.referencePrice,
        sampleSize = market.sampleSize,
        source = market.source
    )
}

private fun TradeAd.toItemsDto(imageUrl: String? = null): ItemsDto = ItemsDto(
    id = id,
    itemAmount = itemAmount,
    itemId = itemId,
    itemTier = itemTier,
    houseId = houseId,
    highlightedUntil = highlightedUntil,
    userId = userId,
    price = price,
    currencyType = currencyType,
    imageUrl = imageUrl,
    type = type,
    worldId = worldId,
    createdAt = createdAt,
    isClosed = isClosed,
    isRookgaard = isRookgaard,
    itemName = itemName,
    itemLook = itemLook,
    worldName = worldName,
    worldPvpType = worldPvpType,
    worldBattleyeColor = worldBattleyeColor,
    username = username,
    avatar = avatar,
    isWhatsappVerified = isWhatsappVerified,
    isVerified = isVerified,
    houseName = houseName,
    town = town,
    tibiaId = tibiaId,
    size = size,
    rent = rent,
    beds = beds,
    floors = floors,
    rooms = rooms,
    windows = windows,
    coordinates = coordinates,
    furnitures = furnitures,
    isGuildhall = isGuildhall,
    tibiaBlackjackUsername = tibiaBlackjackUsername,
    isUserVerified = isUserVerified,
    viewCount = viewCount,
    isHighlightPrepaid = isHighlightPrepaid,
    autoRenew = autoRenew,
    autoHighlight = autoHighlight,
    tibiaBlackjackUsernameAlt = tibiaBlackjackUsernameAlt,
    convertedPrice = convertedPrice
)

// endregion
