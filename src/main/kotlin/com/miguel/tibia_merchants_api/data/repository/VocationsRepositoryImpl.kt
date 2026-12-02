package com.miguel.tibia_merchants_api.data.repository

import com.miguel.tibia_merchants_api.data.scraper.TibiaWikiScraper
import com.miguel.tibia_merchants_api.domain.model.Vocation
import com.miguel.tibia_merchants_api.domain.model.Vocations
import com.miguel.tibia_merchants_api.domain.repository.VocationsRepository
import kotlinx.coroutines.CoroutineDispatcher
import org.apache.logging.log4j.LogManager
import org.springframework.stereotype.Repository

@Repository
class VocationsRepositoryImpl(
    private val tibia: TibiaWikiScraper,
    private val ioDispatcher: CoroutineDispatcher
) : VocationsRepository {
    private val logger = LogManager.getLogger(VocationsRepositoryImpl::class.java)

    override suspend fun vocations(): List<Vocations>? = scrape("vocations") { tibia.vocations().vocationList() }
    override suspend fun sorcerer(): Vocation? = scrape("sorcerer") { tibia.vocations().sorcerer() }
    override suspend fun druid(): Vocation? = scrape("druid") { tibia.vocations().druid() }
    override suspend fun knight(): Vocation? = scrape("knight") { tibia.vocations().knight() }
    override suspend fun paladin(): Vocation? = scrape("paladin") { tibia.vocations().paladin() }

    private suspend fun <T> scrape(label: String, block: () -> T?): T? =
        scrapeOrNull(ioDispatcher, logger, label, block)
}
