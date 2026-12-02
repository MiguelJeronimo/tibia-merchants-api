package com.miguel.tibia_merchants_api.data.repositories.wikipediaapi

import com.miguel.tibia_merchants_api.domain.models.WikiModels
import com.miguel.tibia_merchants_api.utils.exceptions.ResourceNotFoundException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.reactor.awaitSingleOrNull
import org.apache.logging.log4j.LogManager
import org.springframework.web.reactive.function.client.WebClient
import org.springframework.web.reactive.function.client.bodyToMono

/**
 * Non-blocking client for the TibiaWiki (Fandom) MediaWiki API.
 *
 * Uses [WebClient] + coroutines instead of the blocking RestTemplate, so the
 * Netty event loop is never blocked while waiting for the wiki.
 */
class RepositoryWikiTibiaImpl(
    private val webClient: WebClient = defaultWebClient()
) : RepositoryWikiTibia {
    private val logger = LogManager.getLogger(RepositoryWikiTibiaImpl::class.java)

    override suspend fun getWikiContent(title: String): WikiModels {
        return try {
            logger.info("Fetching wiki content for: {}", title)
            webClient.get()
                .uri { builder ->
                    builder.path(API_PATH)
                        .queryParam("action", "parse")
                        .queryParam("page", "{page}")
                        .queryParam("prop", "text")
                        .queryParam("format", "json")
                        .build(title) // URI template variable => value is properly encoded
                }
                .retrieve()
                .bodyToMono<WikiModels>()
                .awaitSingleOrNull()
                ?: throw ResourceNotFoundException("Empty body for: $title")
        } catch (e: CancellationException) {
            throw e
        } catch (e: ResourceNotFoundException) {
            logger.error("Error fetching wiki content for {}: {}", title, e.message)
            throw e
        } catch (e: Exception) {
            logger.error("Error fetching wiki content for {}: {}", title, e.message)
            throw ResourceNotFoundException("Fail to get wiki info for: $title", e)
        }
    }

    companion object {
        private const val BASE_URL = "https://tibia.fandom.com"
        private const val API_PATH = "/api.php"

        // Wiki pages (e.g. "items") are far bigger than WebClient's 256 KB default buffer.
        private const val MAX_IN_MEMORY_SIZE = 16 * 1024 * 1024

        private fun defaultWebClient(): WebClient = WebClient.builder()
            .baseUrl(BASE_URL)
            .codecs { it.defaultCodecs().maxInMemorySize(MAX_IN_MEMORY_SIZE) }
            .build()
    }
}
