package com.miguel.tibia_merchants_api

import com.miguel.tibia_merchants_api.domain.repository.VocationsRepository
import com.miguel.tibia_merchants_api.support.FakeVocationsRepository
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.test.context.TestConfiguration
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Primary
import org.springframework.test.web.reactive.server.WebTestClient
import org.springframework.test.web.reactive.server.expectBody

/**
 * Boots the whole context: proves the Spring wiring (no Koin) and the JWT chain.
 * Only the vocations repository is replaced so no request reaches TibiaWiki.
 */
@SpringBootTest(
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
    properties = [
        "url_trade=http://trade.test",
        "url_trade_img=http://img.test/",
        "url_trade_house_img=http://house.test/",
        "url_trade_house_screens=http://screens.test/"
    ]
)
@AutoConfigureWebTestClient
class ApplicationIntegrationTest(@Autowired private val client: WebTestClient) {

    @TestConfiguration
    class FakeRepositories {
        @Bean
        @Primary
        fun fakeVocationsRepository(): VocationsRepository = FakeVocationsRepository()
    }

    @Test
    fun `api requires a token`() {
        client.get().uri("/api/v1/vocations").exchange()
            .expectStatus().isUnauthorized
            .expectBody().jsonPath("$.message").isEqualTo("Required token")
    }

    @Test
    fun `token from auth endpoint unlocks the api`() {
        client.get().uri("/api/v1/vocations")
            .header("Authorization", "Bearer ${token()}")
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.statusCode").isEqualTo(200)
            .jsonPath("$.body[0].name").isEqualTo("Knight")
    }

    @Test
    fun `framework errors keep Spring's default error body`() {
        client.get().uri("/api/v1/trade/user-profile")
            .header("Authorization", "Bearer ${token()}")
            .exchange()
            .expectStatus().isBadRequest
            .expectBody()
            .jsonPath("$.status").isEqualTo(400)
            .jsonPath("$.error").isEqualTo("Bad Request")
    }

    private fun token(): String = client.post().uri("/auth/token")
        .bodyValue(mapOf("username" to "mike", "secret" to "e7dcbd52-e4b1-44ce-afcd-36b5d3be8ea8", "password" to "pwd"))
        .exchange()
        .expectStatus().isOk
        .expectBody<Map<String, String>>()
        .returnResult().responseBody!!.getValue("Token")

    @Test
    fun `token schema errors are reported as 400`() {
        client.post().uri("/auth/token")
            .bodyValue(mapOf("username" to 5))
            .exchange()
            .expectStatus().isBadRequest
            .expectBody().jsonPath("$['Errors:']").isArray
    }
}
