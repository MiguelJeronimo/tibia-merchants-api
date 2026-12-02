package com.miguel.tibia_merchants_api.config

import com.miguel.tibia_merchants_api.data.remote.trade.TradeApiProperties
import com.miguel.tibia_merchants_api.data.remote.trade.TradeWebClient
import com.miguel.tibia_merchants_api.data.remote.wiki.MediaWikiPageDataSource
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.web.reactive.function.client.WebClient

/**
 * WebClients are built from Spring Boot's [WebClient.Builder] so they inherit the
 * application's Jackson configuration and codecs. The builder bean is prototype-scoped,
 * so customising it here does not leak between clients.
 */
@Configuration
@EnableConfigurationProperties(TradeApiProperties::class)
class HttpClientConfig {

    @Bean(MediaWikiPageDataSource.WIKI_WEB_CLIENT)
    fun wikiWebClient(builder: WebClient.Builder): WebClient = builder
        .baseUrl(TIBIA_WIKI_URL)
        .codecs { it.defaultCodecs().maxInMemorySize(MAX_IN_MEMORY_SIZE) }
        .build()

    @Bean(TradeWebClient.NAME)
    fun tradeWebClient(builder: WebClient.Builder): WebClient = builder
        .codecs { it.defaultCodecs().maxInMemorySize(MAX_IN_MEMORY_SIZE) }
        .build()

    private companion object {
        const val TIBIA_WIKI_URL = "https://tibia.fandom.com"

        // Wiki pages (e.g. "items") are far bigger than WebClient's 256 KB default buffer.
        const val MAX_IN_MEMORY_SIZE = 16 * 1024 * 1024
    }
}
