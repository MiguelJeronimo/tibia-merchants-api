package com.miguel.tibia_merchants_api.presentation

import com.miguel.tibia_merchants_api.domain.exception.ExternalServiceException
import com.miguel.tibia_merchants_api.domain.exception.ResourceNotFoundException
import com.miguel.tibia_merchants_api.domain.exception.UserProfileNotFoundException
import com.miguel.tibia_merchants_api.domain.usecase.UseCaseTradeProfiles
import com.miguel.tibia_merchants_api.domain.usecase.UseCaseVocations
import com.miguel.tibia_merchants_api.presentation.controller.ControllerTradeProfiles
import com.miguel.tibia_merchants_api.presentation.controller.ControllerVocations
import com.miguel.tibia_merchants_api.presentation.error.GlobalExceptionHandler
import com.miguel.tibia_merchants_api.support.FakeTradeProfilesRepository
import com.miguel.tibia_merchants_api.support.FakeVocationsRepository
import org.junit.jupiter.api.Test
import org.springframework.test.web.reactive.server.WebTestClient

/**
 * Standalone WebFlux tests (no Spring context, no security): they pin the JSON
 * error contract the controllers had before the advice was introduced.
 */
class GlobalExceptionHandlerTest {

    private fun client(
        vocations: FakeVocationsRepository = FakeVocationsRepository(),
        profiles: FakeTradeProfilesRepository = FakeTradeProfilesRepository()
    ) = WebTestClient.bindToController(
        ControllerVocations(UseCaseVocations(vocations)),
        ControllerTradeProfiles(UseCaseTradeProfiles(profiles))
    ).controllerAdvice(GlobalExceptionHandler()).build()

    @Test
    fun `success keeps the Response envelope`() {
        client().get().uri("/api/v1/vocations").exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.statusCode").isEqualTo(200)
            .jsonPath("$.body[0].name").isEqualTo("Knight")
    }

    @Test
    fun `null result maps to 400 with the endpoint message`() {
        client().get().uri("/api/v1/vocation/monk").exchange()
            .expectStatus().isBadRequest
            .expectBody()
            .jsonPath("$.statusCode").isEqualTo(400)
            .jsonPath("$.error").isEqualTo("Error getting vocation")
    }

    @Test
    fun `unreachable upstream maps to 502`() {
        client(vocations = FakeVocationsRepository(failWith = ExternalServiceException("wiki down")))
            .get().uri("/api/v1/vocations").exchange()
            .expectStatus().isEqualTo(502)
            .expectBody()
            .jsonPath("$.statusCode").isEqualTo(502)
            .jsonPath("$.error").isEqualTo("External service unavailable, try again later")
    }

    @Test
    fun `unexpected exception maps to 500`() {
        client(vocations = FakeVocationsRepository(failWith = IllegalStateException("boom")))
            .get().uri("/api/v1/vocations").exchange()
            .expectStatus().is5xxServerError
            .expectBody()
            .jsonPath("$.statusCode").isEqualTo(500)
            .jsonPath("$.error").isEqualTo("Fatal Error, contact to support")
    }

    @Test
    fun `resource not found maps to 400`() {
        client(vocations = FakeVocationsRepository(failWith = ResourceNotFoundException("nope")))
            .get().uri("/api/v1/vocations").exchange()
            .expectStatus().isBadRequest
            .expectBody()
            .jsonPath("$.error").isEqualTo("Resource not found")
    }

    @Test
    fun `missing user profile keeps its specific message`() {
        client(profiles = FakeTradeProfilesRepository(profileError = UserProfileNotFoundException("ghost")))
            .get().uri("/api/v1/trade/user-profile?username=ghost").exchange()
            .expectStatus().isBadRequest
            .expectBody()
            .jsonPath("$.statusCode").isEqualTo(400)
            .jsonPath("$.error").isEqualTo("User profile not found")
    }

    @Test
    fun `framework errors are not swallowed by the catch-all handler`() {
        // Missing required param: must stay a 400 from Spring, not become our 500.
        client().get().uri("/api/v1/trade/user-profile").exchange()
            .expectStatus().isBadRequest
    }
}
