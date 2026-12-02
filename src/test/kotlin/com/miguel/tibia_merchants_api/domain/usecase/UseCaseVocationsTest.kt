package com.miguel.tibia_merchants_api.domain.usecase

import com.miguel.tibia_merchants_api.support.FakeVocationsRepository
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class UseCaseVocationsTest {
    private val repository = FakeVocationsRepository()
    private val useCase = UseCaseVocations(repository)

    @Test
    fun `vocation name is matched case-insensitively`() = runTest {
        assertEquals("knight", useCase.vocation("KnIgHt")?.description)
        assertEquals(listOf("knight"), repository.calls)
    }

    @Test
    fun `unknown vocation returns null without hitting the repository`() = runTest {
        assertNull(useCase.vocation("monk"))
        assertEquals(emptyList(), repository.calls)
    }
}
