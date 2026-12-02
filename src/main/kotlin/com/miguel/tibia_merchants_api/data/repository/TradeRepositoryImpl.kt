package com.miguel.tibia_merchants_api.data.repository

import com.miguel.tibia_merchants_api.data.mapper.toAllItems
import com.miguel.tibia_merchants_api.data.mapper.toDomain
import com.miguel.tibia_merchants_api.data.mapper.toTradeAdListParams
import com.miguel.tibia_merchants_api.data.remote.trade.TradeApiProperties
import com.miguel.tibia_merchants_api.data.remote.trade.TradeImageUrlBuilder
import com.miguel.tibia_merchants_api.data.remote.trade.TradeWebClient
import com.miguel.tibia_merchants_api.data.remote.trade.dto.TradeAdListParams
import com.miguel.tibia_merchants_api.data.remote.trade.dto.TradeBatchInput
import com.miguel.tibia_merchants_api.data.remote.trade.dto.TradeBatchResponse
import com.miguel.tibia_merchants_api.data.remote.trade.dto.TradeCatalogResponse
import com.miguel.tibia_merchants_api.data.remote.trade.dto.TradeHighlightedBatchResponse
import com.miguel.tibia_merchants_api.data.remote.trade.dto.TradeHighlightedCatalogResponse
import com.miguel.tibia_merchants_api.domain.exception.ExternalServiceException
import com.miguel.tibia_merchants_api.domain.exception.ResourceNotFoundException
import com.miguel.tibia_merchants_api.domain.model.trade.AllItems
import com.miguel.tibia_merchants_api.domain.model.trade.TcPriceDto
import com.miguel.tibia_merchants_api.domain.model.trade.TradeItemsQuery
import com.miguel.tibia_merchants_api.domain.repository.TradeRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.reactor.awaitSingle
import org.apache.logging.log4j.LogManager
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.stereotype.Repository
import org.springframework.web.reactive.function.client.WebClient
import org.springframework.web.reactive.function.client.WebClientRequestException
import org.springframework.web.reactive.function.client.bodyToMono
import java.net.URI
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

@Repository
class TradeRepositoryImpl(
    @Qualifier(TradeWebClient.NAME) private val webClient: WebClient,
    properties: TradeApiProperties,
    private val imageUrls: TradeImageUrlBuilder
) : TradeRepository {
    private val logger = LogManager.getLogger(TradeRepositoryImpl::class.java)
    private val baseUrl = properties.baseUrl.trim()

    override suspend fun getItems(query: TradeItemsQuery): AllItems =
        getCatalog(query.toTradeAdListParams()).toAllItems(imageUrls)

    override suspend fun getTibiaCoinPrices(): List<TcPriceDto> =
        getHighlightedCatalog().prices.toDomain()

    /** Worlds, towns, item types and the ad listing come from a single batched call. */
    private suspend fun getCatalog(params: TradeAdListParams): TradeCatalogResponse {
        val input = TradeBatchInput(adList = params).toJson()
        val response = fetch<List<TradeBatchResponse>>(
            procedures = "world.list,house.listTowns,item.listTypes,ad.list",
            input = input,
            errorMessage = "Failed to fetch catalog"
        )
        return response.fold(TradeCatalogResponse()) { acc, batch ->
            val data = batch.result.data
            TradeCatalogResponse(
                worlds = data.worlds ?: acc.worlds,
                towns = data.towns ?: acc.towns,
                itemTypes = data.itemTypes ?: acc.itemTypes,
                count = data.count ?: acc.count,
                ads = data.ads ?: acc.ads,
                highlightedAds = data.highlightedAds ?: acc.highlightedAds
            )
        }
    }

    private suspend fun getHighlightedCatalog(): TradeHighlightedCatalogResponse {
        val response = fetch<List<TradeHighlightedBatchResponse>>(
            procedures = "ad.listHighlighted,world.list,tibiaCoinPrice.list",
            input = TradeBatchInput().toJson(),
            errorMessage = "Failed to fetch highlighted catalog"
        )
        return response.fold(TradeHighlightedCatalogResponse()) { acc, batch ->
            val data = batch.result.data
            TradeHighlightedCatalogResponse(
                highlightedAds = data.highlightedAds ?: acc.highlightedAds,
                worlds = data.worlds ?: acc.worlds,
                prices = data.prices ?: acc.prices
            )
        }
    }

    private suspend inline fun <reified T : Any> fetch(procedures: String, input: String, errorMessage: String): T {
        logger.info("url: {}/{}?batch=1&input={}", baseUrl, procedures, input)
        val encoded = URLEncoder.encode(input, StandardCharsets.UTF_8)
        return try {
            webClient.get()
                .uri(URI.create("$baseUrl/$procedures?batch=1&input=$encoded"))
                .retrieve()
                .bodyToMono<T>()
                .awaitSingle()
        } catch (e: CancellationException) {
            throw e
        } catch (e: WebClientRequestException) {
            // Connection refused, DNS, TLS, timeout...: Tibia Trade is unreachable, not "not found".
            logger.error("{}: Tibia Trade unreachable at {}", errorMessage, baseUrl, e)
            throw ExternalServiceException("$errorMessage: ${e.message}", e)
        } catch (e: Exception) {
            logger.error("{}: {}", errorMessage, e.message)
            throw ResourceNotFoundException("$errorMessage: ${e.message}", e)
        }
    }
}
