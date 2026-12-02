package com.miguel.tibia_merchants_api.data.repository

import com.miguel.tibia_merchants_api.data.mapper.toDomain
import com.miguel.tibia_merchants_api.data.mapper.toMarketPrice
import com.miguel.tibia_merchants_api.data.mapper.toParams
import com.miguel.tibia_merchants_api.data.mapper.toUserProfileDto
import com.miguel.tibia_merchants_api.data.remote.trade.TradeApiProperties
import com.miguel.tibia_merchants_api.data.remote.trade.TradeImageUrlBuilder
import com.miguel.tibia_merchants_api.data.remote.trade.TradeWebClient
import com.miguel.tibia_merchants_api.data.remote.trade.dto.Ad
import com.miguel.tibia_merchants_api.data.remote.trade.dto.MarketPrice
import com.miguel.tibia_merchants_api.data.remote.trade.dto.TibiaTradeResponse
import com.miguel.tibia_merchants_api.data.remote.trade.dto.TradeBatchDirectInput
import com.miguel.tibia_merchants_api.data.remote.trade.dto.TradePublicProfileData
import com.miguel.tibia_merchants_api.data.remote.trade.dto.toItemsMap
import com.miguel.tibia_merchants_api.data.remote.trade.dto.toMarketMap
import com.miguel.tibia_merchants_api.domain.exception.ExternalServiceException
import com.miguel.tibia_merchants_api.domain.exception.ResourceNotFoundException
import com.miguel.tibia_merchants_api.domain.exception.UserProfileNotFoundException
import com.miguel.tibia_merchants_api.domain.model.trade.AddDto
import com.miguel.tibia_merchants_api.domain.model.trade.MarketPriceDto
import com.miguel.tibia_merchants_api.domain.model.trade.TradeProfileParamDto
import com.miguel.tibia_merchants_api.domain.model.trade.UserPublicProfileDto
import com.miguel.tibia_merchants_api.domain.repository.TradeProfilesRepository
import kotlinx.coroutines.reactor.awaitSingle
import org.apache.logging.log4j.LogManager
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.stereotype.Repository
import org.springframework.web.reactive.function.client.WebClient
import org.springframework.web.reactive.function.client.WebClientRequestException
import org.springframework.web.reactive.function.client.bodyToMono
import reactor.core.publisher.Mono
import java.net.URI
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

@Repository
class TradeProfilesRepositoryImpl(
    @Qualifier(TradeWebClient.NAME) private val webClient: WebClient,
    properties: TradeApiProperties,
    private val imageUrls: TradeImageUrlBuilder
) : TradeProfilesRepository {
    private val logger = LogManager.getLogger(TradeProfilesRepositoryImpl::class.java)
    private val baseUrl = properties.baseUrl.trim()

    override suspend fun itemProfile(params: TradeProfileParamDto): AddDto =
        fetch<List<TibiaTradeResponse<Ad>>>(
            procedure = "ad.fetchById",
            input = TradeBatchDirectInput(params.toParams().toItemsMap())
        ) { status, body -> ResourceNotFoundException("Failed to fetch trade item profile: $status - $body") }
            .toDomain(imageUrls)

    override suspend fun marketPrice(params: TradeProfileParamDto): MarketPriceDto =
        fetch<List<TibiaTradeResponse<MarketPrice>>>(
            procedure = "ad.marketPrice",
            input = TradeBatchDirectInput(params.toParams().toMarketMap())
        ) { status, body -> ResourceNotFoundException("Failed to fetch trade market price: $status - $body") }
            .toMarketPrice()

    override suspend fun userPublicProfile(
        username: String,
        sortType: Int,
        page: Int,
        productType: String?
    ): UserPublicProfileDto {
        val payload = buildMap {
            put("username", username)
            put("sortType", sortType.toString())
            put("page", page.toString())
            productType?.takeIf { it.isNotBlank() }?.let { put("productType", it) }
        }
        return fetch<List<TibiaTradeResponse<TradePublicProfileData>>>(
            procedure = "user.getPublicProfile",
            input = TradeBatchDirectInput(mapOf("0" to payload))
        ) { status, body ->
            logger.warn("Public profile of {} not available: {} - {}", username, status, body)
            UserProfileNotFoundException(username)
        }.toUserProfileDto()
    }

    /**
     * Non-2xx answers are mapped with [onError]. `defaultIfEmpty` matters: an empty
     * error body would otherwise make WebClient treat the error as a normal response.
     */
    private suspend inline fun <reified T : Any> fetch(
        procedure: String,
        input: TradeBatchDirectInput,
        crossinline onError: (status: String, body: String) -> Throwable
    ): T {
        val json = input.toJson()
        logger.info("URL: {}/{}?batch=1&input={}", baseUrl, procedure, json)
        val encoded = URLEncoder.encode(json, StandardCharsets.UTF_8)
        return try {
            webClient.get()
                .uri(URI.create("$baseUrl/$procedure?batch=1&input=$encoded"))
                .retrieve()
                .onStatus({ !it.is2xxSuccessful }) { response ->
                    response.bodyToMono<String>()
                        .defaultIfEmpty("")
                        .flatMap { body -> Mono.error(onError(response.statusCode().toString(), body)) }
                }
                .bodyToMono<T>()
                .awaitSingle()
        } catch (e: WebClientRequestException) {
            logger.error("Tibia Trade unreachable at {} ({})", baseUrl, procedure, e)
            throw ExternalServiceException("Tibia Trade unreachable: ${e.message}", e)
        }
    }
}
