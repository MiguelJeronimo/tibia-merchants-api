package com.miguel.tibia_merchants_api.data.remote.wiki

import com.miguel.tibia_merchants_api.data.remote.wiki.dto.WikiModels
import com.miguel.tibia_merchants_api.domain.exception.ExternalServiceException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.reactor.awaitSingleOrNull
import org.apache.logging.log4j.LogManager
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.stereotype.Component
import org.springframework.web.reactive.function.client.WebClient
import org.springframework.web.reactive.function.client.bodyToMono

/**
 * Non-blocking client for the TibiaWiki (Fandom) MediaWiki "parse" API.
 */
@Component
class MediaWikiPageDataSource(
    @Qualifier(WIKI_WEB_CLIENT) private val webClient: WebClient
) : WikiPageDataSource {
    private val logger = LogManager.getLogger(MediaWikiPageDataSource::class.java)

    override suspend fun getPageHtml(title: String): String {
        val response = try {
            logger.info("Fetching wiki content for: {}", title)
            webClient.get()
                .uri { builder ->
                    builder.path(API_PATH)
                        .queryParam("action", "parse")
                        .queryParam("page", "{page}")
                        .queryParam("prop", "text")
                        .queryParam("format", "json")
                        .queryParam("redirects", "1") // follow wiki redirects (e.g. "Bows" -> "Distance Weapons")
                        .build(title) // URI template variable => value is properly encoded
                }
                .retrieve()
                .bodyToMono<WikiModels>()
                .awaitSingleOrNull()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            logger.error("Error fetching wiki content for {}: {}", title, e.message)
            throw ExternalServiceException("Fail to get wiki info for: $title", e)
        }
        return response?.parse?.text?.content.orEmpty()
    }

    companion object {
        const val WIKI_WEB_CLIENT = "wikiWebClient"
        private const val API_PATH = "/api.php"
    }
}
