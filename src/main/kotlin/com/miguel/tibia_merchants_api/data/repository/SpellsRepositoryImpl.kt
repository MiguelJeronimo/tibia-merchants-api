package com.miguel.tibia_merchants_api.data.repository

import com.miguel.tibia_merchants_api.data.remote.wiki.WikiPageDataSource
import com.miguel.tibia_merchants_api.data.scraper.TibiaWikiScraper
import com.miguel.tibia_merchants_api.domain.model.spells.Spells
import com.miguel.tibia_merchants_api.domain.repository.SpellsRepository
import kotlinx.coroutines.CoroutineDispatcher
import org.apache.logging.log4j.LogManager
import org.springframework.stereotype.Repository

@Repository
class SpellsRepositoryImpl(
    private val wiki: WikiPageDataSource,
    private val tibia: TibiaWikiScraper,
    private val ioDispatcher: CoroutineDispatcher
) : SpellsRepository {
    private val logger = LogManager.getLogger(SpellsRepositoryImpl::class.java)

    override suspend fun spells(): Spells? {
        val html = wiki.getPageHtml("Spells")
        return scrapeOrNull(ioDispatcher, logger, "spells") { tibia.spells(html = html) }
    }
}
